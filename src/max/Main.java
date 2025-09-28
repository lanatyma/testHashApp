package max;

import java.util.HashMap;
import java.util.Map;

public class Main {

    static class Entity {
        public String name;
        public int age;

        public Entity(String name, int age) {
            super();
            this.name = name;
            this.age = age;
        }

        @Override
        public int hashCode() {
            return (name + age).hashCode();
        }
    }


    public static void main(String[] args) {
        Entity entity1 = new Entity("GO", 16);
        Entity entity2 = new Entity("WENT", 19);

        Map<Entity,String> hashmap = new HashMap();

        hashmap.put(entity1, "RSA1321");
        System.out.println(hashmap.containsKey(entity1));
        System.out.println(hashmap.containsKey(entity2));

        entity1.name = "WENT";
        System.out.println(hashmap.containsKey(entity1));
        System.out.println(hashmap.containsKey(entity2));
    }
}
