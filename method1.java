class method1{
    static void name(){
        System.out.println("Giridharanathan");
    }
    static void welcomeMessage(){
        System.out.println("Welcome to the java");
    }
    static void number(){
        for(int i=0;i<=10;i++){
            System.out.println(i);
        }
    }
    static void add(int a ,int b){
        System.out.println(a+b);
    }
    static int square(int a){
        return a*a;
    }
    static int cube(int a){
        return a*a*a;
    }
    static boolean evenOdd(int a){
        if(a%2==0) return true;
        else return false;
    }
    static int largest(int a,int b){
        if(a>b) return a;
        else return b;
    }
    
    public static void main(String[] args) {
        name();
        welcomeMessage();
        number();
        add(5,6);
        System.out.println(square( 6));
        System.out.println(cube(3));
        System.out.println(evenOdd(8765));
        System.out.println(largest(56,78));






        
    }

}