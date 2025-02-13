package ex6;

public class Ex6Student {
    private String name;
    private int age;
    private boolean active;

    public Ex6Student(){}

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public void setActive(boolean active){
        this.active = active;
    }

    public String getActiveString(){
        if(active){
            return "Yes";
        }
        else{
            return "No";
        }
    }

    public boolean getActiveBoolean(){
        return active;
    }
}
