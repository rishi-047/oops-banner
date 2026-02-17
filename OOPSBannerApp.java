public class OOPSBannerApp {
    public static void main(String[] args) {
        String[] O = {
            "OOOOOOOOO",
            "OO     OO",
            "OO     OO",
            "OO     OO",
            "OO     OO",
            "OO     OO",
            "OOOOOOOOO"
        };

        String[] P = {
            "PPPPPPPPP",
            "PP     PP",
            "PP     PP",
            "PPPPPPPPP",
            "PP       ",
            "PP       ",
            "PP       "
        };

        String[] S = {
            "SSSSSSSSS",
            "SS       ",
            "SS       ",
            "SSSSSSSSS",
            "       SS",
            "       SS",
            "SSSSSSSSS"
        };

        String[] bannerLines = new String[7];

        for (int i = 0; i < 7; i++) {
            bannerLines[i] = String.join(" ", O[i], O[i], P[i], S[i]);
        }

        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}
