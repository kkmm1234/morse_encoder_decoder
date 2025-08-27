package morseEncoderDecoder;

import java.util.HashMap;
import java.util.Map;

public class decoder {
	
	private static Map<String, String> MorseMap2;//Instantiate map

    public decoder() {
        MorseMap2 = new HashMap<>();//create hash map
        //setting hash map key as morse and value as the letter using .put
        MorseMap2.put(".-", "a");
        MorseMap2.put("-...", "b");
        MorseMap2.put("-.-.", "c");
        MorseMap2.put("-..", "d");
        MorseMap2.put(".", "e");
        MorseMap2.put("..-.", "f");
        MorseMap2.put("--.", "g");
        MorseMap2.put("....", "h");
        MorseMap2.put("..", "i");
        MorseMap2.put(".---", "j");
        MorseMap2.put("-.-", "k");
        MorseMap2.put(".-..", "l");
        MorseMap2.put("--", "m");
        MorseMap2.put("-.", "n");
        MorseMap2.put("---", "o");
        MorseMap2.put(".--.", "p");
        MorseMap2.put("--.-", "q");
        MorseMap2.put(".-.", "r");
        MorseMap2.put("...", "s");
        MorseMap2.put("-", "t");
        MorseMap2.put("..-", "u");
        MorseMap2.put("...-", "v");
        MorseMap2.put(".--", "w");
        MorseMap2.put("-..-", "x");
        MorseMap2.put("-.--", "y");
        MorseMap2.put("--..", "z");
        MorseMap2.put(".----", "1");
        MorseMap2.put("..---", "2");
        MorseMap2.put("...--", "3");
        MorseMap2.put("....-", "4");
        MorseMap2.put(".....", "5");
        MorseMap2.put("-....", "6");
        MorseMap2.put("--...", "7");
        MorseMap2.put("---..", "8");
        MorseMap2.put("----.", "9");
        MorseMap2.put("-----", "0");
        MorseMap2.put("/", " ");
    }
    //method to convert letter to morse
    public static String decodeletter (String a) {//string a being passed in from decodeword method is morse
    	String Morse =MorseMap2.get(a);//using string a as a key to find its corresponding letter and setting it to morse string
    	return Morse;//returning the morse variable
    }
    
    public StringBuilder decodeWord(Map<Integer, String> list) {//passing in the map created in the read me file
    	StringBuilder finalOutput = new StringBuilder();
    	for (String line : list.values()) {//for loop to increment through the map and set each line value to string line
            String[] morseWords = line.split(" ");//spliting line into array of single words
            StringBuilder decodedLine = new StringBuilder();
            for (String morseWord : morseWords) {//for loop increments array and sets letter values to string morse word
                String letter = decoder.decodeletter(morseWord);//decode each letter in array
                if (letter == null) {
                    decodedLine.append("");//handles null vaules 
                } else {
                    decodedLine.append(letter);//appends the morse letter to a stringbuilder
                }
            }
            finalOutput.append(decodedLine.toString()).append("\n");//appending to the finaloutput string builder to be returned
        }
    	return finalOutput;
    }
}


