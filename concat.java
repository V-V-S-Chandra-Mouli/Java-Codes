public class concat {
    public static void main(String[] args) {
        String firstName = "1";
        String lastName = "";

        // Concatenate using concat() method
        String fullName = firstName.concat(" ").concat(lastName);

        System.out.println("Full Name: " + fullName);
    }
}
