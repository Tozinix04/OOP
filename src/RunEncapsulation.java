public class RunEncapsulation {

    public static void main(String args[]) {

        Encapsulation encap = new Encapsulation();
        encap.setName("James");
        encap.setAge(20);
        encap.setIdNum("12343ms");
        encap.setEmail("jamesbond99@gmail.com");


        System.out.print("Name : " + encap.getName() + " \nAge : "
                + encap.getAge() + " \nEmail : " + encap.getEmail());

        }
    }
