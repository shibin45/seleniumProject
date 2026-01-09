//package utils;
//
//import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonBooleanFormatVisitor;
//import javax.json.*;
//import java.io.*;
//import java.util.*;
//
//public class JavaUtils {
//    public static Properties configFileReader(){
//        Properties properties=null;
//        final String propertyFilePath= System.getProperty("user.dir")+File.separator+"src"+File.separator+"test"+File.separator+"resources"+File.separator+"application.properties";
//        BufferedReader reader;
//        try {
//            reader = new BufferedReader(new FileReader(propertyFilePath));
//            properties = new Properties();
//            properties.load(reader);
//            reader.close();
//        }
//        catch (FileNotFoundException e) {
//            e.printStackTrace();
//            throw new RuntimeException("Configuration.properties not found at " + propertyFilePath);
//        }
//        catch (IOException e) {
//            e.printStackTrace();
//
//        }
//
//        return properties;
//    }
//
//    public static Object[][] getJsonData(int recordCount,int objectDataSize){
//        FileReader fileReader;
//        Object[][] obj =new Object[recordCount][objectDataSize];
//        Map<String, Object> dataProvider = new HashMap<>();
//        String JsonFilePath = System.getProperty("user.dir")+File.separator+"src"+File.separator+"test"+File.separator+"resources"+File.separator+"jsonData"+File.separator+"loginCredentials.json";
//
//        try {
//             fileReader = new FileReader(JsonFilePath);
//        }
//        catch (FileNotFoundException e){
//            e.printStackTrace();
//            throw new RuntimeException("json file is not found "+JsonFilePath);
//        }
//        JsonReader reader = Json.createReader(fileReader);
//        JsonStructure jsonst = reader.read();
//        navigateTree(jsonst, null,dataProvider,recordCount,obj,objectDataSize);
//        return obj;
//    }
//    public static void navigateTree(JsonValue tree, String key,Map<String, Object> dataProvider, int recordCount, Object[][] obj,int objectDataSize) {
//
//        if (key != null)
//            System.out.print("Key " + key + ": ");
//        switch (tree.getValueType()) {
//
//            // Case 1
//            case OBJECT:
//
//                System.out.println("OBJECT");
//                JsonObject object = (JsonObject)tree;
//                objectDataSize =object.size();
//
//                for (String name : object.keySet())
//                    navigateTree(object.get(name), name,dataProvider,recordCount,obj,objectDataSize);
//
//                break;
//
//            // Case 2
//            case ARRAY:
//
//                System.out.println("ARRAY");
//                JsonArray array = (JsonArray)tree;
//                recordCount = ((JsonArray) tree).size();
//
//
//                for (JsonValue val : array)
//                    navigateTree(val, null,dataProvider,recordCount,obj,objectDataSize);
//
//                break;
//
//            // Case 3
//            case STRING:
//                JsonString st = (JsonString)tree;
//                System.out.println(st);
//                System.out.println("STRING " + st.getString());
//                dataProvider.put(key,st.getString());
//                addDataToObjectArray(dataProvider,recordCount,obj,objectDataSize,key);
//                break;
//
//            // Case 4
//            case NUMBER:
//
//                JsonNumber num = (JsonNumber)tree;
//                System.out.println("NUMBER" + num.toString());
//                dataProvider.put(key,num);
//                addDataToObjectArray(dataProvider,recordCount,obj,objectDataSize,key);
//                break;
//
//            // Case 5
//            case TRUE:
//                JsonBooleanFormatVisitor flag = ()tree;
//                System.out.println("NUMBER" + flag.toString());
//                dataProvider.put(key,flag);
//                addDataToObjectArray(dataProvider,recordCount,obj,objectDataSize,key);
//                break;
//
//
//            // Case 6
//            case FALSE:
//
//                // Case 7
//            case NULL:
//
//                // Print statement
//                System.out.println(
//                        tree.getValueType().toString());
//                break;
//            }
//    }
//
//    public static void addDataToObjectArray(Map<String,Object> dataProvider,int recordCount,Object[][] obj,int objectDataSize,String key){
//        int i = 0;
//
//        boolean isAdded=false;
//        Iterator iterator = dataProvider.entrySet().iterator();
//        while(iterator.hasNext()) {
//            iterator.next();
//            while(i < recordCount) {
//                int j = 0;
//                while (j < objectDataSize) {
//                    if (isEmpty(obj[i][j])) {
//                        obj[i][j] = dataProvider.get(key);
//                        isAdded = true;
//                        break;
//                    }
//                    j++;
//                }
//                if (isAdded) {
//                    dataProvider.clear();
//                    break;
//                }
//                i++;
//            }
//        }
//    }
//
//    public static boolean isEmpty(Object object) {
//        return object == null;
//    }
//}
