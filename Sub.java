class Sub{
    public static void main(String[] args) {
        String str1 = "abcdefghijklmnopqrstuvwxyz";
        // for(int i=0;i<str1.length()-2;i++){
        //     System.out.println(str1.substring(i,i+3));
        // }
        for(int i=0;i<str1.length();i++){
            System.out.println(str1.charAt(i));
        }
    }
}