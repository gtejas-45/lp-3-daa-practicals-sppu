import java.util.*;

public class AsciiHomes {

    static class HouseSpec {
        int width, height;
        char dir;
        HouseSpec(int w, int h, char d) {
            width = w;
            height = h;
            dir = d;
        }
    }

    // Generate a house as a 2D array of strings according to direction
    static List<String> drawHouse(HouseSpec spec) {
        int w = spec.width, h = spec.height;
        ArrayList<String> output = new ArrayList<>();
        if (spec.dir == 'U') {
            // Tilt Upwards
            for (int i = 0; i < h; i++) output.add(" /\\");
            output.add("#".repeat(w));
        } else if (spec.dir == 'D') {
            // Tilt Downwards
            output.add(" /\\");
            for (int i = 0; i < h; i++) output.add("&&");
            output.add("#".repeat(w));
        } else if (spec.dir == 'L') {
            // Tilt Left (mirror left)
            output.add("\\/");
            for (int i = 0; i < h; i++) output.add("&" + "@".repeat(w-2));
            output.add("#".repeat(w));
        } else if (spec.dir == 'R') {
            // Tilt Right (mirror right)
            output.add("/\\");
            for (int i = 0; i < h; i++) output.add("@" + "&".repeat(w-2));
            output.add("#".repeat(w));
        } else {
            // No tilt (Normal)
            output.add(" /\\");
            for (int i = 0; i < h; i++) output.add("@" + " ".repeat(w-2) + "&");
            output.add("#".repeat(w));
        }
        return output;
    }

    // Align all houses on their base and merge side by side
    static List<String> alignAndMerge(List<List<String>> houses) {
        int total = houses.size();
        int maxRows = houses.stream().mapToInt(List::size).max().orElse(0);

        // Each house will be padded at the top to align bases
        List<String> result = new ArrayList<>();
        for (int row = 0; row < maxRows; row++) {
            StringBuilder sb = new StringBuilder();
            for (List<String> house : houses) {
                int pad = maxRows - house.size();
                if (row < pad) {
                    sb.append(" ".repeat(house.get(0).length()));
                } else {
                    sb.append(house.get(row - pad));
                }
                sb.append(" ");
            }
            result.add(sb.toString());
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] specs = line.split(" ");
        ArrayList<List<String>> houses = new ArrayList<>();
        for (String s : specs) {
            String[] tmp = s.split("x");
            int width = Integer.parseInt(tmp[0]);
            int idx = 0;
            while (idx < tmp[1].length() && Character.isDigit(tmp[1].charAt(idx))) idx++;
            int height = Integer.parseInt(tmp[1].substring(0, idx));
            char dir = tmp[1].charAt(idx);
            houses.add(drawHouse(new HouseSpec(width, height, dir)));
        }
        List<String> result = alignAndMerge(houses);
        for (String r : result) System.out.println(r.replace(" ", " ")); // preserves spaces, for neat output
    }
}