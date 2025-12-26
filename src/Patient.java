import java.sql.SQLOutput;

public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private int age;
    private String bloodGroup  ;
    private String phoneNumber;

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber)
    {

        if (id > 0) {
            this.id = id;
        } else {
            this.id = 0;
        }
        this.name = name;
        if (birthYear > 0) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 0;
        }
        if (height > 0) {
            if(height >100)
            {
                this.height = height/100;
            }
            else
            {
                this.height = 0 ;
            }
        } else {
            this.height = 0;
        }
        if (weight > 0) {
            this.weight = weight;
        } else {
            this.weight = 0;

        }
        if(bloodGroup == "O" || bloodGroup == "A" || bloodGroup == "B" || bloodGroup == "AB" )
        {
            this.bloodGroup = bloodGroup;
        }
        else
        {
            this.bloodGroup = "";
        }

        this.phoneNumber = phoneNumber;

    }



    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getId()
    {
        return this.id;
    }
    public String getName()
    {
        return this.name;
    }
    public int getbirthYear()
    {
        return this.birthYear;
    }
    public double getHeight()
    {
        return this.height;
    }
    public double getWeight() {return this.weight;}
    public String getBloodGroup() {return this.bloodGroup;}
    public String getPhoneNumber(){return this.phoneNumber;}


    public double getBMI(double height , double weight)
    {
        if(height < 3 && weight > 0)
        {
            return weight/(height*height);
        }
        else
        {
            return 0;
        }
    }




    public void displayDetails(int currentYear) {
        System.out.println("Patient ID: "+ id);
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Patient Height (M): " + height);
        System.out.println("Patient Weight (kg): " + weight );
        System.out.println("Patient BMI : "+getBMI(height,weight));
        System.out.println("Patient Bloodtype : "+bloodGroup);
        System.out.println("Patient Phonenumber : " + phoneNumber);
    }

    public int getAge(int currentYear)
    {
        if(currentYear<birthYear)
        {
            return 0;
        }
        return currentYear-birthYear;
    }




}
