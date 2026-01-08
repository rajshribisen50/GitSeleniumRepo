package DataPackage;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class DataReader {

    public void getjsonDatamap() throws IOException {
        //Read json to string
     String jsonContent= FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//test//java//DataPackage//dataprovider.json"));
      //String to hashmap jackson databind dependency add
        ObjectMapper mapper = new ObjectMapper();
        //List<HashMap<String,String>> data=mapper.readValue()


    }
}
