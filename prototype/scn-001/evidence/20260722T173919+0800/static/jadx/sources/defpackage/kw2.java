package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import defpackage.x70;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class kw2 implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kw2 f23741a = new kw2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x70.a f23742b = new x70.a() { // from class: jw2
        @Override // x70.a
        public final x70 a() {
            return kw2.h();
        }
    };

    private kw2() {
    }

    public static /* synthetic */ kw2 h() {
        return new kw2();
    }

    @Override // defpackage.x70
    public long a(a aVar) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // defpackage.x70
    public void close() {
    }

    @Override // defpackage.x70
    public /* synthetic */ Map d() {
        return w70.a(this);
    }

    @Override // defpackage.x70
    public void g(xz3 xz3Var) {
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        return null;
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
