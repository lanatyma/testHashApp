package max;

import java.util.Random;

public class Abstract {

    protected void random() {
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            System.out.println(7 + random.nextInt(6));
        }

    }




}

class Dog extends Abstract {


}