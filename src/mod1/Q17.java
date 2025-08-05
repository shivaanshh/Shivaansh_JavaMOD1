public class Q17 {
    public static void main(String[] args) {
        String[] identifiers = {"_name", "$value", "1value", "int", "value123"};

        for (String id : identifiers) {
            boolean valid = Character.isJavaIdentifierStart(id.charAt(0));
            for (int i = 1; i < id.length() && valid; i++) {
                if (!Character.isJavaIdentifierPart(id.charAt(i))) valid = false;
            }
            if (id.equals("int")) valid = false; // keyword check
            System.out.println(id + ": " + (valid ? "Valid" : "Invalid"));
        }
    }
}
