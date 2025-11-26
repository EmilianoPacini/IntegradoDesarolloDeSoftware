package org.example.service;

import org.example.entity.DnaRecord;
import org.example.repository.DnaRecordRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
public class MutantServiceTest {

    @Autowired
    private MutantService mutantService;

    @MockBean
    private DnaRecordRepository dnaRecordRepository;
    
    @MockBean
    private MutantDetector mutantDetector;

    @Test
    public void testAnalyzeDna_NewMutant() {
        String[] dna = {"AAAA", "CCCC", "TTTT", "GGGG"};
        when(dnaRecordRepository.findByDnaHash(any())).thenReturn(Optional.empty());
        when(mutantDetector.isMutant(dna)).thenReturn(true);

        boolean result = mutantService.analyzeDna(dna);

        assertTrue(result);
        verify(dnaRecordRepository).save(any(DnaRecord.class));
    }

    @Test
    public void testAnalyzeDna_NewHuman() {
        String[] dna = {"ATGC", "CAGT", "TTAT", "AGAC"};
        when(dnaRecordRepository.findByDnaHash(any())).thenReturn(Optional.empty());
        when(mutantDetector.isMutant(dna)).thenReturn(false);

        boolean result = mutantService.analyzeDna(dna);

        assertFalse(result);
        verify(dnaRecordRepository).save(any(DnaRecord.class));
    }

    @Test
    public void testAnalyzeDna_ExistingMutant() {
        String[] dna = {"AAAA", "CCCC", "TTTT", "GGGG"};
        DnaRecord existing = new DnaRecord();
        existing.setMutant(true);
        when(dnaRecordRepository.findByDnaHash(any())).thenReturn(Optional.of(existing));

        boolean result = mutantService.analyzeDna(dna);

        assertTrue(result);
        verify(dnaRecordRepository, Mockito.never()).save(any(DnaRecord.class));
    }

    @Test
    public void testAnalyzeDna_DetectorException() {
        String[] dna = {"AAAA", "CCCC", "TTTT", "GGGG"};
        when(dnaRecordRepository.findByDnaHash(any())).thenReturn(Optional.empty());
        when(mutantDetector.isMutant(dna)).thenThrow(new RuntimeException("Detector error"));

        try {
            mutantService.analyzeDna(dna);
        } catch (RuntimeException e) {
            assertTrue(e.getMessage().contains("Detector error"));
        }
    }
    
    @Test
    public void testAnalyzeDna_RepositoryException() {
        String[] dna = {"AAAA", "CCCC", "TTTT", "GGGG"};
        when(dnaRecordRepository.findByDnaHash(any())).thenThrow(new RuntimeException("DB error"));
        
        try {
            mutantService.analyzeDna(dna);
        } catch (RuntimeException e) {
            assertTrue(e.getMessage().contains("DB error"));
        }
    }
}
