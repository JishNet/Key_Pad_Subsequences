class Main {
    static void keypad(String st,String[] kp,String store) {
        if(st.length()==0){
            System.out.print(store+" ");
            return ;
        }
        int num = st.charAt(0) -'0' ;
        String charcter = kp[num]  ;

        for(int i=0 ;i<charcter.length() ;i++) {
            keypad(st.substring(1),kp,store+charcter.charAt(i)) ;

        }
    }
    public static void main(String... args) {
        String num = "259" ;

        String keypad[] = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"} ;
        String store = "" ;
        keypad(num,keypad,store) ;

    }
}
