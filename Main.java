//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Livre l = new Livre("Le Petit Prince", 1943, "Saint-Exupéry", 96);
        CD c = new CD("Bad", 1987, "Michael Jackson", 4);

        System.out.println(l);
        System.out.println(l.getDescription());

        System.out.println(c);
        System.out.println(c.getDescription());
        }
}