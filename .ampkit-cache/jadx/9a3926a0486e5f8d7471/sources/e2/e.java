package e2;

import com.google.android.exoplayer2.decoder.k;

/* JADX INFO: loaded from: classes.dex */
final class e extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k.a f9673c;

    public e(k.a aVar) {
        this.f9673c = aVar;
    }

    @Override // com.google.android.exoplayer2.decoder.k
    public final void release() {
        this.f9673c.a(this);
    }
}
