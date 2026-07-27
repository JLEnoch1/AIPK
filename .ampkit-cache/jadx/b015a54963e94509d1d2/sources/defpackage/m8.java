package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class m8 implements ct1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ct1 f24121c;

    private m8(int i, ct1 ct1Var) {
        this.f24120b = i;
        this.f24121c = ct1Var;
    }

    @NonNull
    public static ct1 c(@NonNull Context context) {
        return new m8(context.getResources().getConfiguration().uiMode & 48, ne.c(context));
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        this.f24121c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f24120b).array());
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (!(obj instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) obj;
        return this.f24120b == m8Var.f24120b && this.f24121c.equals(m8Var.f24121c);
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return o54.o(this.f24121c, this.f24120b);
    }
}
