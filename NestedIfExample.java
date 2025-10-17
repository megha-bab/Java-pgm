public class NestedIfExample {
    public static void main(String[] args){
        int age=25;
        boolean hasLicense = true;
        if(age>=18) {
            if(hasLicense){
                System.out.println("You can drive");
            } else {
                System.out.println("You need license");
            }
        }
        else{
            System.out.println("you are too young");
        }
        
    }
}
