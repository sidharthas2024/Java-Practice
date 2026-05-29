public class stringex {
        public static void main(String[] args) {
            String string = "hello welcome";
            int count = 0;

            for(int i = 0; i < string.length(); i++) {
                if(string.charAt(i) != ' ')
                    count++;
            }


            System.out.println("Total number of characters : " + count);
        }
    }

