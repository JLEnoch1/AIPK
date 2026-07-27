package defpackage;

import android.graphics.Bitmap;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class cx3 {
    public static final a f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap.CompressFormat f19964c;
    private final int d;
    private final long e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final cx3 a(Map<?, ?> map) {
            pn1.f(map, "map");
            Object obj = map.get(MediaFormat.KEY_WIDTH);
            pn1.d(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = map.get(MediaFormat.KEY_HEIGHT);
            pn1.d(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj2).intValue();
            Object obj3 = map.get("format");
            pn1.d(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue3 = ((Integer) obj3).intValue();
            Object obj4 = map.get("quality");
            pn1.d(obj4, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue4 = ((Integer) obj4).intValue();
            pn1.d(map.get("frame"), "null cannot be cast to non-null type kotlin.Int");
            return new cx3(iIntValue, iIntValue2, iIntValue3 == 0 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, iIntValue4, ((Integer) r10).intValue());
        }
    }

    public cx3(int i, int i2, Bitmap.CompressFormat compressFormat, int i3, long j) {
        pn1.f(compressFormat, "format");
        this.f19962a = i;
        this.f19963b = i2;
        this.f19964c = compressFormat;
        this.d = i3;
        this.e = j;
    }

    public final Bitmap.CompressFormat a() {
        return this.f19964c;
    }

    public final long b() {
        return this.e;
    }

    public final int c() {
        return this.f19963b;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.f19962a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx3)) {
            return false;
        }
        cx3 cx3Var = (cx3) obj;
        return this.f19962a == cx3Var.f19962a && this.f19963b == cx3Var.f19963b && this.f19964c == cx3Var.f19964c && this.d == cx3Var.d && this.e == cx3Var.e;
    }

    public int hashCode() {
        return (((((((this.f19962a * 31) + this.f19963b) * 31) + this.f19964c.hashCode()) * 31) + this.d) * 31) + lr4.a(this.e);
    }

    public String toString() {
        return "ThumbLoadOption(width=" + this.f19962a + ", height=" + this.f19963b + ", format=" + this.f19964c + ", quality=" + this.d + ", frame=" + this.e + ')';
    }
}
