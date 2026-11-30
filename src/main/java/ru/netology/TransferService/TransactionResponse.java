package ru.netology.TransferService;

public class TransactionResponse {
    private String operationId;

    public TransactionResponse(String operationId) {
        this.operationId = operationId;
    }

    public String getOperationId() {
        return operationId;
    }
}
