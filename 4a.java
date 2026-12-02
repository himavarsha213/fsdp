class student{
String name;
int age;
void set(String n,int a){
name=n;
age=a;
}
void dispaly(){
System.out.println("Name:"+name+"age:"+age);
}
}

public class 4a{
public static void main(String[] args){
student s1=new student();
student s2=new student();
s1.set("abc",19);
s2.set("hima",20);
s1.display();
s2.display();
}
}
