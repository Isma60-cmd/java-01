public class Person {
    String name;
    int age;


    public static void main(String[] args) {
        Student one=new Student("Ashrat","BSc cytotech",20,"48439557053550");
      Student two=new Student("isma","computing",20,"2600703639");
     two.displayinfo();
    one.displayinfo();
    }
}
     class Student extends Person{
        public String course ;
        private String ID;

        Student(String name,String course,int age,String ID ){
            this.name=name;
            this.course=course;
            this.age=age;
            this.ID=ID;


        }
        public String getID(String ID){
            return ID;
        }
        public void setID(String ID){
            this.ID=ID;


        }
        public void displayinfo(){
            IO.println(name);
             IO.println(age);
             IO.println(course);
               IO.println(ID);

        }

    }

