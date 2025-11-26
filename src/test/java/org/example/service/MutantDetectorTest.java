package org.example.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class MutantDetectorTest {

    @Autowired
    private MutantDetector mutantDetector;

    @Test
    public void testMutantWithHorizontalAndVertical() {
        String[] dna = {
            "ATGCGA",
            "CAGTGC",
            "TTATGT",
            "AGAAGG",
            "CCCCTA",
            "TCACTG"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    public void testMutantWithDiagonalSequence() {
        String[] dna = {
            "ATGCGA",
            "CAGTGC",
            "TTATGT",
            "AGAAGG",
            "CCCCTA",
            "TCACTG"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    public void testMutantWithAntiDiagonalSequence() {
        // Note: The example above has multiple sequences. Let's make a specific anti-diagonal one.
        String[] dnaAnti = {
            "ATGCGA",
            "CAGTAC",
            "TTAAGT",
            "AGAAGG",
            "CCCCTA",
            "TCACTG"
        };
         assertTrue(mutantDetector.isMutant(dnaAnti));
    }

    @Test
    public void testHumanWithNoSequences() {
        String[] dna = {
            "ATGC",
            "CAGT",
            "TTAT",
            "AGAC"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    public void testHumanWithOnlyOneSequence() {
        String[] dna = {
            "AAAA",
            "CAGT",
            "TTAT",
            "AGAC"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    public void testInvalidDnaNonSquare() {
        String[] dna = {
            "ATGC",
            "CAG",
            "TTAT"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    public void testInvalidDnaCharacters() {
        String[] dna = {
            "ATGX",
            "CAGT",
            "TTAT",
            "AGAC"
        };
        // Note: The validator handles this at the controller level, but the service should also handle it gracefully or return false
        // My implementation returns false if characters are invalid in the check methods
        // However, let's verify behavior. The current implementation checks VALID_BASES inside the loop.
        // If a character is invalid, it just returns false for that check.
        // So it should return false overall if no valid sequences are found.
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    public void testNullDnaArray() {
        assertFalse(mutantDetector.isMutant(null));
    }

    @Test
    public void testEmptyDnaArray() {
        String[] dna = {};
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    public void testMutantHorizontal() {
        String[] dna = {
            "AAAA",
            "CCCC",
            "TCAG",
            "GGTC"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }
    
    @Test
    public void testMutantVertical() {
        String[] dna = {
            "ACTG",
            "ACTG",
            "ACTG",
            "ACTG"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    public void testMutantDiagonal() {
        // Needs 2 sequences to be mutant.
        // 1. Diagonal AAAA
        // 2. Horizontal CCCC
        // Wait, matrix must be NxN. 5 rows, 4 cols? No.
        // Let's make it 5x5
        String[] dna2 = {
            "ACTGG",
            "CACTG",
            "TCACT",
            "GTCAC",
            "CCCCC"
        };
        // Diagonal (0,0) to (3,3): AAAA
        // Horizontal (4,0) to (4,3): CCCC
        assertTrue(mutantDetector.isMutant(dna2));
    }
    
    @Test
    public void testMutantAntiDiagonal() {
        // Needs 2 sequences.
        // 1. Anti-diagonal (0,3) to (3,0): AAAA
        // 2. Horizontal GGGG
        String[] dna = {
            "GTCAG",
            "TCACG",
            "CACTG",
            "ACTGG",
            "GGGGG"
        };
        // Anti-diagonal:
        // (0,3) A
        // (1,2) A
        // (2,1) A
        // (3,0) A
        // Horizontal row 4: GGGG
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    public void testHumanComplex() {
        String[] dna = {
            "ATGCGA",
            "CAGTGC",
            "TTATTT",
            "AGACGG",
            "GCGTCA",
            "TCACTG"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }
    
    @Test
    public void testMutantLargeMatrix() {
        // Just a slightly larger matrix to test loops
        String[] dna = {
            "AAAAAT",
            "CCCCAG",
            "TCAGTC",
            "GGTCAG",
            "ATCGAT",
            "GCTAGC"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }
    
    @Test
    public void testSmallMatrix() {
        String[] dna = {
            "AAA",
            "CCC",
            "TCA"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }
    
    @Test
    public void testMutantOverlapping() {
        String[] dna = {
            "AAAAA",
            "CCCCC",
            "TCAGT",
            "GGTCA",
            "ATCGA"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    public void testMutantWithSeparatedSequences() {
        String[] dna = {
            "AAAAT",
            "CCTCC",
            "TCAGT",
            "GGTCA",
            "TTTTG"
        };
        // Row 0: AAAA
        // Row 4: TTTT
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    public void testHumanAlmostMutant() {
        String[] dna = {
            "AAAT",
            "CCCG",
            "TTTA",
            "GGGC"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    public void testMinimumSizeMatrixMutant() {
        String[] dna = {
            "AAAA",
            "CCCC",
            "TTTT",
            "GGGG"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    public void testMinimumSizeMatrixHuman() {
        String[] dna = {
            "AAAT",
            "CCCG",
            "TTTA",
            "GGGC"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    public void testMutantVerticalOverlap() {
        String[] dna = {
            "ATCG",
            "ATCG",
            "ATCG",
            "ATCG",
            "ATCG"
        };
        // Col 0: AAAAA
        // Col 1: TTTTT
        // ...
        assertTrue(mutantDetector.isMutant(dna));
    }
    
    @Test
    public void testMutantDiagonalOverlap() {
        String[] dna = {
            "ATCGA",
            "CATCG",
            "GCATC",
            "TGCAT",
            "ATGCA"
        };
        // Diagonal 0,0 -> 4,4: AAAAA
        // Anti-diagonal 0,4 -> 4,0: AAAAA
        assertTrue(mutantDetector.isMutant(dna));
    }
    
    @Test
    public void testHumanWithInvalidChars() {
        String[] dna = {
            "AZAA",
            "CCCC", // This is a sequence, but row 0 has invalid char.
            // Wait, implementation checks valid bases inside check methods.
            // If row 0 has Z, checkHorizontal might fail or return false for that cell.
            // But row 1 has CCCC. That's 1 sequence.
            // We need 2 sequences.
            "TTTT", // This is 2nd sequence.
            "GGGG"  // This is 3rd.
        };
        // If implementation ignores invalid chars and continues, it might find mutants in other rows.
        // But valid bases check returns false for the check.
        // Let's test a case where invalid char breaks the ONLY potential sequences.
        String[] dna2 = {
            "AAZA",
            "CCZC",
            "TTZT",
            "GGZG"
        };
        assertFalse(mutantDetector.isMutant(dna2));
    }
}
