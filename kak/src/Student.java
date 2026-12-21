public class Student {
    String name;
    int age;
    String group;

    public Student(){

    }

    public Student(String name, int age, String group) {
            this.name = name;
            this.age = age;
            this.group = group;
    }

    public Student(int age, String group) {
        this.name = "Default name";
        this.age = age;
        this.group = group;
    }

    public void toStudy(){
        System.out.println(this.name + " is studying.");
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return this.age;
    }
}

