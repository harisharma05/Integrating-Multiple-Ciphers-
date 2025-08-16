/**
 * An abstract class that represents a substitution cipher.
 * <p>
 * Implements {@link Cipher} interface for encrypting and decrypting text.
 * </p>
 * 
 * @author Hari Sharma
 * @version 1.0
 */
public abstract class Substitution implements Cipher{
    /**
     * ID check
     */
    private final char comp122252201804988 = 'X';
    /**
     * Encrypts a single character using the substitution rule.
     * @param c the character encrypted
     * @return the encrypted character
     */
    public abstract char encrypt(char c);
    /**
     * Decrypts a single character using the substitution rule.
     * @param c the character decrypted
     * @return the decrypted character
     */
    public abstract char decrypt(char c);

    /**
     * Encrypts a given plainText using a substitution cipher.
     * @param plainText the string to encrypt
     * @return the encryped string
     */
    @Override
    public String encrypt(String plainText){
        int encryptSize = plainText.length();
        char[] encryptedStr = new char[encryptSize];
        for (int i=0; i<encryptSize; i++){
            encryptedStr[i] = encrypt(plainText.charAt(i));
        }
        return new String (encryptedStr);
    }
    /**
     * Decrypts a given cipherText using a substitution cipher.
     * @param cipherText the string to decrypt
     * @return the decrypted string
     */
    @Override
    public String decrypt(String cipherText){
        int decryptSize = cipherText.length();
        char[] decryptedStr = new char[decryptSize];
        for (int i=0; i<decryptSize; i++){
            decryptedStr[i] = decrypt(cipherText.charAt(i));
        }
        return new String (decryptedStr);
    }

}