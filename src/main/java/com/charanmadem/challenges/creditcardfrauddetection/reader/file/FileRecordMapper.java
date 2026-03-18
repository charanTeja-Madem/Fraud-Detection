package com.charanmadem.challenges.creditcardfrauddetection.reader.file;

public interface FileRecordMapper<T> {

    T map(String transactionRecord);
}

