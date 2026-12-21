package lrt;

public class User {
    private String name;
    private String lastName;
    private String gender;
    private int age;
    private long id;
    private boolean cardOwner;

    public User() {
    }

    public User(String name, String lastName, int age, String gender, long id, boolean cardOwner) {
        this.name = name;
        this.lastName = lastName;
        setAge(age);
        this.gender = gender;
        this.id = id;
        this.cardOwner = cardOwner;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }
    public boolean setAge(int age) {
        if (age < 0) {
            return false;
        }
        this.age = age;
        return true;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public boolean isCardOwner() {
        return cardOwner;
    }
    public void setCardOwner(boolean cardOwner) {
        this.cardOwner = cardOwner;
    }

    // returns a value based on attributes
    public String getFullName() {
        return name + " " + lastName;
    }

    public boolean isAdult() {
        return age >= 15; //context, in LRT the kids discount only applies to kids that are less than 15 yrs old
    }

    // changes the object's statee
    public void birthday() {
        age++;
    }

    public String getInfo() {
        return getFullName() + ", age " + age + ", " + gender + ", ID " + id
                + ", card: " + (cardOwner ? "yes" : "no");
    }
}
