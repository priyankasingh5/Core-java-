public class GetBytes {
    public static void main(String[] args) {
        String Str1 = new String("Welcome to Tutorials of string");
        try {
            byte[] Str2 = Str1.getBytes();
            for (int i = 0; i < Str2.length; i++) {
                System.out.println(Str2[i]);
            }
        } catch (Exception e) {
            System.out.println("Unsupported character set");
        }
    }
}
/*87
101
108
99
111
109
101
32
116
111
32
84
117
116
111
114
105
97
108
115
32
111
102
32
115
116
114
105
110
103
 */