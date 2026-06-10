//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Address address = new Address("London");
        UserImmutable user = new UserImmutable(address, "Alex");

        address.setCity("Taganrog");

        UserImmutable user2 = new UserImmutable(address, "Kate");

        address.setCity("Vologda");

        System.out.println(user.getAddress().getCity());
        System.out.println(user2.getAddress().getCity());

    }

}
