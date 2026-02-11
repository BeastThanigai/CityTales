package com.example.citytales.utils;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.*;

import java.io.IOException;

public class CountingRequestBody extends RequestBody {

    public interface ProgressListener {
        void onProgress(long bytesWritten, long contentLength);
    }

    private final RequestBody requestBody;
    private final ProgressListener listener;

    public CountingRequestBody(RequestBody requestBody, ProgressListener listener) {
        this.requestBody = requestBody;
        this.listener = listener;
    }

    @Override
    public MediaType contentType() {
        return requestBody.contentType();
    }

    @Override
    public long contentLength() throws IOException {
        return requestBody.contentLength();
    }

    @Override
    public void writeTo(BufferedSink sink) throws IOException {
        long contentLength = contentLength();

        ForwardingSink forwardingSink = new ForwardingSink(sink) {
            long bytesWritten = 0;

            @Override
            public void write(Buffer source, long byteCount) throws IOException {
                super.write(source, byteCount);
                bytesWritten += byteCount;
                listener.onProgress(bytesWritten, contentLength);
            }
        };

        BufferedSink bufferedSink = Okio.buffer(forwardingSink);
        requestBody.writeTo(bufferedSink);
        bufferedSink.flush();
    }
}
