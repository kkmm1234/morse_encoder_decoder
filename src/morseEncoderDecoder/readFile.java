package morseEncoderDecoder;

import java.util.*;

import javax.swing.JTextField;

import java.io.*;

public class readFile {
	private Map<Integer, String> wordMap = new HashMap<>(); //Instance variable of Map
	
	public void load(JTextField file) throws Exception {//passing in file path from morsewindow
		String filepath = file.getText();//setting it to a string to be read into bufferreader
	    try (var br = new BufferedReader(new InputStreamReader(new FileInputStream(filepath)))) {//reading file
	        String read;
	        int i = 0;
	        while ((read = br.readLine()) != null) {//while loop runs through file while another line exists and assigns it to read variable
	            wordMap.put(i++, read); // Use i as the key and increment it make variable read the value
	        }
		} 
	    catch (Exception e) {//exception handler
		throw new Exception("[ERROR] Encountered a problem reading the File" + e.getMessage());		
		}
	}

	public Map<Integer, String> getSortedWords(){// method to return the map
		return wordMap;
		
	}
}
