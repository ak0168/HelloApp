public class Main {
    public static void main(String[] args)
    {
        String name;
        StringBuilder names = new StringBuilder();
        for(String temp : args)
        {
            names.append(temp).append(", ");
        }
        if(args.length == 0)
        {
            System.out.println("Hello, World!");
        }
        else
        {
            names.setLength(names.length() - 2);
            System.out.println("Hello, " + names + "!");
        }
    }
}
