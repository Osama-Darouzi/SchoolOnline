package com.bootcamp.onlineschool;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;

import com.bootcamp.onlineschool.model.Student;
import com.fasterxml.jackson.databind.ObjectMapper;

public class StudentIO extends StudentRegistry
{
    private final Path filePath;

    public StudentIO(Path filePath) 
    {
        this.filePath = filePath;
        try
        {
            load();
        }
        catch(Exception e)
        {
            System.err.println("Error loading students from file: " + e.getMessage());
        }
    }

    public StudentIO(Path filePath, StudentRegistry registry) 
    {
        super(registry);
        this.filePath = filePath;
        try
        {
            load();
        }
        catch(Exception e)
        {
            System.err.println("Error loading students from file: " + e.getMessage());
        }
    }

    public void load() throws IOException
    {
        clear();
        var mapper = new ObjectMapper();
        try(FileReader fileReader = new FileReader(filePath.toFile())) 
        {
            var list = fileReader.readAllLines();
            for (String line : list) 
            {
                if(line.isBlank() || line.isEmpty())
                {
                    continue;
                }

                Student student = mapper.readValue(line, Student.class);
                addStudent(student);
            }
            
        } 
        catch (Exception e) 
        {
            throw new IOException("Failed to load students from file", e);
        }
    }

    public boolean save() 
    {
        try(FileWriter fileWriter = new FileWriter(filePath.toFile())) 
        {
            for (Student student : students) 
            {
                fileWriter.write(student.toString() + System.lineSeparator());
            }
            return true;
        } 
        catch (Exception e)
        {
            return false;
        }
    }

}
