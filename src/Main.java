public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Sultan", "E.coli", 83, 1.0));
        dish.add(new Microbe("Paradox", "Bacillus", 5, 2.0));
        dish.add(new Microbe("Luna", "E.coli", 70, 0.5));
        dish.add(new Microbe("Alpha", "Bacillus", 36, 2.0));
        dish.add(new Microbe("Zet", "E.coli"));
        dish.printReport();

        for (int step = 1; step <= 8; step++) {
            System.out.println();
            if (step == 3) {
                System.out.println("Feeding each microbe 20 units");
                dish.feedAll(20);
            }
            int births = dish.tick();
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Daughters added: " + births + " | Dead removed: " + removed);
        }

        System.out.println();
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
