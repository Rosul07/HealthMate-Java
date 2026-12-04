package healthmate;
public class HealthMate {
    public static void main(String[] args) {
     
User user1 = new User("rosul", 19 , 1.60, 60, "Female","Extra Active","Lose Weight");
Nutrition user2 = new Nutrition("apple", "banana","maryam", 19 ,1.50 , 45 ,"Female" ,"Lightly Active","Gain Weight");

       System.out.println(" user1 "+ user1);
       System.out.println(" user sugget meal : " + user2.suggestMeal());
       System.out.println(" user sugget snack : "+ user2.suggestSnack());
       System.out.println(" user2 :: "+ user2);
      
    }}
