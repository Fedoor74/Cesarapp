package org.example;//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

public class CaesarCipher {
    private static final String LATIN = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String CYRILLIC = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";

    public static String encrypt(String text, int key, boolean isCyrillic) {
        if (text == null) {
            return null;
        } else {
            StringBuilder result = new StringBuilder();
            String alphabet = isCyrillic ? "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ" : "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
            int size = alphabet.length();

            for(char c : text.toCharArray()) {
                if (Character.isLetter(c)) {
                    boolean isLower = Character.isLowerCase(c);
                    char upperC = Character.toUpperCase(c);
                    int index = alphabet.indexOf(upperC);
                    if (index != -1) {
                        int shiftedIndex = (index + key % size + size) % size;
                        char shiftedChar = alphabet.charAt(shiftedIndex);
                        result.append(isLower ? Character.toLowerCase(shiftedChar) : shiftedChar);
                    } else {
                        result.append(c);
                    }
                } else {
                    result.append(c);
                }
            }

            return result.toString();
        }
    }

    public static String decrypt(String text, int key, boolean isCyrillic) {
        return encrypt(text, -key, isCyrillic);
    }

    public static EncryptionResult encryptWithInfo(String text, int key, boolean isCyrillic) {
        if (text == null) {
            return new EncryptionResult((String)null, false);
        } else {
            StringBuilder result = new StringBuilder();
            String alphabet = isCyrillic ? "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ" : "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
            int size = alphabet.length();
            boolean modified = false;

            for(char c : text.toCharArray()) {
                if (Character.isLetter(c)) {
                    boolean isLower = Character.isLowerCase(c);
                    char upperC = Character.toUpperCase(c);
                    int index = alphabet.indexOf(upperC);
                    if (index != -1) {
                        int shiftedIndex = (index + key % size + size) % size;
                        char shiftedChar = alphabet.charAt(shiftedIndex);
                        result.append(isLower ? Character.toLowerCase(shiftedChar) : shiftedChar);
                        modified = true;
                    } else {
                        result.append(c);
                    }
                } else {
                    result.append(c);
                }
            }

            return new EncryptionResult(result.toString(), modified);
        }
    }

    public static class EncryptionResult {
        public final String text;
        public final boolean wasModified;

        public EncryptionResult(String text, boolean wasModified) {
            this.text = text;
            this.wasModified = wasModified;
        }
    }
}