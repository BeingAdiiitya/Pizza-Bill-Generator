public class Pizza {
    private int price;
    private boolean veg;

    private int extraCheesePrice = 100;
    private int extraToppingsPrice = 150;
    private int takeAwayPrice = 20;
    public Pizza (boolean veg){
        this.veg = veg;
        if(this.veg) {
            this.price = 300;

        } else{
            this.price = 400;
        }
    }
   
    public void addExtraCheese(){
       System.out.println("Extra cheese added"); 
       this.price += this.extraCheesePrice;                                       
    }

    public void addExtraToppings(){
        System.out.println("Extra toppings added");
        this.price += this.extraToppingsPrice;
    }

    public void takeAway(){
        System.out.println("Take away added");
        this.price += this.takeAwayPrice;
    }

    public void getBill(){
        System.out.println("Base Price of the pizza: " + this.price);
    }
}
