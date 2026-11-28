import java.io.File;

public class P13b3 {
    public static void main(String[] args) {
        String target = args.length > 0 ? args[0] : ".";
        File f = new File(target);

        if (!f.exists()) {
            System.out.println("Path does not exist: " + target);
            return;
        }

        if (f.isFile()) {
            System.out.println("It is a file. Size = " + f.length() + " bytes");
        } else if (f.isDirectory()) {
            System.out.println("It is a directory. Files inside:");
            String[] entries = f.list();
            if (entries != null) {
                for (String name : entries) {
                    System.out.println(" - " + name);
                }
            }
        }
    }
}
