public class Main {
    public static void main(String[] args) {
        // веткаЗадача 1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;

        System.out.println("Значение переменной dog: " + dog);
        System.out.println("Значение переменной cat: " + cat);
        System.out.println("Значение переменной paper: " + paper);

        // Задача 2
        var newDog = dog + 4;
        var newCat = cat + 4;
        var newPaper = paper + 4;

        System.out.println("\nНовые значения (увеличены на 4):");
        System.out.println("newDog: " + newDog);
        System.out.println("newCat: " + newCat);
        System.out.println("newPaper: " + newPaper);

        // Задача 3
        var reducedDog = dog - 3.5;
        var reducedCat = cat - 1.6;
        var reducedPaper = paper - 7639;

        System.out.println("\nУменьшенные значения:");
        System.out.println("reducedDog: " + reducedDog);
        System.out.println("reducedCat: " + reducedCat);
        System.out.println("reducedPaper: " + reducedPaper);

        // Задача 4
        var friend = 19;
        System.out.println("\nНачальное значение friend: " + friend);

        friend = friend + 2;
        System.out.println("После увеличения на 2: " + friend);

        friend = friend / 7;
        System.out.println("После деления на 7: " + friend);

        // Задача 5
        var frog = 3.5;
        System.out.println("\nНачальное значение frog: " + frog);

        frog = frog * 10;
        System.out.println("После умножения на 10: " + frog);

        frog = frog / 3.5;
        System.out.println("После деления на 3.5: " + frog);

        frog = frog + 4;
        System.out.println("После добавления 4: " + frog);

        // Задача 6
        var boxer1Weight = 78.2;
        var boxer2Weight = 82.7;

        var totalWeight = boxer1Weight + boxer2Weight;
        System.out.println("\nОбщая масса двух бойцов: " + totalWeight + " кг");

        var weightDifference = boxer2Weight - boxer1Weight;
        System.out.println("Разница между массами бойцов: " + weightDifference + " кг");

        // Задача 7
        var remainder = boxer2Weight % boxer1Weight;
        System.out.println("\nОстаток от деления " + boxer2Weight + " на " + boxer1Weight + ": " + remainder + " кг");

        // Задача 8
        var totalHours = 640;
        var hoursPerEmployee = 8;

        var numberOfEmployees = totalHours / hoursPerEmployee;
        System.out.println("\nВсего работников в компании — " + numberOfEmployees + " человек");

        var newNumberOfEmployees = numberOfEmployees + 94;
        var newTotalHours = newNumberOfEmployees * hoursPerEmployee;
        System.out.println("Если в компании работает " + newNumberOfEmployees + " человек, то всего " +
                newTotalHours + " часов работы может быть поделено между сотрудниками");
    }
}