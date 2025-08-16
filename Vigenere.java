/**
 * Implements the Vigenere ciphre, a method of encrypting alphabetic text by using a series
 * of caesar ciphers based on the letters of a key.
 * <p>
 * Extends {@link Substitution} and usees a key to shift characters in the text.
 * The cipher uses a different shift for each character in the text based on the corresponding
 * character in the key.
 * </p>
 *
 * @author Hari Sharma
 * @version 1.0
 */
public class Vigenere extends Substitution{
    /**
     * ID Check
     */
    private final char comp122252201804988 = 'X'; 
    /**
     * The key used for the cipher, consisting of uppercase letters
     */
    private String key;
    /**
     * An array of shifts corresponding to the letters of the key
     */
    private int[] shifts;
    /**
     * Current position in the key
     */
    private int keyPos = 0;
    /**
     * Default constructor that initialises the cipher with an empty key
     * This constructor is used to create an empty cipher object before setting a key
     */
    public Vigenere(){
        this.key="";
        this.shifts = new int[0];

    }
    /**
     * Constructor that initialised the cipher with the given key
     * The key is used to generate a series of shifts corresponding to each letter in the key
     * @param key the key used for encryption and decryption(must contain uppercase letters)
     */
    public Vigenere(String key){
        this.key = key;
        this.shifts = new int[key.length()];
        for(int i =0; i<key.length(); i++){
            shifts[i] = key.charAt(i)-'A';
        }
    }
    /**
     * Encrypts a single character using the Vigenere cipher.
     * @param c the character to encrypt
     * @return the encrypted character
     */
    @Override
    public char encrypt(char c){
        if(!Character.isLetter(c)){
            // line 60 & 80 took way me way too long to figure out but it finally works 🙏
            keyPos++;
            return c;
        }
        if (keyPos>= shifts.length){
            keyPos=0;
        }
        int shift = shifts[keyPos];
        char encryptChar;
        // is there any way for me to implement the Caesar class into this to make this code-
        // -shorted - i tried it before but couldn't get it to work?
        if(Character.isLowerCase(c)){
            encryptChar=(char) ('a'+((c-'a'+shift)%26+26)%26);
        } else{
            encryptChar=(char) ('A'+((c-'A'+shift)%26+26)%26);
        }
        keyPos++;
        return encryptChar;
    }
    /**
     * Decrypts a single character using the Vigenere cipher
     * @param c the character to decrypt
     * @return the decrypted character
     */
    @Override
    public char decrypt(char c){
        if(!Character.isLetter(c)){
            keyPos++;
            return c;
        }
        if(keyPos>= shifts.length) {
            keyPos=0;
        }
        int shift = shifts[keyPos];
        char decryptChar;
        if(Character.isLowerCase(c)){
            decryptChar=(char) ('a'+((c-'a'-shift)%26+26)%26);
        } else{
            decryptChar=(char) ('A'+((c-'A'-shift)%26+26)%26);
        }
        keyPos++;
        return decryptChar;
    }
    /**
     * Main method to encrypt or decrypt a given text based on command-line arguements.
     * 
     * Expected Arguements:
     * <ul>
     *  <li>{@code encrypt} or {@code decrypt} - specifies the operation.</li>
     *  <li>A key string - defines the shift for each character.</li>
     *  <li>The text to be encrypted or decrypted.</li>
     * </ul>
     * Usage example:
     * <pre>{@code
     * java Vigenere encrypt KEY "hello"
     * }</pre>
     * @param args command-line arguments specifying the operation, key, and text
     */
    public static void main(String[] args){
        if(args.length!=3){
            if(args.length > 3){
                System.out.println("Too many parameters!");
                System.out.println("Usage: java Vigenere encrypt key \"cipher text\"");
            } else{
                System.out.println("Too few parameters!");
                System.out.println("Usage: java Vigenere encrypt key \"cipher text\"");
            }
            return;
        }
        String operation = args[0];
        String key = args[1];
        String text = args[2];
        Vigenere cipher = new Vigenere(key);
        String updText = "";
        if(operation.equals("encrypt")){
            for(int i =0; i<text.length(); i++){
                updText += cipher.encrypt(text.charAt(i));
            }
        } else if (operation.equals("decrypt")){
            for(int i =0; i<text.length(); i++){
                updText += cipher.decrypt(text.charAt(i));
            }
        } else{
            System.out.println("The first parameter must be \"encrypt\" or \"decrypt\"!");
            System.out.println("Usage: java Vigenere encrypt key \"cipher text\"");
            return;
        
        }
        System.out.println(updText);
    }

}
