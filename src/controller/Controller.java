package controller;

import model.IProdus;
import repository.IProdusRepo;

public class Controller {
    IProdusRepo produsRepo;

    public Controller(IProdusRepo produsRepo) {
        this.produsRepo = produsRepo;
    }

    public IProdus[] filterItems(){
        IProdus[] resultArray = new IProdus[produsRepo.getArraySize()];
        int resultArrayIndex = 0;

        for(IProdus produs : produsRepo.getProdusArray()){
            if(produs != null){
                if(produs.getPrice() > 20){
                    resultArray[resultArrayIndex++] = produs;
                }
            }
        }
        return resultArray;
    }
}
