package utilis;

import java.util.Random;

public class DataGenerator {

    private static final Random random = new Random();

    public UserData generateUser() {
        UserData user = new UserData();
        user.setFirstName("First" + random.nextInt(1000));
        user.setLastName("Last" + random.nextInt(1000));
        user.setStreet(random.nextInt(999) + " Main Street");
        user.setCity("City" + random.nextInt(100));
        user.setState("State" + random.nextInt(50));
        user.setPinCode(String.valueOf(100000 + random.nextInt(900000)));
        user.setPhoneNumber("9" + (100000000 + random.nextInt(900000000)));
        user.setSsn(String.valueOf(100000000 + random.nextInt(900000000)));
        user.setUsername("User" + random.nextInt(10000));
        user.setPassword("Pass@" + random.nextInt(10000));
        return user;
    }
}