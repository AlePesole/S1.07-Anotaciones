package n2ejercicio1;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.FileWriter;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class SerializeObjectJson {

    public static void serialize(Object object) throws Exception {

        Class<?> classObj = object.getClass();

        if (classObj.isAnnotationPresent(SerializableJson.class)) {

            SerializableJson annotation = classObj.getAnnotation(SerializableJson.class);

            String directory = annotation.directory();

            ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

            File file = new File(directory);

            mapper.writeValue(file, object);

            System.out.println(object + " serialized in: " + file.getAbsolutePath());
        } else {
            System.out.println(object.getClass() + " doesn't have annotation: @SerializeJson");
        }
    }
}