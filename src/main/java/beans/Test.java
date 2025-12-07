package beans;

public class Test {
    private String gender;

    // Setter Dep Injection
    public void setGender(String gender) {
        this.gender = gender;
    }

    public void hello(String name){
        System.out.println("Hello..."+gender+" " +name);
    }
}
