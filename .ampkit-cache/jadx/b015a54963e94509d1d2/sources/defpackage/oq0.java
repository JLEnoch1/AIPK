package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class oq0 {
    public static final CancellationException a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
