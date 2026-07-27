package xyz.adscope.common.network;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface Content {
    long contentLength();

    String contentType();

    void writeTo(OutputStream outputStream);
}
