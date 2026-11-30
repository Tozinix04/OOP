public class Encapsulation {

    private String name;
    private String idNum;
    private String email;
    private int age;

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getIdNum() {
        return idNum;
    }

    public String getEmail() {
        return email;
    }

    public void setAge(int newAge) {
        age = newAge;
    }

    public void setName(String newName) {
        name = newName;
    }

    public void setIdNum(String newId) {
        idNum = newId;
    }
    public void setEmail(String newEmail) {
        email = newEmail;
    }

}