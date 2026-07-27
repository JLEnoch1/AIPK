package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class p03 implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x70 f25096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityTaskManager f25097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25098c;

    public p03(x70 x70Var, PriorityTaskManager priorityTaskManager, int i) {
        this.f25096a = (x70) mf.e(x70Var);
        this.f25097b = (PriorityTaskManager) mf.e(priorityTaskManager);
        this.f25098c = i;
    }

    @Override // defpackage.x70
    public long a(a aVar) throws IOException {
        this.f25097b.b(this.f25098c);
        return this.f25096a.a(aVar);
    }

    @Override // defpackage.x70
    public void close() throws IOException {
        this.f25096a.close();
    }

    @Override // defpackage.x70
    public Map<String, List<String>> d() {
        return this.f25096a.d();
    }

    @Override // defpackage.x70
    public void g(xz3 xz3Var) {
        mf.e(xz3Var);
        this.f25096a.g(xz3Var);
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        return this.f25096a.getUri();
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws IOException {
        this.f25097b.b(this.f25098c);
        return this.f25096a.read(bArr, i, i2);
    }
}
