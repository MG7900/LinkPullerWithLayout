import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class LinkPuller {

    public String user_string;
    public String user_link;

    public static void main(String[] args) {

        LinkPuller getlink = new LinkPuller();
        getlink.read_inputs();
        getlink.htmlRead();
    }

    public void read_inputs(){
        Scanner myObj = new Scanner(System.in);  // Create a Scanner object
        System.out.println("User Designated Link: ");
        user_link = myObj.nextLine();
        if(programmer_designated_string != ""){
            System.out.println("Programmer Designated String Filter: " + programmer_designated_string);
            user_string = programmer_designated_string;
        } else {
            System.out.println("User Designated String Filter: ");
            user_string = myObj.nextLine();  // Read user input
            System.out.println("User Designated String Filter: " + user_string);
        }
        System.out.println("User Designated Link: " + user_link);
        // Output user input
    }

    public void htmlRead() {

        try {
            System.out.println();
            System.out.print("hello \n");
            URL url = new URL(user_link);
            //Takes the plain text string you typed and validates/converts it into an official Java URL object

            URLConnection urlc = url.openConnection();
            //communication channel to that website's server
            urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
            //This line sets an HTTP request header that disguises Java program as a regular web browser (Mozilla on Windows) so websites don't block it as a bot
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(urlc.getInputStream())
            );
            //converts raw bytes into readable text characters, buffers the text so that the program reads it one line at a time
            System.out.println("Valid Link!");

            String line;
            boolean found_match = false;
            //todo: add sufficient error messages
            //todo: add programmer specificed option. e.g. if programmer specified string = blank,✅

            while ( (line = reader.readLine()) != null ) {
                //find if there are multiple https in one line
                //use the string challenges
                int end_index = 0;
//                int link_count = 0;
//                int count_index_Of = 0;
//                int index = 0;

                //String href_finder = "href";

                //todo: check filter through multiple lines✅

                for (int x = 0; x < line.length(); x++) {
                    //System.out.println("start reading indexes");
                    int start_index = line.indexOf("href=", x);
                    //fix this isssue✅

                    if(start_index == -1){
                        break;
                    }
                    //System.out.println("hi");
                    //the code DID NOT GET to the "hi" line; ergo, the error lies above

                    if(line.charAt(start_index + 5) == '\''){
                        end_index = line.indexOf("'", start_index + 6);
                    } else if (line.charAt(start_index + 5) == '\"') {
                        end_index = line.indexOf('"', start_index + 6);
                    }
                    //todo: why does the code work when start_index is set to 6 and not when it is set to 5✅
                    //todo: make it look for single quotation marks too✅
                    //todo: add to index the index right after href=, to see it that is single quotes or double quotes, then check end_index accordingly to that✅

                    if(end_index != -1){
                        //System.out.println("end_index ！= -1");
                        String new_substring = line.substring(start_index + 6, end_index);
                        if(new_substring.contains(user_string)) {
                            System.out.println(new_substring);
                            found_match = true;
                        }
                        x = end_index;
                    } else {
                        break;
                    }
                }
            }
            reader.close();

            if(!found_match){
                System.out.println("Uh Oh! No link matched the chosen String!");
            }

        } catch(Exception ex) {
            System.out.println("Invalid Link or connection failed!");
            System.out.println(ex);

        }
    }
}
