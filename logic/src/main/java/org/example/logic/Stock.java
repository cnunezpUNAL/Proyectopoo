package org.example.logic;

import com.twelvedata.client.ApiException;

public class Stock extends Product{                         // herencia: una accion es un product
    public Stock(String ticker) throws ApiException {
        this.ticker = ticker;
        upToDate();
    }

    @Override
    public String getTipo() {
        return "Accion";
    }
}
