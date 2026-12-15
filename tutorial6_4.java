interface confidential{}

class document {
    String name;

    document(String name){
        this.name = name;
    }
};

class report extends document implements confidential{
    report(String name){
        super(name);
    }
};

class letter extends document{
    letter(String name){
        super(name);
    }
};

class invoice extends document implements confidential{
    invoice(String name){
        super(name);
    }
};

public class tutorial6_4 {

    public static void main(){

        document d1 =new report("Annual Report");
        document d2 =new letter("Customer Letter");
        document d3 =new invoice("Company Invoice");
        document[] documents ={d1, d2, d3};

        for (document d : documents){
            System.out.print(d.name + " : ");
            if (d instanceof confidential){
                System.out.println("Confidential");
            }else{
                System.out.println("Not Confidential");
            }
        }
    }
}

