/**
 * Implements a caesar cipher, a substitution cipher that shifts the alphabet by a given
 * shift value.
 * <p>
 * Extends {@link MonoAlphaSubstitution} and overrides the translation table to implement
 * the caesar using a shift value.
 * </p>
 * 
 * @author Hari Sharma
 * @version 1.0
 */
public class Caesar extends MonoAlphaSubstitution{
    /**
     * ID Check
     */
    private final char comp122252201804988 = 'X';
    /**
     * Shift value used for the caesar cipher.
     */
    private int shift;
    /**
     * Default constructor that initialises the shift value to 0 and sets up the translation
     * table using the default values.
     */
    public Caesar(){
        super();
        this.shift=0;
    }
    /**
     * Constructor that initialises the shift value based on the given key and modifies the
     * translation table to apply the cipher.
     * The key is adjusted to fit within the alphabet range(0-25) and is used to map each
     * letter to a shifted letter.
     * @param key the shift value for the cipher
     */
    public Caesar(int key){
        super();
        this.shift=(key+12225)% 26;
        for (char c=0;c <128; c++){
            if (Character.isLetter(c)){
                if(Character.isLowerCase(c)){
                    translationTable[c] = (char) ('a'+((c-'a'+shift)%26+26)%26);
                } else if (Character.isUpperCase(c)) {
                    translationTable[c] = (char)('A'+((c-'A'+shift)%26+26)%26);
                }
            }
        }
    }
    /**
     * Main method to encrypt or decrypt a given text based on command-line arguements.
     * 
     * Expected Arguements:
     * <ul>
     *  <li>{@code encrypt} or {@code decrypt} - specifies the operation.</li>
     *  <li>The shift value(key) - defines the number of positions to shift the alphabet.</li>
     *  <li>The text to be encrypted or decrypted.</li>
     * </ul>
     * Usage example:
     * <pre>{@code
     * java Caesar encrypt 3 "hello"
     * }</pre>
     * @param args command-line arguments specifying the operation, key, and text
     */
    public static void main(String[] args){
        if(args.length!=3){
            if(args.length > 3){
                System.out.println("Too many parameters!");
                System.out.println("Usage: java Caesar encrypt n \"cipher text\"");
            } else{
                System.out.println("Too few parameters!");
                System.out.println("Usage: java Caesar encrypt n \"cipher text\"");
            }
            return;
        }
        String operation = args[0];
        int shift = Integer.parseInt(args[1]);
        String text = args[2];
        Caesar cipher = new Caesar(shift);
        if(operation.equals("encrypt")){
            System.out.println(cipher.encrypt(text));
        } else if (operation.equals("decrypt")){
            System.out.println(cipher.decrypt(text));
        } else{
            System.out.println("The first parameter must be \"encrypt\" or \"decrypt\"!");
            System.out.println("Usage: java Caesar encrypt key \"cipher text\"");
        }
    }
}
