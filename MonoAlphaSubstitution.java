/**
 * Implements a monoalpha substitution cipher, where each character in the plainText is mapped
 * to a character in the ciphertext based on a translation table.
 * <p>
 * Extends {@link Substitution} and provides methods for encrypting and decrypting 
 * text using a mapping of predefined characters.
 * </p>
 * 
 * @author Hari Sharma
 * @version 1.0
 */
public class MonoAlphaSubstitution extends Substitution{
    /**
     * ID Check
     */
    private final char comp122252201804988 = 'X';
    /**Translation table mapping all ASCII values to their respective substitutions
     * 
     */
    protected char[] translationTable = new char[128];
    /**
     * Default constructor that initialises the translation table with each character mapping
     * to itself.
     */
    public MonoAlphaSubstitution(){
        for (char c=0; c<128;c++){
            translationTable[c] = c;
        }
    }
    /**
     * Constructor that initialised the translation table based on a provided key.
     * @param s the substitution key defining character mappings
     */
    public MonoAlphaSubstitution(String s){
        int sSize = s.length();
        for (char c=0; c<128;c++){
            translationTable[c] = c;
        }
        for(int i=0; i<sSize; i+=2) {
            char prev = s.charAt(i);
            char next = s.charAt(i+1);
            translationTable[prev] = next;
        }
    }
    /**
     * Encrypts a single character using the translation table
     * @param c the character to encrypt
     * @return  the encrypted character
     */
    @Override
    public char encrypt(char c){
        return translationTable[c];
    }
    /**
     * Decrypts a single character by finding the original character in the translation
     * table
     * @param c the character to decrypt
     * @return the decrypted character
     */
    @Override
    public char decrypt(char c){
        for(char i = 0; i<128; i++){
            if (translationTable[i] == c) {
                return i;
            }
        } 
        return c;
    }
    /**
     * Main method to encrypt or decrypt a given text based on command-line arguements.
     * 
     * Expected Arguements:
     * <ul>
     *  <li>{@code encrypt} or {@code decrypt} - specifies the operation.</li>
     *  <li>A substitution key as a string - defines the character mappings.</li>
     *  <li>The text to be encrypted or decrypted.</li>
     * </ul>
     * Usage example:
     * <pre>{@code
     * java MonoAlphaSubstitution encrypt "ABCD" "ACDC"
     * }</pre>
     * @param args command-line arguments specifying the operation, key, and text
     */
    public static void main(String[] args){
        if (args.length != 3){
            if (args.length > 3){
                System.out.println("Too many parameters!");
                System.out.println("Usage: java MonoAlphaSubstitution encrypt key \"cipher text\"");
            } else{
                System.out.println("Too few parameters!");
                System.out.println("Usage: java MonoAlphaSubstitution encrypt key \"cipher text\"");
            }
            return;
        }
        String operation = args[0];
        String mapping = args[1];
        String text = args[2];
        MonoAlphaSubstitution cipher = new MonoAlphaSubstitution(mapping);
        if(operation.equals("encrypt")){
            System.out.println(cipher.encrypt(text));
        } else if (operation.equals("decrypt")){
            System.out.println(cipher.decrypt(text));
        } else{
            System.out.println("The first parameter must be \"encrypt\" or \"decrypt\"!");
            System.out.println("Usage: java MonoAlphaSubstitution encrypt key \"cipher text\"");
        }
    }

}