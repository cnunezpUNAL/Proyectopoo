package org.example.logic;

import com.twelvedata.client.ApiException;

/**
 * HERENCIA: una accion de bolsa (ej: AAPL, NVDA) ES UN Product.
 */
public class Stock extends Product{
    public Stock(String ticker) throws ApiException {
        this.ticker = ticker;
        upToDate();
    }

    // Implementacion OBLIGATORIA del metodo abstracto de Product
    @Override
    public String getTipo() {
        return "Accion";
    }
}
