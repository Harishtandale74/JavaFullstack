import java.security.Security;

public class nationIndia {

    public static void main(String[] args) {

    
        displayProtection(new SecurityForce());
        displayProtection(new Army());
           SecurityForce sf = new Army();
            Army army = (Army) sf;
            army.useWeapon();


        displayProtection(new Navy());
         sf = new Navy();
            Navy navy = (Navy) sf;
            navy.useShip();


        displayProtection(new AirForce());
        sf = new AirForce();
            AirForce airforce = (AirForce) sf;
            airforce.usePlane();

    }

    static void displayProtection(SecurityForce sf) {
        sf.protect();
    }
}

class SecurityForce {

    void protect() {
        System.out.println("Protect Nation");
    }
}

class Army extends SecurityForce {

    void protect() {
        System.out.println("Army protects land borders using weapons");
    }
    void useWeapon() {
        System.out.println("Army uses weapons");
    }
}

class Navy extends SecurityForce {

    void protect() {
        System.out.println("Navy protects oceans using ships");
    }
    void useShip() {
        System.out.println("Navy uses ships");
    }
}


class AirForce extends SecurityForce {

    void protect() {
        System.out.println("AirForce protects airspace using planes");
    }
    void usePlane() {
        System.out.println("AirForce uses planes");
    }
}
