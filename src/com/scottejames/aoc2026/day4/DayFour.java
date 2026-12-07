package com.scottejames.aoc2026.day4;

import com.scottejames.aoc2026.util.AbstractDay;
import com.scottejames.aoc2026.util.ArrayHelper;

import java.io.IOException;
import java.util.List;

public class DayFour extends AbstractDay {
    private List<String> data;

    public DayFour() throws IOException {
        super(4);
        data = getListString();

//        data = ArrayHelper.lines("""
//        rgbrgbrgbr
//        ?rv
//        o??v???y
//        ??bg?v??
//        ??b?????
//        ???
//        """);   // expect 16
    }
    static boolean fits(String pattern, String barcode) {
        int p = pattern.length();
        for (int i = 0; i < barcode.length(); i++) {
            char want    = barcode.charAt(i);
            char printed = pattern.charAt(i % p);   // the printer repeats the pattern
            if (want != '?' && want != printed) {
                return false;                        // this position is wrong
            }
        }
        return true;
    }
    static String shortestPattern(String barcode) {
        for (int p = 1; p <= barcode.length(); p++) {
            String pattern = buildPattern(barcode, p);
            if (pattern != null) {
                return pattern;
            }
        }
        throw new IllegalStateException("unreachable: p = length always works");
    }
    static String buildPattern(String barcode, int p) {
        char[] slot = new char[p];                  // '\0' means not set yet
        for (int i = 0; i < barcode.length(); i++) {
            char c = barcode.charAt(i);
            if (c == '?') continue;                 // a ? tells us nothing
            int k = i % p;
            if (slot[k] == 0)      slot[k] = c;     // empty: fill it
            else if (slot[k] != c) return null;     // clash: length p can't work
        }
        for (int k = 0; k < p; k++) {
            if (slot[k] == 0) slot[k] = 'r';        // free slot: any colour will do
        }
        return new String(slot);
    }
    @Override
    public String solvePart1() {
        long result = 0;
        for (String s:  data) {
            long length = shortestPattern(s).length();
            result += length;
        }
        return "" + result;
    }

    @Override
    public String solvePart2() {
        String barcode = String.join("",data);
        long length = shortestPattern(barcode).length();
        return "" + length;
    }
}
