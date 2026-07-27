package defpackage;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class ry implements g {
    public static final ry f = new ry(1, 2, 3, null);
    private static final String g = p54.t0(0);
    private static final String h = p54.t0(1);
    private static final String i = p54.t0(2);
    private static final String j = p54.t0(3);
    public static final g.a<ry> k = new g.a() { // from class: qy
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return ry.d(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26028c;

    @Nullable
    public final byte[] d;
    private int e;

    public ry(int i2, int i3, int i4, @Nullable byte[] bArr) {
        this.f26026a = i2;
        this.f26027b = i3;
        this.f26028c = i4;
        this.d = bArr;
    }

    @Pure
    public static int b(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 9) {
            return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : -1;
        }
        return 6;
    }

    @Pure
    public static int c(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 16) {
            return 6;
        }
        if (i2 != 18) {
            return (i2 == 6 || i2 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ry d(Bundle bundle) {
        return new ry(bundle.getInt(g, -1), bundle.getInt(h, -1), bundle.getInt(i, -1), bundle.getByteArray(j));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ry.class != obj.getClass()) {
            return false;
        }
        ry ryVar = (ry) obj;
        return this.f26026a == ryVar.f26026a && this.f26027b == ryVar.f26027b && this.f26028c == ryVar.f26028c && Arrays.equals(this.d, ryVar.d);
    }

    public int hashCode() {
        if (this.e == 0) {
            this.e = ((((((527 + this.f26026a) * 31) + this.f26027b) * 31) + this.f26028c) * 31) + Arrays.hashCode(this.d);
        }
        return this.e;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(g, this.f26026a);
        bundle.putInt(h, this.f26027b);
        bundle.putInt(i, this.f26028c);
        bundle.putByteArray(j, this.d);
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f26026a);
        sb.append(", ");
        sb.append(this.f26027b);
        sb.append(", ");
        sb.append(this.f26028c);
        sb.append(", ");
        sb.append(this.d != null);
        sb.append(")");
        return sb.toString();
    }
}
