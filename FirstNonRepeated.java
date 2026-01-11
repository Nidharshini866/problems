public class FirstNonRepeated {
    public static void main(String[] args) {
        String s = "naveen";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean repeated = false;

            for (int j = i+1; j < s.length(); j++) {
                if (s.charAt(j) == c) {
                    repeated = true;
                    break;
                }
            }

            if (repeated) {
                System.out.println(c);
                break;
            }
        }
    }
}

