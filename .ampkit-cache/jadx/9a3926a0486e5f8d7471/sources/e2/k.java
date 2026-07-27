package e2;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends com.google.android.exoplayer2.decoder.k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f9676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9677b;

    @Override // e2.f
    public int a(long j6) {
        return ((f) com.google.android.exoplayer2.util.a.e(this.f9676a)).a(j6 - this.f9677b);
    }

    @Override // e2.f
    public long b(int i6) {
        return ((f) com.google.android.exoplayer2.util.a.e(this.f9676a)).b(i6) + this.f9677b;
    }

    @Override // e2.f
    public List c(long j6) {
        return ((f) com.google.android.exoplayer2.util.a.e(this.f9676a)).c(j6 - this.f9677b);
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public void clear() {
        super.clear();
        this.f9676a = null;
    }

    @Override // e2.f
    public int d() {
        return ((f) com.google.android.exoplayer2.util.a.e(this.f9676a)).d();
    }

    public void e(long j6, f fVar, long j7) {
        this.timeUs = j6;
        this.f9676a = fVar;
        if (j7 != Long.MAX_VALUE) {
            j6 = j7;
        }
        this.f9677b = j6;
    }
}
