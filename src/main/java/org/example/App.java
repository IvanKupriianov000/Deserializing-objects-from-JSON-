package org.example;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.Arrays;
/*

Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Person per = gson.fromJson(JSON, Person.class);
        System.out.println(per);

        per.age = 15;
        String json = gson.toJson(per);
        System.out.println(json);


 */

public class App 
{
    static final String JSON_TASK_ONE = """ 
                { "name": "1.txt", "size": 1234, "type": "txt" }
            """;

    static final String JSON_TASK_TWO = """
            { "count": 2, "files": [ { "name": "1.txt", "size": 1234, "type": "txt" }, { "name": "2.png", "size": 456, "type": "png" } ] }
            """;

    public static void main( String[] args )
    {
        Gson gson = new GsonBuilder().create();
        FileClass fileClass = gson.fromJson(JSON_TASK_ONE, FileClass.class);

        System.out.println(fileClass);

        FileClassArray fca = gson.fromJson(JSON_TASK_TWO, FileClassArray.class);

    }
}
