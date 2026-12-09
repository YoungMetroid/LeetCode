package org.problems.amazon;

public class SecondCoinCollection {

    public static int minimumCoinFlips(String coins) {
        int n = coins.length();

        // Split at i = 0: all coins must become T, so flip every H.
        int cost = 0;
        for (int i = 0; i < n; i++) {
            if (coins.charAt(i) == 'H') cost++;
        }

        int min = cost;

        // Move the split point right, one coin at a time.
        for (int i = 0; i < n; i++) {
            if (coins.charAt(i) == 'H') {
                cost--;   // this H now sits in the H-prefix, no flip needed
            } else {
                cost++;   // this T now sits in the H-prefix, must flip
            }
            min = Math.min(min, cost);
        }

        return min;
    }

    public static void main(String[] args) {
        System.out.println(minimumCoinFlips("THHHTH")); // 2
        System.out.println(minimumCoinFlips("HHTHTT")); // 1
        System.out.println(minimumCoinFlips("HHTHTT")); //1
        System.out.println(minimumCoinFlips("HHTHTTHHHTTTTHHHTTTTTT")); //6
        System.out.println(minimumCoinFlips("HHTHTTHHHTTTTHHHTTTTTTHHHHHTTTTTTTTTTTHHHHHHTTTTHT"));//18
        System.out.println(minimumCoinFlips("HHTHTTHHH"));//3
        System.out.println(minimumCoinFlips("HHTHTTHHHHHHTTHTH"));//5
        System.out.println(minimumCoinFlips("HHTHTTHTHTHTHTTHHH"));//8
        System.out.println(minimumCoinFlips("TTTTT"));//0
        System.out.println(minimumCoinFlips("HHHHH"));//0
        System.out.println(minimumCoinFlips("TTTTTHHH"));//3
        System.out.println(minimumCoinFlips("HHHTTTTTT"));//0
        System.out.println(minimumCoinFlips("HHHH"));//0
        System.out.println(minimumCoinFlips("TTT"));//0
        System.out.println(minimumCoinFlips("HT"));//0
        System.out.println(minimumCoinFlips("TT"));//0
        System.out.println(minimumCoinFlips("HH"));//0
        System.out.println(minimumCoinFlips("TH"));//1
    }
}
