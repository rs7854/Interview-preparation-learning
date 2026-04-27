package DesignPatterns.Other.Copy_Concept.DeepCopyWithSerialization;

import java.io.*;

public class DeepCopyUtil {

    // Generic deep copy method
    public static <T> T deepCopy(T object){
        try{
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ObjectOutputStream out = new ObjectOutputStream(bos);
            out.writeObject(object);
            out.flush();

            ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
            ObjectInputStream in = new ObjectInputStream(bis);
            return (T) in.readObject();

        }catch(IOException | ClassNotFoundException e){
            throw new RuntimeException("Deep copy Failed",e);
        }
    }
}
