package view;

import controller.Controller;
import model.IProdus;

public class View {
    Controller controller;

    public View(Controller controller) {
        this.controller = controller;
    }

    public void displayFilteredItems(){
        IProdus[] filteredItems = controller.filterItems();
        for(IProdus produs : filteredItems){
            if(produs != null) {
                produs.displayProdus();
            }
        }
    }
}
