public class downcasting {

    public static void main(String[] args) {

        // Parent reference pointing to child object for real life scenario of runtime polymorphism
        SachinTendulkar p = new ArjunTendulkar();

    
        p.job();
        p.profession();//parent method called which is accessible for child also

        // we cant acess the specialized child method directly using downcasting 
        if (p instanceof ArjunTendulkar) {
            ArjunTendulkar arj = (ArjunTendulkar) p;
            arj.smoke();
        }
    }
}

class SachinTendulkar  {

    void job() {
        System.out.println("Plays cricket for India");
    }

    void profession() {
        System.out.println("Former International Cricketer");
    }
}

// Child class: Arjun Tendulkar
class ArjunTendulkar extends SachinTendulkar {

    void job() {
        System.out.println("Plays domestic cricket");
    }

    void profession() {
        System.out.println("All-rounder Cricketer");
    }

    // Specialized method of child class that we cant acess directly using parent refereence 
    void smoke() {
        System.out.println("Arjun Tendulkar smokes occasionally");
    }
}
