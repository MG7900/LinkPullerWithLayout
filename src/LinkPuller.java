import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class LinkPuller {
    //output storage variables
    public String Respond_message = "";
    public StringBuilder link_output = new StringBuilder("");
    public String link_result = "";

    public String htmlRead(String user_string, String user_link) {
        //resets previous search results when scanning a new link
        link_result = "";
        link_output = new StringBuilder("");
        Respond_message = "";

        try {
            System.out.println();
            URL url = new URL(user_link);
            System.out.println("User Designated Link: " + user_link);
            System.out.println("User Designated String: " + user_string);
            //Takes the plain text string you typed and validates/converts it into an official Java URL object
            URLConnection urlc = url.openConnection();
            //communication channel to that website's server
            urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
            //This line sets an HTTP request header that disguises Java program as a regular web browser (Mozilla on Windows) so websites don't block it as a bot
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(urlc.getInputStream())
            );
            //converts raw bytes into readable text characters, buffers the text so that the program reads it one line at a time

            String line;
            boolean found_match = false;
            //todo: add sufficient error messages✅
            //todo: add programmer specificed option. e.g. if programmer specified string = blank,✅
            //HTML line by line extraction
            while ( (line = reader.readLine()) != null ) {
                int end_index = 0;
                //todo: check filter through multiple lines✅

                //finds the href attribute on that line, skips that line if none found
                for (int x = 0; x < line.length(); x++) {
                    int start_index = line.indexOf("href=", x);

                    if(start_index == -1){
                        break;
                    }
                    //detects whether the URL on that line uses double or single quotes
                    if(line.charAt(start_index + 5) == '\''){
                        end_index = line.indexOf("'", start_index + 6);
                    } else if (line.charAt(start_index + 5) == '\"') {
                        end_index = line.indexOf('"', start_index + 6);
                    }
                    //todo: why does the code work when start_index is set to 6 and not when it is set to 5✅
                    //todo: make it look for single quotation marks too✅
                    //todo: add to index the index right after href=, to see it that is single quotes or double quotes, then check end_index accordingly to that✅

                    //extracts the URL inside the quotes and check if it matches the filter string
                    if(end_index != -1){
                        String new_substring = line.substring(start_index + 6, end_index);
                        if(new_substring.contains(user_string)) {
                            link_output.append("\n");
                            link_output.append(new_substring);
                            found_match = true;
                        }
                        x = end_index;
                        link_result = link_output.toString();
                    } else {
                        break;
                    }
                }
            }
            reader.close();

            //return results or error messages to notify the user if nothing matched or if pulling link failed
            if(!found_match){
                Respond_message = "Uh Oh! No link matched the chosen String!";
                return Respond_message;
            }

            return link_result;

        } catch(Exception ex) {
            Respond_message = "Invalid Link or connection failed!";
            return Respond_message;
        }
    }
}
