package ru.netology.TransferService;


import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/transfer")
public class TransferController {
    private static final Logger log = LoggerFactory.getLogger(TransferController.class);


    public int counter = 0;
    List<Transaction> transactionsList = new ArrayList<>();
    List<ConfirmOperation> operationList = new ArrayList<>();

    @PostMapping("/transfer")
    public ResponseEntity transfer(@RequestBody Transaction transaction) {
        if (transaction.getCardFromNumber() == null || transaction.getCardFromNumber().length() < 16) {
            log.info("TRANSFER_FAIL CardFrom={} CardTo={} Amount={} Message={}",
                    transaction.getCardFromNumber(), transaction.getCardToNumber(), transaction.getAmount().getValue(), "Неправильный номер Вашей карты");
            throw new IllegalArgumentException("Неправильный номер Вашей карты");
        }

        if (transaction.getCardToNumber() == null || transaction.getCardToNumber().length() < 16) {
            log.info("TRANSFER_FAIL CardFrom={} CardTo={} Amount={} Message={}",
                    transaction.getCardFromNumber(), transaction.getCardToNumber(), transaction.getAmount().getValue(), "Неправильный номер карты получателя");
            throw new IllegalArgumentException("Неправильный номер карты получателя");
        }

        if (transaction.getCardFromCVV() == null || transaction.getCardFromCVV().length() < 3) {
            log.info("TRANSFER_FAIL CardFrom={} CardTo={} Amount={} Message={}",
                    transaction.getCardFromNumber(), transaction.getCardToNumber(), transaction.getAmount().getValue(), "CVC2 / CVV2 обязателен для вашей карты");
            throw new IllegalArgumentException("CVC2 / CVV2 обязателен для вашей карты");
        }

        if (transaction.getAmount().getValue() < 0) {
            log.info("TRANSFER_FAIL CardFrom={} CardTo={} Amount={} Message={}",
                    transaction.getCardFromNumber(), transaction.getCardToNumber(), transaction.getAmount().getValue(), "Сумма перевода должна быть больше 0");
            throw new IllegalArgumentException("Сумма перевода должна быть больше 0");
        }
        transactionsList.add(new Transaction(transaction.getCardFromNumber(), transaction.getCardFromValidTill(), transaction.getCardFromCVV(), transaction.getCardToNumber(), new Amount(transaction.getAmount().getValue(), transaction.getAmount().getCurrency())));
        counter++;
        log.info("TRANSFER_SUCCESS CardFrom={} CardTo={} Amount={}",
                transaction.getCardFromNumber(), transaction.getCardToNumber(), transaction.getAmount().getValue());
        return ResponseEntity.ok(new TransactionResponse(Integer.toString(counter)));
    }

    @PostMapping("/confirmOperation")
    public ResponseEntity comfirm(@RequestBody ConfirmOperation confirmOperation) {
        if (confirmOperation.getCode() == null || confirmOperation.getCode().length() != 4) {
            log.info("TRANSFER_FAIL OperationId={} Code={} Message={}",
                    confirmOperation.getOperationId(), confirmOperation.getCode(), "Неправильный код подтверждения");
            throw new IllegalArgumentException("Неправильный код подтверждения");
        }

        operationList.add(new ConfirmOperation(confirmOperation.getOperationId(), confirmOperation.getCode()));
        log.info("TRANSFER_SUCCESS OperationId={} Code={}",
                confirmOperation.getOperationId(), confirmOperation.getCode());
        return ResponseEntity.ok(new TransactionResponse(confirmOperation.getOperationId()));

    }
}
