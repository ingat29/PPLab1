package model;

public class Zahar implements IProdus{

    int price;

    public Zahar(int price){
        this.price = price;
    }

    @Override
    public int getPrice(){
        return price;
    }

    @Override
    public void displayProdus() {
        System.out.println("Zahar , pret :" + price);
    }
}
