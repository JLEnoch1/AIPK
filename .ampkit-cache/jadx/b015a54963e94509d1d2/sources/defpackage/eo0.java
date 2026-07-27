package defpackage;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class eo0 implements ct1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final eo0 f20528b = new eo0();

    private eo0() {
    }

    @NonNull
    public static eo0 c() {
        return f20528b;
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
    }

    public String toString() {
        return "EmptySignature";
    }
}
