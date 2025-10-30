//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        var dog = 8;
        dog = dog + 4;
        dog = (int) (dog - 3.5);
        System.out.println(dog);
        var cat = 3.6;
        cat = cat + 4;
        cat = cat - 1.6;
        System.out.println(cat);
        var paper = 763789;
        paper = paper + 4;
        paper = paper - 7639;
        System.out.println(paper);

        var friend = 19;
        friend = friend + 2;
        friend = friend / 7;
        System.out.println(friend);

        var frog = 3.5;
        frog = frog * 10;
        frog = frog / 3.5;
        frog = frog + 4;
        System.out.println(frog);

        var boxer1 = 78.2;
        var boxer2 = 82.7;
        var figherWeights = boxer1 + boxer2;
        var fighterDiff = boxer2 - boxer1;
        System.out.println("общий вес бойцов " + figherWeights + "кг");
        System.out.println("разница в весе " + fighterDiff + "кг");
        var weightDiff = boxer2 - boxer1;
        System.out.println(weightDiff);
        var difference = boxer2 % boxer1;
        System.out.println(difference);

        var allTime = 640;
        var workTime = 8;
        var person = allTime / workTime;
        System.out.println("всего работиков в компании" + person);
        var workers = 94;
        System.out.println("если в компании 94 работника, значит между работниками будет поделено " + workers * workTime + "часов ");
    }
}
