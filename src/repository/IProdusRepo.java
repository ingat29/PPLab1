package repository;

import exceptions.ProdusRepoInvalidRemoveException;
import exceptions.ProdusRepoOverflowException;
import model.IProdus;

public interface IProdusRepo {
    public void addProdus(IProdus produs)throws ProdusRepoOverflowException;
    public IProdus[] getProdusArray();
    public int getArraySize();
    public void removeAtPosition(int position)throws ProdusRepoInvalidRemoveException;
}
