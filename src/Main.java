import controller.Controller;
import exceptions.ProdusRepoInvalidRemoveException;
import exceptions.ProdusRepoOverflowException;
import model.Faina;
import model.IProdus;
import model.Sare;
import model.Zahar;
import repository.ProdusRepo;
import view.View;

void main() {
    //sa se afiseze doar produsele cu pretul peste 20/kg
    Faina faina1 = new Faina(25);
    Faina faina2 = new Faina(14);
    Faina faina3 = new Faina(68);
    Faina faina4 = new Faina(12);
    Zahar zahar1 = new Zahar(15);
    Zahar zahar2 = new Zahar(53);
    Zahar zahar3 = new Zahar(41);
    Sare sare1 = new Sare(22);
    Sare sare2 = new Sare(12);
    Sare sare3 = new Sare(6);

    IProdus[] selectie = new IProdus[10];
    selectie[0] = faina1;
    selectie[1] = faina2;
    selectie[2] = faina3;
    selectie[3] = faina4;
    selectie[4] = zahar1;
    selectie[5] = zahar2;
    selectie[6] = zahar3;
    selectie[7] = sare1;
    selectie[8] = sare2;
    selectie[9] = sare3;

    ProdusRepo produsRepo= new ProdusRepo(9);
    for(IProdus produs : selectie){
        try{
            produsRepo.addProdus(produs);
        }catch(ProdusRepoOverflowException e){
            System.err.println(e.getMessage());
        }
    }
    try {
        produsRepo.removeAtPosition(4);
        produsRepo.removeAtPosition(8);
        //
    }catch(ProdusRepoInvalidRemoveException e){
        System.err.println(e.getMessage());
    }
    try {
        produsRepo.removeAtPosition(-4);
    }catch(ProdusRepoInvalidRemoveException e){
        System.err.println(e.getMessage());
    }

    Controller controller = new Controller(produsRepo);
    View view = new View(controller);

    view.displayFilteredItems();
}