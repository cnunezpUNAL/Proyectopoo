package org.example.logic;

import com.twelvedata.client.ApiException;

/**
 * HERENCIA: una criptomoneda (ej: BTC/USD, ETH/USD) ES UN Product.
 * Hereda de Product el precio, el nombre y como pedir el historial a Twelve Data.
 */
public class Crypto extends Product {
    public Crypto(String ticker) throws ApiException {
        this.ticker = ticker;
        upToDate();
    }

    // Implementacion OBLIGATORIA del metodo abstracto (distinta a la de Stock)
    @Override
    public String getTipo() {
        return "Criptomoneda";
    }
}
