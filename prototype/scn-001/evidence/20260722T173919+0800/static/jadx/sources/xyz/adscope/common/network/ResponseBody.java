package xyz.adscope.common.network;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface ResponseBody extends Closeable {
    byte[] byteArray();

    InputStream stream();

    String string();
}
