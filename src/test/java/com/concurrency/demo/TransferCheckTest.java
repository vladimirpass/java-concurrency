package com.concurrency.demo;

import com.concurrency.service.AntiFraudService;
import com.concurrency.service.BalanceService;
import com.concurrency.service.ClientService;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransferCheckTest {

    private final TransferCheck transferCheck = new TransferCheck(
            new ClientService(),
            new BalanceService(),
            new AntiFraudService()
    );

    @ParameterizedTest
    @CsvSource({
            "1, 50000.00, 10000.00, true",
            "0, 50000.00, 10000.00, false",
            "1, 5000.00, 10000.00, false",
            "1, 200000.00, 150000.00, false"
    })
    void testTransferCheck(Long clientId, BigDecimal balance, BigDecimal amount, boolean expected) {
        boolean sequentialResult = transferCheck.checkSequentially(clientId, balance, amount);
        boolean parallelResult = transferCheck.checkInParallel(clientId, balance, amount);

        assertEquals(expected, sequentialResult);
        assertEquals(expected, parallelResult);
    }
}