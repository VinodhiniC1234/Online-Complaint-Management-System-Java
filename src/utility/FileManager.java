package utility;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;


public class FileManager {


    private static final String OUTPUT_FOLDER = "outputs/";


    // Save data into output file

    public static void saveData(String fileName, String data) {


        try {


            FileWriter writer =
                    new FileWriter(
                            OUTPUT_FOLDER + fileName,
                            true
                    );


            writer.write(data);
            writer.write("\n");

            writer.close();


        }
        catch(IOException e) {


            System.out.println(
                    "File Error : " + e.getMessage()
            );


        }


    }





    // Read file data

    public static void readData(String fileName) {


        try {


            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(
                                    OUTPUT_FOLDER + fileName
                            )
                    );


            String line;


            while((line = reader.readLine()) != null) {

                System.out.println(line);

            }


            reader.close();


        }
        catch(IOException e) {


            System.out.println(
                    "No data found"
            );


        }


    }



}