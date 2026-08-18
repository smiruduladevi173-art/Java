class student{

int num,rollno;
String name,dept;
float m1,m2;


student(){
num=2120874521;
rollno = 1002;
name = "sam";
dept = "IT";
m1 = 91;
m2 = 84;
}

void Showdetails(){
System.out.println("Roll no:"+rollno);
System.out.println("Name:"+name);
System.out.println("Departemnt:"+dept);
System.out.println("Number:"+num);
System.out.println("Mark 1:"+m1);
System.out.println("Mark 2:"+m2);
}

}

class latstudent extends  student{
    int latroll;

    latstudent() {
        latroll = 11230;
    }

    @Override
    void Showdetails() {
        super.Showdetails();
        System.out.println("Lateral Student Roll Number:"+latroll);
    }
     
}

public class Example2{
    public static void main(String[] args) {
        student s = new student();
        latstudent l = new latstudent();
       
        l.Showdetails();
    }


}