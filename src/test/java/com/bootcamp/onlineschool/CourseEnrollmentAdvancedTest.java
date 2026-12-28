package com.bootcamp.onlineschool;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.*;

import com.bootcamp.onlineschool.model.Course;
import com.bootcamp.onlineschool.model.Student;

public class CourseEnrollmentAdvancedTest {

    Course course;

    @BeforeEach
    void setUp() {
        course = new Course("CSE101", "Introduction to Computer Science", 3, "Dr. Smith", 3, 3);
    }

    void fillCourse() {
        for (int i = 0; i < course.getMaxStudents(); i++) {
            course.enrollStudent();
        }
    }
    
    @Nested
    class Capacity_Tests
    {
        @Test
        @DisplayName("Should enroll student to course correctly")
        void testEnrollStudent() {
            assertTrue(course.enrollStudent());
        }

        @Test
        @DisplayName("Should enroll students up to maxStudents")
        void testUpToCapacity()
        {
            for(var i = 0;i<course.getMaxStudents();++i)
                assertTrue(course.enrollStudent());
        }

        @Test
        @DisplayName("Should not enroll student beyond maxStudents")
        void testBeyondCapacity()
        {
            for(var i = 0;i<course.getMaxStudents();++i)
                assertTrue(course.enrollStudent());
            
            assertFalse(course.enrollStudent());
        }

        @Test
        @DisplayName("Available seats should be equal to maxStudents initialy")
        void testAvailableSeatsInitialy()
        {
            assertEquals(course.getMaxStudents(), course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should calculate available seats correctly")
        void testAvailableSeats()
        {
            course.enrollStudent();
            assertEquals(course.getMaxStudents() - 1, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should return zero when course is full")
        void testAvailableSeatsWhenFull()
        {
            fillCourse();
            assertEquals(0, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should return true when course is full")
        void testIsFullWhenFull()
        {
            fillCourse();
            assertTrue(course.isFull());
        }

        @Test
        @DisplayName("Should return false when course is not full or empty")
        void testIsFullWhenNotFull()
        {
            assertFalse(course.isFull());
            course.enrollStudent();
            assertFalse(course.isFull());
        }
    }

    @Nested
    class Waitlist_Tests
    {
        @Test
        @DisplayName("Should add student to waitlist when course is full")
        void testAddToWaitlistWhenFull()
        {
            fillCourse();
            assertTrue(course.addToWaitlist(new Student(Student.ALICE)));
        }

        @Test
        @DisplayName("Should not add student to waitlist when course is not full")
        void testAddToWaitlistWhenNotFull()
        {
            assertFalse(course.addToWaitlist(new Student(Student.ALICE)));
        }

        @Test
        @DisplayName("Should have correct student order in waitlist")
        void testWaitlistOrder()
        {
            fillCourse();
            course.addToWaitlist(new Student(Student.ALICE));
            course.addToWaitlist(new Student(Student.BOB));
            course.addToWaitlist(new Student(Student.CHARLIE));
            
            assertEquals(Student.ALICE, course.peekWaitlist());
            course.unenrollStudent();
            assertEquals(Student.BOB, course.peekWaitlist());
            course.unenrollStudent();
            assertEquals(Student.CHARLIE, course.peekWaitlist());
        }

        @Test
        @DisplayName("Should move student from waitlist to enrolled when a seat becomes available")
        void testMoveFromWaitlistToEnrolled()
        {
            fillCourse();
            course.addToWaitlist(new Student(Student.ALICE));
            course.addToWaitlist(new Student(Student.BOB));
            course.unenrollStudent();
            assertEquals(Student.BOB, course.peekWaitlist());
        }

        @Test
        @DisplayName("Should not add student to waitlist when waitlist is full")
        void testAddToWaitlistWhenWaitlistFull()
        {
            fillCourse();
            course.addToWaitlist(Student.ALICE);
            course.addToWaitlist(Student.BOB);
            course.addToWaitlist(Student.CHARLIE);
            
            assertFalse(course.addToWaitlist(Student.DAVID));
        }

        @Test
        @DisplayName("Should not add null student to waitlist")
        void testAddNullStudentToWaitlist()
        {
            assertThrows(IllegalArgumentException.class, () -> course.addToWaitlist(null));
        }
    }

    @Nested
    class Repeated_Enrollment_Tests
    {
        int threadCount;
        List<Future<Boolean>> results;

        @BeforeEach
        void setUp()
        {
            course = new Course("CSE101", "Introduction to Computer Science", 3, "Dr. Smith", 5, 3);
            results = new ArrayList<>();
        }

        void concurrentEnrollment(int enrollmentCount) throws ExecutionException, InterruptedException
        {
            threadCount = Math.min(enrollmentCount, course.getMaxStudents());
            
            try(ExecutorService executor = Executors.newFixedThreadPool(threadCount))
            {
                for(int i = 0;i<threadCount;i++)
                {
                    var result = executor.submit(course::enrollStudent);
                    results.add(result);
                }

                for(Future<Boolean> result : results)
                if(result.get())
                    assertTrue(result.get().booleanValue());

                assertEquals(course.getMaxStudents() - threadCount, course.getAvailableSeats());
            }
        }


        @RepeatedTest(10)
        @DisplayName("Should correctly enroll students concurrently")
        void testConcurrentEnrollment() throws ExecutionException, InterruptedException
        {
            concurrentEnrollment(course.getMaxStudents() + 1 / 2);
        }

        @RepeatedTest(10)
        @DisplayName("Should correctly enroll students concurrently up to capacity")
        void testConcurrentEnrollmentUpToCapacity() throws ExecutionException, InterruptedException
        {
            concurrentEnrollment(course.getMaxStudents());
        }

        @RepeatedTest(10)
        @DisplayName("Should not accept more students than the course capacity")
        void testConcurrentEnrollmentBeyondCapacity() throws ExecutionException, InterruptedException
        {
            fillCourse();
            threadCount = 3;
            
            try(ExecutorService executor = Executors.newFixedThreadPool(threadCount))
            {
                for(int i = 0;i<threadCount;i++)
                    results.add( executor.submit(course::enrollStudent));
            }

            for(Future<Boolean> result : results)
                assertFalse(result.get().booleanValue());

            assertEquals(0, course.getAvailableSeats());
        }   

        @RepeatedTest(10)
        @DisplayName("Should correctly unenroll students concurrently")
        void testConcurrentUnenrollment() throws ExecutionException, InterruptedException
        {
            fillCourse();
            threadCount = course.getMaxStudents();
            
            try(ExecutorService executor = Executors.newFixedThreadPool(threadCount))
            {
                for(int i = 0;i<threadCount;i++)
                    results.add( executor.submit(course::unenrollStudent));
            }

            for(Future<Boolean> result : results)
                assertTrue(result.get().booleanValue());
        }

        @RepeatedTest(10)
        @DisplayName("Should preserve capacity consistency during concurrent enrollment and unenrollment")
        void testCapacityConsistency() throws ExecutionException, InterruptedException
        {
            threadCount = course.getMaxStudents() * 4;

            var enrollmentLatch = new CountDownLatch(threadCount);
            var mainLatch = new CountDownLatch(1);
            
            try(ExecutorService executor = Executors.newFixedThreadPool(threadCount))
            {
                for(int i = 0;i<threadCount;i++)
                    results.add(executor.submit(() -> {
                        enrollmentLatch.countDown();
                        mainLatch.await();
                        return course.enrollStudent();
                    }));

                for(int i = 0;i<threadCount;i++)
                    results.add(executor.submit(() -> {
                        enrollmentLatch.countDown();
                        mainLatch.await();
                        return course.unenrollStudent();
                    }));



                assertDoesNotThrow(() -> enrollmentLatch.await(5, TimeUnit.SECONDS));
                mainLatch.countDown();

                for(Future<Boolean> result : results)
                    result.get();
            }


            assertTrue(course.getEnrolledStudents() >= 0 && course.getEnrolledStudents() <= course.getMaxStudents());
        }
    }
}
