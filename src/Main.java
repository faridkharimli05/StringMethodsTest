public class Main {
    public static void main(String[] args) {

        String str  = "Farid Karimli Test";

        String trimmed = str.trim();

        System.out.println("Length: " + str.length());
        System.out.println("Trimmed: " + str.trim());
        System.out.println("Character: " + str.charAt(0));
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Character at index 2: " + str.charAt(2));
        System.out.println("Are the texts equal? " + str.equalsIgnoreCase("Farid karimli test"));
        System.out.println("Contains 'Program': " + trimmed.contains("Program"));
        System.out.println("Starts with 'Java': " + trimmed.startsWith("Java")); .
    }
}
