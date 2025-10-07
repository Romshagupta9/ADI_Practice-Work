ass Main {
    //int count=0;
    public static int noc(String s,int n){
        int a=0;
        if(n==0){
            System.out.println(s);
            return 1;
        };
        if(s.length()==0 || s.charAt(s.length()-1)!='H'){
             a=noc(s + "H", n - 1);
        }
       int  b=noc(s + "T", n - 1); 
        
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int n=sc.nextInt();
        int v=noc(" ",n);
        System.out.println(v);
    }
}
