//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Programmer programmer = new Programmer("Aidana", "Programmer", "Peaksoft House");
        System.out.println(programmer);
        System.out.println(programmer.learn());
        System.out.println(programmer.walk());
        System.out.println(programmer.eat());
        System.out.println(programmer.coding());
        System.out.println();

        Dancer dancer = new Dancer("Aigerim", "Dancer", "Dancers");
        System.out.println(dancer);
        System.out.println(dancer.learn());
        System.out.println(dancer.walk());
        System.out.println(dancer.eat());
        System.out.println(dancer.dancing());
        System.out.println();

        Singer singer = new Singer("Dave Grohi", "Singer", "Foo Fighters");
        System.out.println(singer);
        System.out.println(singer.learn());
        System.out.println(singer.walk());
        System.out.println(singer.eat());
        System.out.println(singer.singing());
        System.out.println(singer.playGuitar());

    }
}