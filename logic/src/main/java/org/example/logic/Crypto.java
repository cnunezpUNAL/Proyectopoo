package org.example.logic;

import com.twelvedata.client.ApiException;

public class Crypto extends Product {                       // herencia: una criptomoneda tambien es un product
    public Crypto(String ticker) throws ApiException {
        this.ticker = ticker;
        upToDate();
    }

    @Override
    public String getTipo() {
        return "Criptomoneda";
    }
}
