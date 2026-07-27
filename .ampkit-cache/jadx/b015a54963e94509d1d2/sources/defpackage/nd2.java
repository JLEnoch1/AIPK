package defpackage;

import androidx.annotation.Nullable;
import com.facebook.imagepipeline.nativecode.NativeJpegTranscoder;

/* JADX INFO: loaded from: classes3.dex */
public class nd2 implements fk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24549b;

    public nd2(int i, boolean z) {
        this.f24548a = i;
        this.f24549b = z;
    }

    @Override // defpackage.fk1
    @Nullable
    public ek1 a(si1 si1Var, boolean z) {
        if (si1Var != jf0.f23052a) {
            return null;
        }
        return new NativeJpegTranscoder(z, this.f24548a, this.f24549b);
    }
}
