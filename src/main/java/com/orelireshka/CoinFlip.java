
package com.orelireshka;

import java.util.Random;
import org.teavm.jso.JSExport;

public class CoinFlip {

    private static final Random random = new Random();

    @JSExport
    public static String flip() {

        int result = random.nextInt(2);

        if (result == 0) {
            return "OREL";
        } else {
            return "RESHKA";
        }
    }
}
