package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public interface cz3 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f19978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19979c;
        public final int d;

        public a(int i, byte[] bArr, int i2, int i3) {
            this.f19977a = i;
            this.f19978b = bArr;
            this.f19979c = i2;
            this.d = i3;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f19977a == aVar.f19977a && this.f19979c == aVar.f19979c && this.d == aVar.d && Arrays.equals(this.f19978b, aVar.f19978b);
        }

        public int hashCode() {
            return (((((this.f19977a * 31) + Arrays.hashCode(this.f19978b)) * 31) + this.f19979c) * 31) + this.d;
        }
    }

    void a(cq2 cq2Var, int i);

    void b(long j, int i, int i2, int i3, @Nullable a aVar);

    void c(cq2 cq2Var, int i, int i2);

    void d(v0 v0Var);

    int e(t70 t70Var, int i, boolean z) throws IOException;

    int f(t70 t70Var, int i, boolean z, int i2) throws IOException;
}
