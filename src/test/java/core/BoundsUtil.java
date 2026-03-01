package core;

public class BoundsUtil {

    private BoundsUtil() {}

    public static int[] parse(String bounds) {
        String b = bounds.replace("[", "").replace("]", ",");
        String[] parts = b.split(",");
        int x1 = Integer.parseInt(parts[0].trim());
        int y1 = Integer.parseInt(parts[1].trim());
        int x2 = Integer.parseInt(parts[2].trim());
        int y2 = Integer.parseInt(parts[3].trim());
        return new int[]{x1, y1, x2, y2};
    }
}