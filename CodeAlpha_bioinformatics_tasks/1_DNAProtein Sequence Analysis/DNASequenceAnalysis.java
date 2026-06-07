public class DNASequenceAnalysis {

    public static void main(String[] args) {

        String seq1 = "ATGCTAGCTAG";
        String seq2 = "ATGCGAGCTAG";

        int matches = 0;
        int mismatches = 0;

        for (int i = 0; i < seq1.length(); i++) {
            if (seq1.charAt(i) == seq2.charAt(i))
                matches++;
            else
                mismatches++;
        }

        double identity = (matches * 100.0) / seq1.length();
        int alignmentScore = (matches * 2) - mismatches;

        System.out.println("Sequence 1: " + seq1);
        System.out.println("Sequence 2: " + seq2);
        System.out.println("Matches: " + matches);
        System.out.println("Mismatches: " + mismatches);
        System.out.println("Identity (%): " + identity);
        System.out.println("Alignment Score: " + alignmentScore);
    }
}
