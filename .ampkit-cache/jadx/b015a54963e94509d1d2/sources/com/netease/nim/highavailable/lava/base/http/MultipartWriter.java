package com.netease.nim.highavailable.lava.base.http;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes4.dex */
public interface MultipartWriter {
    void addPart(PrintWriter printWriter, OutputStream outputStream) throws IOException;
}
