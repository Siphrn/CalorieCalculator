public class Calculator {
    public int age;
    public int height;
    public int weight;
    public int activityLevel;
    public double activityLevelMultiplier;
    public char gender;
    public double BMR;
    public double Maintenance;

    public Calculator(int age, int height, int weight, char gender, int activityLevel) {
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.gender = gender;
        this.activityLevel = activityLevel;
        switch (activityLevel) {
            case 1:
                this.activityLevelMultiplier = 1.2;
                break;
            case 2:
                this.activityLevelMultiplier = 1.375;
                break;
            case 3:
                this.activityLevelMultiplier = 1.55;
                break;
            case 4:
                this.activityLevelMultiplier = 1.725;
                break;
            case 5:
                this.activityLevelMultiplier = 1.9;
                break;
        }
    }

    public void CalculateMaintenance(){
        if(this.gender == 'M'){
            BMR = (10 * weight) + (6.25 * height) - (5 * age) + 5;
        }
        else if(this.gender == 'F'){
            BMR = (10 * weight) + (6.25 * height) - (5 * age) - 161;
        }

        Maintenance = BMR * this.activityLevelMultiplier;
    }
}
