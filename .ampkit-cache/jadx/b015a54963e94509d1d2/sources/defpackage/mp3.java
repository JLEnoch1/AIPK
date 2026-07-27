package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class mp3 implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x70 f24294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f24296c = Uri.EMPTY;
    private Map<String, List<String>> d = Collections.emptyMap();

    public mp3(x70 x70Var) {
        this.f24294a = (x70) mf.e(x70Var);
    }

    @Override // defpackage.x70
    public long a(a aVar) throws IOException {
        this.f24296c = aVar.f10131a;
        this.d = Collections.emptyMap();
        long jA = this.f24294a.a(aVar);
        this.f24296c = (Uri) mf.e(getUri());
        this.d = d();
        return jA;
    }

    @Override // defpackage.x70
    public void close() throws IOException {
        this.f24294a.close();
    }

    @Override // defpackage.x70
    public Map<String, List<String>> d() {
        return this.f24294a.d();
    }

    @Override // defpackage.x70
    public void g(xz3 xz3Var) {
        mf.e(xz3Var);
        this.f24294a.g(xz3Var);
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        return this.f24294a.getUri();
    }

    public long h() {
        return this.f24295b;
    }

    public Uri p() {
        return this.f24296c;
    }

    public Map<String, List<String>> q() {
        return this.d;
    }

    public void r() {
        this.f24295b = 0L;
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f24294a.read(bArr, i, i2);
        if (i3 != -1) {
            this.f24295b += (long) i3;
        }
        return i3;
    }
}
