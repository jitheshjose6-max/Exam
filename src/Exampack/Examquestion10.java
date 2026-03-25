package Exampack;
abstract class Appliance {
 public abstract void turnOn();
}
class Fan extends Appliance {
 @Override
 public void turnOn() {
     System.out.println("The fan is now on");
 }
}
class Light extends Appliance {
 @Override
 public void turnOn() {
     System.out.println("The light is now on.");
 }
}

public class Examquestion10 {
 public static void main(String[] args) {
     Appliance fan = new Fan();
     Appliance light = new Light();

     fan.turnOn();
     light.turnOn();
 }
}

