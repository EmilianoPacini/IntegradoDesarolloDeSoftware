package org.example.service;

import org.example.dto.StatsResponse;
import org.example.repository.DnaRecordRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
public class StatsServiceTest {

    @Autowired
    private StatsService statsService;

    @MockBean
    private DnaRecordRepository dnaRecordRepository;

    @Test
    public void testGetStats_WithData() {
        when(dnaRecordRepository.countByIsMutant(true)).thenReturn(40L);
        when(dnaRecordRepository.countByIsMutant(false)).thenReturn(100L);

        StatsResponse stats = statsService.getStats();

        assertEquals(40, stats.getCount_mutant_dna());
        assertEquals(100, stats.getCount_human_dna());
        assertEquals(0.4, stats.getRatio());
    }

    @Test
    public void testGetStats_NoHumans() {
        when(dnaRecordRepository.countByIsMutant(true)).thenReturn(10L);
        when(dnaRecordRepository.countByIsMutant(false)).thenReturn(0L);

        StatsResponse stats = statsService.getStats();

        assertEquals(10, stats.getCount_mutant_dna());
        assertEquals(0, stats.getCount_human_dna());
        assertEquals(0.0, stats.getRatio()); // Should handle division by zero gracefully (or be Infinity? Requirement says ratio, usually 0 or handled)
        // My implementation: countHumanDna == 0 ? 0 : ...
        // So it should be 0.
    }

    @Test
    public void testGetStats_AllMutants() {
        when(dnaRecordRepository.countByIsMutant(true)).thenReturn(100L);
        when(dnaRecordRepository.countByIsMutant(false)).thenReturn(0L);

        StatsResponse stats = statsService.getStats();

        assertEquals(100, stats.getCount_mutant_dna());
        assertEquals(0, stats.getCount_human_dna());
        assertEquals(0.0, stats.getRatio()); // 0 humans -> ratio 0 or handled? My code: countHuman > 0 ? ... : 0.
    }

    @Test
    public void testGetStats_AllHumans() {
        when(dnaRecordRepository.countByIsMutant(true)).thenReturn(0L);
        when(dnaRecordRepository.countByIsMutant(false)).thenReturn(100L);

        StatsResponse stats = statsService.getStats();

        assertEquals(0, stats.getCount_mutant_dna());
        assertEquals(100, stats.getCount_human_dna());
        assertEquals(0.0, stats.getRatio());
    }
    
    @Test
    public void testGetStats_Empty() {
        when(dnaRecordRepository.countByIsMutant(true)).thenReturn(0L);
        when(dnaRecordRepository.countByIsMutant(false)).thenReturn(0L);

        StatsResponse stats = statsService.getStats();

        assertEquals(0, stats.getCount_mutant_dna());
        assertEquals(0, stats.getCount_human_dna());
        assertEquals(0.0, stats.getRatio());
    }
}
