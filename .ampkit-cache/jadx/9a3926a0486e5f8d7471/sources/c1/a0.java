package c1;

import com.google.android.exoplayer2.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public interface a0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f3285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3287d;

        public a(int i6, byte[] bArr, int i7, int i8) {
            this.f3284a = i6;
            this.f3285b = bArr;
            this.f3286c = i7;
            this.f3287d = i8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3284a == aVar.f3284a && this.f3286c == aVar.f3286c && this.f3287d == aVar.f3287d && Arrays.equals(this.f3285b, aVar.f3285b);
        }

        public int hashCode() {
            return (((((this.f3284a * 31) + Arrays.hashCode(this.f3285b)) * 31) + this.f3286c) * 31) + this.f3287d;
        }
    }

    void a(com.google.android.exoplayer2.util.y yVar, int i6);

    int b(q2.h hVar, int i6, boolean z5);

    int c(q2.h hVar, int i6, boolean z5, int i7);

    void d(long j6, int i6, int i7, int i8, a aVar);

    void e(s0 s0Var);

    void f(com.google.android.exoplayer2.util.y yVar, int i6, int i7);
}
