public class OOPSBannerUC3 {
    public static void main(String[] args) {

        String row1 = "  **     **       ******  ******";
        String row2 = " *  *   *   *     *    *  *";
        String row3 = " *  *   *   *     ******  ******   ";
        String row4 = " *  *   *   *     *            *";
        String row5 = "  **     * *      *       ****** ";

        String banner = String.join("\n", row1, row2, row3, row4, row5);

        System.out.println(banner);
    }
}