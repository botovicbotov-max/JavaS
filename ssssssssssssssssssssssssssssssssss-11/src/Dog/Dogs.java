package Dog;

public class Dogs {
    public String name;
    public int age;
    public String color_body;
    public String[] wool = {"Короткошерстная"};

    public int dog_sumator(int a, int b){
        return  a + b;
    }

    public void sound_bay_bay() {
        System.out.println("Гав-гав");
    }

    public boolean isEven(int j) {
        if (j % 2 == 0) {
            System.out.printf("Число чётное: %d\n", j);
            return true;
        } else {
            System.out.printf("Число нечётное: %d\n", j);
            return false;
        }
    }
}

