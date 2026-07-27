package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import defpackage.lf;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final a dataSpec;
    public final int type;

    @Deprecated
    public HttpDataSource$HttpDataSourceException(a aVar, int i) {
        this(aVar, 2000, i);
    }

    private static int assignErrorCode(int i, int i2) {
        if (i == 2000 && i2 == 1) {
            return 2001;
        }
        return i;
    }

    public static HttpDataSource$HttpDataSourceException createForIOException(final IOException iOException, final a aVar, int i) {
        String message = iOException.getMessage();
        int i2 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !lf.e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i2 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, aVar) { // from class: com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException
        } : new HttpDataSource$HttpDataSourceException(iOException, aVar, i2, i);
    }

    public HttpDataSource$HttpDataSourceException(a aVar, int i, int i2) {
        super(assignErrorCode(i, i2));
        this.dataSpec = aVar;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, a aVar, int i) {
        this(str, aVar, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(String str, a aVar, int i, int i2) {
        super(str, assignErrorCode(i, i2));
        this.dataSpec = aVar;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(IOException iOException, a aVar, int i) {
        this(iOException, aVar, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, a aVar, int i, int i2) {
        super(iOException, assignErrorCode(i, i2));
        this.dataSpec = aVar;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, a aVar, int i) {
        this(str, iOException, aVar, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(String str, @Nullable IOException iOException, a aVar, int i, int i2) {
        super(str, iOException, assignErrorCode(i, i2));
        this.dataSpec = aVar;
        this.type = i2;
    }
}
