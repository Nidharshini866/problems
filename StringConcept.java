public class StringConcept {
    public static void main(String[] args) {
        String s = "aaabbbcc";
        char[] c = s.toCharArray();
        char visited = '\0';

        for (int i = 0; i < s.length(); i++) {
            
            if (c[i] != visited) { 
                 
                int count = 1;
                for (int j = i+1; j < s.length(); j++) {
                    if (c[i] == c[j]) {
                        count++;
                        c[j] = visited; 
                    }
                }
                System.out.print(count+""+c[i]);  
            }
        }
    }
}


////////////////////////////////////////////////////////////////////////////////////////////

























