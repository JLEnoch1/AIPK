package e2;

import com.google.android.exoplayer2.decoder.k;
import java.nio.ByteBuffer;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends com.google.android.exoplayer2.decoder.l implements g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f9672n;

    protected d(String str) {
        super(new j[2], new k[2]);
        this.f9672n = str;
        v(Segment.SHARE_MINIMUM);
    }

    protected abstract f A(byte[] bArr, int i6, boolean z5);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.l
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final h k(j jVar, k kVar, boolean z5) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(jVar.f3728b);
            kVar.e(jVar.f3730d, A(byteBuffer.array(), byteBuffer.limit(), z5), jVar.f9675h);
            kVar.clearFlag(Integer.MIN_VALUE);
            return null;
        } catch (h e6) {
            return e6;
        }
    }

    @Override // e2.g
    public void b(long j6) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.l
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final j h() {
        return new j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.l
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final k i() {
        return new e(new k.a() { // from class: e2.c
            @Override // com.google.android.exoplayer2.decoder.k.a
            public final void a(com.google.android.exoplayer2.decoder.k kVar) {
                this.f9671a.s((k) kVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.l
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final h j(Throwable th) {
        return new h("Unexpected decode error", th);
    }
}
