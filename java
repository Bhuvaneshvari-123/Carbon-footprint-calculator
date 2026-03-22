class Roman{
    public static void main(String[] args) {
        String roman="MCMXCIV";
        int result=romanToInt(roman);
         System.out.println("Roman: " + roman + " → Integer: " + result);
    }
    public static int romanToInt(String s){
        int result=0;
        int prev=0;
        for(int i=s.length()-1;i>=0;i--){
            int curr=getValue(s.charAt(i));
            if(curr<prev)
            result-=curr;
            else
            result+=curr;
        }
        return result;
        public static int getValue(char c) {
        switch(c) {
        case 'i':return 1;
        case 'v':return 5;
        case 'x':return 10;
        case 'L':return 50;
        case 'D':return 500;
        case 'M':return 1000;
        default:return 0;
}
    
        
        
    }
}