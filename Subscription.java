class Subscription{
    String name;
    int days;
    String planType;
    int rate;
    Subscription(String name){
        this.name=name;
        this.days=7;
        this.rate=100;
    }
    Subscription(String name, int days){
        this.name=name;
        this.days=days;
        this.rate=90;
    }
    Subscription(String name, int days, String planType){
        this.name=name;
        this.days=days;
        this.planType=planType;
        if (planType.equalsIgnoreCase("Basic")){
            this.rate=80;
        } else{
            this.rate=120;
        }
    }
    double calculateAmount(){
        double total=days*rate;
        if(days>15){
            total=total-(total*10/100);
        }
        return total;
    }
}
public class Main{
    public static void main(String[] args){
        Subscription s1=new Subscription("Arun");
        Subscription s2=new Subscription("Meera", 10);
        Subscription s3=new Subscription("Ravi", 20, "Premium");

        double a1=s1.calculateAmount();
        double a2=s2.calculateAmount();
        double a3=s3.calculateAmount();
        System.out.println("Arun: " + (int)a1);
        System.out.println("Meera: " + (int)a2);
        System.out.println("Ravi: " + (int)a3);
        String highestName=s1.name;
        double highest=a1;

        if(a2>highest){
            highest=a2;
            highestName=s2.name;
        }

        if(a3>highest) {
            highest=a3;
            highestName=s3.name;
        }

        System.out.println("\nHighest Payer: " + highestName);
    }
}
