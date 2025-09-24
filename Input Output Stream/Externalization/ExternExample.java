
import java.io.Externalizable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;

class Car implements Externalizable {

    static int age;
    String name;
    int year;

    /*Mandatory public no arg constructor */
    public Car() {
        System.out.println("default");
    }

    Car(String n, int y) {
        name = n;
        year = y;
        age = 10;
    }

    /* Mandatory writeExternal method. */
    @SuppressWarnings("override")
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(name);
        out.writeInt(year);
        out.writeInt(age);
    }

    /* Mandatory readExternal method. */
    @SuppressWarnings("override")
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        System.out.println("readExternal");
        name = (String) in.readObject();
        year = in.readInt();
        age = in.readInt();
    }

    @SuppressWarnings("override")
    public String toString() {
        return ("Name : " + name + "\n" + "Year :" + year + "\n" + "age :" + age);

    }
}

public class ExternExample {

    @SuppressWarnings("UseSpecificCatch")
    public static void main(String[] args) {
        //create a car object
        Car car = new Car("MG Hector", 2019);
        Car newCar = null;

        //serialize the car
        try {
            FileOutputStream fo = new FileOutputStream("temp");
            ObjectOutputStream so = new ObjectOutputStream(fo);
            so.writeObject(car);
            so.flush();
        } catch (Exception e) {
            System.out.println(e);
        }

        //de -serialize the Car
        try {
            FileInputStream fi = new FileInputStream("tmp");
            ObjectInputStream si = new ObjectInputStream(fi);
            newCar = (Car) si.readObject();
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("The original car is");
        System.out.println(car);
        System.out.println("The new car is");
        System.out.println(newCar);
    }
}

/*The original car is
Name : MG Hector
Year :2019
age :10
The new car is
null
 */