
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ReflectApp {

    public static void main(String args[]) {
        String parm = args[0];
        Class className = null;
        try {
            className = Class.forName(parm);
        } catch (ClassNotFoundException ex) {
            System.out.println("Not a class or interface.");
            System.exit(0);
        }
        describeClassOrInterface(className, parm);
    }

    static void describeClassOrInterface(Class className, String name) {
        displayModifiers(className.getModifiers());
        displayFields(className.getDeclaredFields());
        displayMethods(className.getDeclaredMethods());
        if (className.isInterface()) {
            System.out.println("Interface: " + name);
        } else {
            System.out.println("Class: " + name);
            displayInterfaces(className.getInterfaces());
            displayConstructors(className.getDeclaredConstructors());
        }
    }

    static void displayModifiers(int m) {
        System.out.println("Modifiers:" + Modifier.toString(m));
    }

    static void displayInterfaces(Class[] interfaces) {
        if (interfaces.length > 0) {
            System.out.println("Interfaces: ");
            for (int i = 0; i < interfaces.length; ++i) {
                System.out.println(interfaces[i].getName());
            }
        }
    }

    static void displayFields(Field[] fields) {
        if (fields.length > 0) {
            System.out.println("Fields: ");
            for (int i = 0; i < fields.length; ++i) {
                System.out.println(fields[i].toString());
            }
        }
    }

    static void displayConstructors(Constructor[] constructors) {
        if (constructors.length > 0) {
            System.out.println("Constructors:");
            for (int i = 0; i < constructors.length; ++i) {
                System.out.println(constructors[i].toString());

            }
        }
    }

    static void displayMethods(Method[] methods) {
        if (methods.length > 0) {
            System.out.println("Methods: ");
            for (int i = 0; i < methods.length; ++i) {
                System.out.println(methods[i].toString());
            }

        }
    }
}


/*
 java ReflectApp java.lang.String  //command deni hai
 Modifiers:public final
Fields: 
private final byte[] java.lang.String.value
private final byte java.lang.String.coder
private int java.lang.String.hash
private boolean java.lang.String.hashIsZero
private static final long java.lang.String.serialVersionUID
static final boolean java.lang.String.COMPACT_STRINGS
private static final java.io.ObjectStreamField[] java.lang.String.serialPersistentFields
private static final char java.lang.String.REPL
public static final java.util.Comparator java.lang.String.CASE_INSENSITIVE_ORDER
static final byte java.lang.String.LATIN1
static final byte java.lang.String.UTF16
Methods:
byte[] java.lang.String.value()
public boolean java.lang.String.equals(java.lang.Object)
public int java.lang.String.length()
 */