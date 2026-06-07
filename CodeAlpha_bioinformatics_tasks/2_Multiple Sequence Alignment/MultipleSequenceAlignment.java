public class MultipleSequenceAlignment {

    public static void main(String[] args) {

        String[] sequences = {
            "MKTAYIAKQR",
            "MKTAYIAKQR",
            "MKTAYIAKKR",
            "MKTAYIAKQR",
            "MKTAYIAKRR"
        };

        int length = sequences[0].length();
        String conserved = "";

        for (int i = 0; i < length; i++) {
            char c = sequences[0].charAt(i);
            boolean conservedPos = true;

            for (String s : sequences) {
                if (s.charAt(i) != c) {
                    conservedPos = false;
                    break;
                }
            }

            conserved += conservedPos ? c : '-';
        }

        System.out.println("Multiple Sequence Alignment:");
        for (String s : sequences)
            System.out.println(s);

        System.out.println("\nConserved Regions:");
        System.out.println(conserved);
    }
}
