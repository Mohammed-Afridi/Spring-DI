package beans;

public class Test {
    private String gender;
    private String profession;
    private int id;

    // Setter Dep Injection
    /*public void setGender(String gender) {
        this.gender = gender;
    }*/

    // Constructor Dep Injection
    public Test(String gender){
        this.gender = gender;
    }

    public Test(String gender,String profession){
        this.gender = gender;
        this.profession = profession;
    }

    public Test(String gender,String profession, int id){
        this.gender = gender;
        this.profession = profession;
        this.id = id;
    }


    public void hello(String name){
        System.out.println("Hello..."+gender+"/"+profession +" " +id +name);
    }
}
