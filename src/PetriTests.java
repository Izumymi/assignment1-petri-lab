public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        System.out.println("NORMAL CASES");
        Microbe a = new Microbe("A", "E.coli");
        check("Default energy and size", a.getEnergy() == 50 && a.getSize() == 1.0);
        check("New microbe is alive in generation 1", a.isAlive() && a.getGeneration() == 1);
        check("Rename", a.setName("Bob") && a.getName().equals("Bob"));
        check("Change size", a.setSize(1.5) && a.getSize() == 1.5);
        check("Round metabolism up", a.metabolism() == 5);
        check("Eat increases energy", a.eat(36) && a.getEnergy() == 86);
        a.live();
        check("Live spends energy", a.getEnergy() == 81);
        Microbe b = a.divide();
        check("Odd energy splits into two equal integers",
                b != null && b.getEnergy() == 40 && a.getEnergy() == 40);
        check("Daughter has the correct name and generation",
                b != null && b.getName().equals("Bob-g2") && b.getGeneration() == 2);
        check("Daughter inherits species and size",
                b != null && b.getSpecies().equals("E.coli") && b.getSize() == 1.5);

        PetriDish dish = new PetriDish("Lab", 4);
        Microbe weak = new Microbe("Weak", "X", 1, 1.0);
        Microbe last = new Microbe("Last", "X", 41, 1.0);
        check("Add three microbes", dish.add(a) && dish.add(weak) && dish.add(last));
        check("One tick, no division", dish.tick() == 0 && dish.getTickNumber() == 1);
        check("Dead microbe still occupies a slot", dish.getCount() == 3 && dish.countAlive() == 2);
        check("Average ignores dead microbes", dish.averageEnergy() == 36.5);
        check("Highest energy wins", dish.strongest() == last);
        dish.feedAll(5);
        check("Only living microbes eat", a.getEnergy() == 40 && last.getEnergy() == 43
                && weak.getEnergy() == 0);
        check("Removal preserves order", dish.removeDead() == 1 && dish.getCount() == 2
                && dish.get(0) == a && dish.get(1) == last && dish.get(2) == null);
        check("Freed slot can be reused", dish.add(b) && dish.get(2) == b);

        System.out.println("BOUNDARY CASES");
        Microbe zero = new Microbe("Zero", "X", 0, 0.5);
        check("Zero energy starts alive", zero.isAlive() && zero.getEnergy() == 0);
        zero.live();
        check("First live ends life at zero", !zero.isAlive() && zero.getEnergy() == 0);
        check("Both size limits are valid", zero.getSize() == 0.5 && zero.setSize(10.0)
                && zero.getSize() == 10.0);
        Microbe edge = new Microbe("Edge", "X", 79, 1.0);
        check("No division at 79", !edge.canDivide() && edge.divide() == null);
        check("Division possible at 80", edge.eat(1) && edge.canDivide());
        check("Large meal cannot overflow", edge.eat(Integer.MAX_VALUE) && edge.getEnergy() == 100);
        PetriDish empty = new PetriDish("Empty", 100);
        check("Empty dish", empty.getCapacity() == 100 && empty.strongest() == null
                && empty.averageEnergy() == 0.0 && empty.removeDead() == 0);
        PetriDish pair = new PetriDish("Pair", 2);
        Microbe parent = new Microbe("P", "X", 83, 1.0);
        pair.add(parent);
        check("Newborn waits until next tick", pair.tick() == 1 && pair.getCount() == 2
                && pair.get(1).getEnergy() == 40);
        check("First wins a tie", pair.strongest() == parent);
        pair.tick();
        check("Newborn spends energy on second tick", pair.get(1).getEnergy() == 37);
        PetriDish full = new PetriDish("Full", 1);
        full.add(new Microbe("Solo", "X", 83, 1.0));
        check("Full dish still costs parent energy", full.tick() == 0 && full.getCount() == 1
                && full.get(0).getEnergy() == 40);
        PetriDish dead = new PetriDish("Dead", 1);
        dead.add(zero);
        check("No living microbes", dead.strongest() == null && dead.averageEnergy() == 0.0
                && dead.removeDead() == 1 && dead.getCount() == 0);

        System.out.println("INVALID CASES");
        Microbe bad = new Microbe("  ", null, 500, Double.NaN);
        check("Blank name and null species", bad.getName().equals("microbe")
                && bad.getSpecies().equals("unknown"));
        check("Bad energy and NaN size", bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("Bad names leave name unchanged", !a.setName(null) && !a.setName("  ")
                && a.getName().equals("Bob"));
        check("Bad sizes leave size unchanged", !a.setSize(0.49) && !a.setSize(10.1)
                && !a.setSize(Double.NaN) && a.getSize() == 1.5);
        check("Nonpositive meals rejected", !a.eat(0) && !a.eat(-1) && a.getEnergy() == 40);
        check("Dead microbe cannot eat or divide", !zero.eat(50) && zero.divide() == null);
        PetriDish invalid = new PetriDish(null, 101);
        check("Invalid dish defaults", invalid.getLabel().equals("dish") && invalid.getCapacity() == 10);
        check("Invalid indexes return null", dish.get(-1) == null && dish.get(dish.getCount()) == null);
        check("Null and excess additions rejected", !invalid.add(null) && !full.add(a));

        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }
}
