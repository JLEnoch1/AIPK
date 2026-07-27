package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.c;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.rv1;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10137a;

    public b() {
        this(-1);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public long a(c.C0438c c0438c) {
        IOException iOException = c0438c.f10145c;
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((c0438c.d - 1) * 1000, 5000);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public int b(int i) {
        int i2 = this.f10137a;
        return i2 == -1 ? i == 7 ? 6 : 3 : i2;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public c.b c(c.a aVar, c.C0438c c0438c) {
        if (!e(c0438c.f10145c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new c.b(1, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        if (aVar.a(2)) {
            return new c.b(2, 60000L);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public /* synthetic */ void d(long j) {
        rv1.a(this, j);
    }

    protected boolean e(IOException iOException) {
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException)) {
            return false;
        }
        int i = ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode;
        return i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503;
    }

    public b(int i) {
        this.f10137a = i;
    }
}
