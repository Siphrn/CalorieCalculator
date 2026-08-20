void main() {
    Scanner input = new Scanner(System.in);
    int age;
    int height;
    int weight;
    int activityLevel;
    char gender;

    System.out.println("Maintenance Calculator - SIPHRN");
    System.out.println("Enter all numbers as integers rounded down.");

    System.out.print("Enter Gender (M/F): ");
    gender = input.next().charAt(0);

    System.out.print("Enter your age: ");
    age = input.nextInt();

    System.out.print("Enter Weight (Kg): ");
    weight = input.nextInt();

    System.out.print("Enter Height (Cm): ");
    height = input.nextInt();

    System.out.print("""
            Activity Level:
            1. Sedentary: Little to no exercise, desk job
            2. Lightly Active: Light exercise or sports 1–3 days/week
            3. Moderately Active: Moderate exercise or sports 3–5 days/week
            4. Very Active: Hard exercise or sports 6–7 days/week
            5. Extra Active: Very hard daily exercise, physical job, or training twice a day
            Please Choose (1-5): """);
    activityLevel = input.nextInt();

    Calculator CalorieCalculator= new Calculator(age, height, weight, gender, activityLevel);
    CalorieCalculator.CalculateMaintenance();

    System.out.println("Your BMR = " + CalorieCalculator.BMR + " Calories");
    System.out.println("The maintenance for your activity level is: " + CalorieCalculator.Maintenance + " Calories");
}