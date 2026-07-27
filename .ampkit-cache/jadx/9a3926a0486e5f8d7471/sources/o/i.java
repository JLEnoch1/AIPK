package o;

import java.util.Arrays;
import java.util.HashSet;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f12523o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12525b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12529f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f12533j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12526c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12527d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12528e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12530g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f12531h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f12532i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f12534k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12535l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12536m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    HashSet f12537n = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f12533j = aVar;
    }

    static void b() {
        f12523o++;
    }

    public final void a(b bVar) {
        int i6 = 0;
        while (true) {
            int i7 = this.f12535l;
            if (i6 >= i7) {
                b[] bVarArr = this.f12534k;
                if (i7 >= bVarArr.length) {
                    this.f12534k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f12534k;
                int i8 = this.f12535l;
                bVarArr2[i8] = bVar;
                this.f12535l = i8 + 1;
                return;
            }
            if (this.f12534k[i6] == bVar) {
                return;
            } else {
                i6++;
            }
        }
    }

    public final void c(b bVar) {
        int i6 = this.f12535l;
        int i7 = 0;
        while (i7 < i6) {
            if (this.f12534k[i7] == bVar) {
                while (i7 < i6 - 1) {
                    b[] bVarArr = this.f12534k;
                    int i8 = i7 + 1;
                    bVarArr[i7] = bVarArr[i8];
                    i7 = i8;
                }
                this.f12535l--;
                return;
            }
            i7++;
        }
    }

    public void d() {
        this.f12525b = null;
        this.f12533j = a.UNKNOWN;
        this.f12528e = 0;
        this.f12526c = -1;
        this.f12527d = -1;
        this.f12529f = 0.0f;
        this.f12530g = false;
        int i6 = this.f12535l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f12534k[i7] = null;
        }
        this.f12535l = 0;
        this.f12536m = 0;
        this.f12524a = false;
        Arrays.fill(this.f12532i, 0.0f);
    }

    public void e(d dVar, float f6) {
        this.f12529f = f6;
        this.f12530g = true;
        int i6 = this.f12535l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f12534k[i7].B(dVar, this, false);
        }
        this.f12535l = 0;
    }

    public void f(a aVar, String str) {
        this.f12533j = aVar;
    }

    public final void g(b bVar) {
        int i6 = this.f12535l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f12534k[i7].C(bVar, false);
        }
        this.f12535l = 0;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f12525b != null) {
            sb = new StringBuilder();
            sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
            sb.append(this.f12525b);
        } else {
            sb = new StringBuilder();
            sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
            sb.append(this.f12526c);
        }
        return sb.toString();
    }
}
