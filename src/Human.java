import java.time.LocalDate;

public class Human {
    private String name;
    private int age;
    String city;
    String work;

    Human(String name, int age, String city, String work) {
        if(name == null|| name.isEmpty()||name.isBlank()){
            this.name = " 'Информация не указана' ";
        }
        else {
            this.name = name;
        }
        if(age <= 0){
            this.age = 0;
        }else{
            this.age=age;
        }
        this.city = city;
        this.work = work;
    }


    void Print(){
        System.out.println("Привет меня зовут "+ name+", я из города "+ city+ ", мне "+age+" лет, я работаю в "+ work);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if(name == null|| name.isEmpty()||name.isBlank()){
            this.name = " 'Информация не указана' ";
        }
        else {
            this.name = name;
        }
    }
}
