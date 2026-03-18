package com.charanmadem.challenges.creditcardfrauddetection.reader.file;

import com.charanmadem.challenges.creditcardfrauddetection.channel.Message;
import com.charanmadem.challenges.creditcardfrauddetection.channel.MessageChannel;
import com.charanmadem.challenges.creditcardfrauddetection.dto.TransactionRecordDto;

import java.util.function.Consumer;

/**
 * An adapter which reads the lines from file and send to a message channel
 * This is an example of Template design pattern.
 */
public class TransactionFileReaderAdapter extends AbstractFileLinesReaderAdapter<TransactionRecordDto> {
    private final MessageChannel<TransactionRecordDto> outputChannel;

    public TransactionFileReaderAdapter(FileRecordMapper<TransactionRecordDto> fileRecordMapper,
                                        MessageChannel<TransactionRecordDto> outputChannel) {
        super(fileRecordMapper);
        this.outputChannel = outputChannel;
    }

    @Override
    protected Consumer<TransactionRecordDto> consumeLine() {
        return s -> outputChannel.send( new Message<>(s) );
    }
}

