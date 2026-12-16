public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name, String species, int energy, double size) {
        this.name = (name == null || name.isBlank()) ? "microbe" : name;
        this.species = (species == null || species.isBlank()) ? "unknown" : species;
        this.energy = (energy >= 0 && energy <= 100) ? energy : 50;
        this.size = (size >= 0.5 && size <= 10.0) ? size : 1.0;
        generation = 1;
        alive = true;
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getEnergy() { return energy; }
    public double getSize() { return size; }
    public int getGeneration() { return generation; }
    public boolean isAlive() { return alive; }

    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setSize(double size) {
        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
            return true;
        }
        return false;
    }

    public boolean eat(int food) {
        if (!alive || food <= 0) {
            return false;
        }
        // Check the free space before adding to avoid integer overflow.
        if (food >= 100 - energy) {
            energy = 100;
        } else {
            energy += food;
        }
        return true;
    }

    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }

    public void live() {
        if (!alive) {
            return;
        }
        energy -= metabolism();
        if (energy <= 0) {
            energy = 0;
            alive = false;
        }
    }

    public boolean canDivide() {
        return alive && energy >= 80;
    }

    public Microbe divide() {
        if (!canDivide()) {
            return null;
        }
        energy /= 2;
        String newName = name + "-g" + (generation + 1);
        Microbe daughter = new Microbe(newName, species, energy, size);
        daughter.generation = generation + 1;
        return daughter;
    }

    public String toString() {
        String status = alive ? "alive" : "dead";
        return String.format("%-14s %-12s gen %d | energy %3d | size %s | %s",
                name, species, generation, energy, size, status);
    }
}
