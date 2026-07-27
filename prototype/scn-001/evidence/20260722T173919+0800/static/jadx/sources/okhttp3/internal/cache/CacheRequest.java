package okhttp3.internal.cache;

import defpackage.im3;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface CacheRequest {
    void abort();

    im3 body() throws IOException;
}
