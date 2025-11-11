package repository;

import exceptions.ProdusRepoInvalidRemoveException;
import exceptions.ProdusRepoOverflowException;
import model.IProdus;

public class ProdusRepo implements IProdusRepo {
    int size;
    int position;
    IProdus[] produsArray;

    public ProdusRepo(int size) {
        this.size = size;
        this.position = 0;
        this.produsArray = new IProdus[size];
    }

    @Override
    public void addProdus(IProdus produs) {
        if (this.position < this.size) {
            this.produsArray[this.position++] = produs;
        } else {
            throw new ProdusRepoOverflowException("Repository full");
        }
    }

    @Override
    public IProdus[] getProdusArray() {
        return produsArray;
    }

    @Override
    public int getArraySize() {
        return size;
    }

    @Override
    public void removeAtPosition(int position) {
        if (position >= 0 && position < this.size) {
            for (int i = position; i < this.size - 1; i++) {
                this.produsArray[i] = this.produsArray[i + 1];
            }
            this.position--;
        } else throw new ProdusRepoInvalidRemoveException("Position out of range");

        if (this.produsArray[position] == null)
            throw new ProdusRepoInvalidRemoveException("Array is empty at given position");
    }
}
