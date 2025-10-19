/*
@author   Dovhal Kyrylo
@project   untitled11
@class  HumanImb
@version  1.0.0
@since 19.10.2025 - 17.55
*/

class BmiCalculator {

    private static final double UNDERWEIGHT_MAX = 18.5;
    private static final double NORMAL_MAX = 25.0;
    private static final double OVERWEIGHT_MAX = 30.0;

    private double weight;
    private double height;


    public BmiCalculator(double weight, double height) {
        this.weight = weight;
        this.height = height;
    }


    public double getBmi() {
        if (height <= 0) {

            return 0.0;
        }
        return weight / (height * height);
    }


    public String getBmiCategory() {
        double bmi = getBmi();

        if (bmi < UNDERWEIGHT_MAX) {
            return "Дефіцит ваги";
        } else if (bmi < NORMAL_MAX) {
            return "Нормальна вага";
        } else if (bmi < OVERWEIGHT_MAX) {
            return "Надмірна вага (Попередження!)";
        } else {
            return "Ожиріння";
        }
    }



    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;

    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;

    }
}