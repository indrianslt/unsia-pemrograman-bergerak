package com.example.myapplication1;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class MoneyFormat {

    private static final Locale LOCALE_ID = Locale.forLanguageTag("id-ID");

    private MoneyFormat() {
    }

    public static String rupiah(long amount) {
        NumberFormat format = NumberFormat.getCurrencyInstance(LOCALE_ID);
        format.setMaximumFractionDigits(0);
        format.setMinimumFractionDigits(0);
        return format.format(amount);
    }

    public static String date(long timestamp) {
        return new SimpleDateFormat("dd MMM yyyy", LOCALE_ID).format(new Date(timestamp));
    }
}
