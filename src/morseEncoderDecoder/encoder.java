package morseEncoderDecoder;

import java.util.*;
import java.lang.Character;

public class encoder {
   
	private Map<String, String> MorseMap;//Instantiate map
	 

    public encoder() {
        MorseMap = new HashMap<>();//create hash map
        //setting hash map key as letters and value as the morse using .put
        MorseMap.put("a", ".-");
        MorseMap.put("b", "-...");
        MorseMap.put("c", "-.-.");
        MorseMap.put("d", "-..");
        MorseMap.put("e", ".");
        MorseMap.put("f", "..-.");
        MorseMap.put("g", "--.");
        MorseMap.put("h", "....");
        MorseMap.put("i", "..");
        MorseMap.put("j", ".---");
        MorseMap.put("k", "-.-");
        MorseMap.put("l", ".-..");
        MorseMap.put("m", "--");
        MorseMap.put("n", "-.");
        MorseMap.put("o", "---");
        MorseMap.put("p", ".--.");
        MorseMap.put("q", "--.-");
        MorseMap.put("r", ".-.");
        MorseMap.put("s", "...");
        MorseMap.put("t", "-");
        MorseMap.put("u", "..-");
        MorseMap.put("v", "...-");
        MorseMap.put("w", ".--");
        MorseMap.put("x", "-..-");
        MorseMap.put("y", "-.--");
        MorseMap.put("z", "--..");
        MorseMap.put("1", ".----");
        MorseMap.put("2", "..---");
        MorseMap.put("3", "...--");
        MorseMap.put("4", "....-");
        MorseMap.put("5", ".....");
        MorseMap.put("6", "-....");
        MorseMap.put("7", "--...");
        MorseMap.put("8", "---..");
        MorseMap.put("9", "----.");
        MorseMap.put("0", "-----");
        MorseMap.put(" ", "/");
    }
    
    public String encodeletter (String a) {//passing in letter form encodeword method
    	String Morse =MorseMap.get(a);//finding the morse value using letter as a key
    	return Morse;//returning morse
    }
    
    public StringBuilder encodeword(Map<Integer, String> list) {//passing in the map created in the read me file
    	StringBuilder finalOutput = new StringBuilder();
    	for(int j = 0; j < list.size(); j++)//for loop to run through the full list
		{
			String word = list.get(j);//using the increment value j to get each value out of the list
			encoder encoder = new encoder();////Instantiate the encoder
			char[] letters = word.toCharArray();//setting letters to a char array
			for (char letter : letters) {//incrementing through letters assigning values to letter
				char lowercase = Character.toLowerCase(letter);//setting all letters to lowercase
				String morseCode = encoder.encodeletter(String.valueOf(lowercase));//send letters to encodeletter method
				if(morseCode == null) {
					finalOutput.append("");//handles null values
				}
				else {
					finalOutput.append(morseCode).append(" ");//appends the morse to a string builder to be returned
				}
			}
			finalOutput.append("\n");//adds new line each time its run through a line
		}
    	return finalOutput;
    }
}
