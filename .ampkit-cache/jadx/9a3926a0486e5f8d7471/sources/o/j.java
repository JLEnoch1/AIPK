package o;

import java.util.Arrays;
import o.b;

/* JADX INFO: loaded from: classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f12538n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12539a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12540b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12541c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f12542d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f12543e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f12544f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f12545g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f12546h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f12547i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f12548j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f12549k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f12550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f12551m;

    j(b bVar, c cVar) {
        this.f12550l = bVar;
        this.f12551m = cVar;
        clear();
    }

    private void l(i iVar, int i6) {
        int[] iArr;
        int i7 = iVar.f12526c % this.f12541c;
        int[] iArr2 = this.f12542d;
        int i8 = iArr2[i7];
        if (i8 == -1) {
            iArr2[i7] = i6;
        } else {
            while (true) {
                iArr = this.f12543e;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                } else {
                    i8 = i9;
                }
            }
            iArr[i8] = i6;
        }
        this.f12543e[i6] = -1;
    }

    private void m(int i6, i iVar, float f6) {
        this.f12544f[i6] = iVar.f12526c;
        this.f12545g[i6] = f6;
        this.f12546h[i6] = -1;
        this.f12547i[i6] = -1;
        iVar.a(this.f12550l);
        iVar.f12536m++;
        this.f12548j++;
    }

    private int n() {
        for (int i6 = 0; i6 < this.f12540b; i6++) {
            if (this.f12544f[i6] == -1) {
                return i6;
            }
        }
        return -1;
    }

    private void o() {
        int i6 = this.f12540b * 2;
        this.f12544f = Arrays.copyOf(this.f12544f, i6);
        this.f12545g = Arrays.copyOf(this.f12545g, i6);
        this.f12546h = Arrays.copyOf(this.f12546h, i6);
        this.f12547i = Arrays.copyOf(this.f12547i, i6);
        this.f12543e = Arrays.copyOf(this.f12543e, i6);
        for (int i7 = this.f12540b; i7 < i6; i7++) {
            this.f12544f[i7] = -1;
            this.f12543e[i7] = -1;
        }
        this.f12540b = i6;
    }

    private void q(int i6, i iVar, float f6) {
        int iN = n();
        m(iN, iVar, f6);
        if (i6 != -1) {
            this.f12546h[iN] = i6;
            int[] iArr = this.f12547i;
            iArr[iN] = iArr[i6];
            iArr[i6] = iN;
        } else {
            this.f12546h[iN] = -1;
            if (this.f12548j > 0) {
                this.f12547i[iN] = this.f12549k;
                this.f12549k = iN;
            } else {
                this.f12547i[iN] = -1;
            }
        }
        int i7 = this.f12547i[iN];
        if (i7 != -1) {
            this.f12546h[i7] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i6;
        int i7 = iVar.f12526c;
        int i8 = i7 % this.f12541c;
        int[] iArr2 = this.f12542d;
        int i9 = iArr2[i8];
        if (i9 == -1) {
            return;
        }
        if (this.f12544f[i9] == i7) {
            int[] iArr3 = this.f12543e;
            iArr2[i8] = iArr3[i9];
            iArr3[i9] = -1;
            return;
        }
        while (true) {
            iArr = this.f12543e;
            i6 = iArr[i9];
            if (i6 == -1 || this.f12544f[i6] == i7) {
                break;
            } else {
                i9 = i6;
            }
        }
        if (i6 == -1 || this.f12544f[i6] != i7) {
            return;
        }
        iArr[i9] = iArr[i6];
        iArr[i6] = -1;
    }

    @Override // o.b.a
    public float a(int i6) {
        int i7 = this.f12548j;
        int i8 = this.f12549k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6) {
                return this.f12545g[i8];
            }
            i8 = this.f12547i[i8];
            if (i8 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // o.b.a
    public void b(i iVar, float f6, boolean z5) {
        float f7 = f12538n;
        if (f6 <= (-f7) || f6 >= f7) {
            int iP = p(iVar);
            if (iP == -1) {
                c(iVar, f6);
                return;
            }
            float[] fArr = this.f12545g;
            float f8 = fArr[iP] + f6;
            fArr[iP] = f8;
            float f9 = f12538n;
            if (f8 <= (-f9) || f8 >= f9) {
                return;
            }
            fArr[iP] = 0.0f;
            j(iVar, z5);
        }
    }

    @Override // o.b.a
    public void c(i iVar, float f6) {
        float f7 = f12538n;
        if (f6 > (-f7) && f6 < f7) {
            j(iVar, true);
            return;
        }
        if (this.f12548j == 0) {
            m(0, iVar, f6);
            l(iVar, 0);
            this.f12549k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f12545g[iP] = f6;
            return;
        }
        if (this.f12548j + 1 >= this.f12540b) {
            o();
        }
        int i6 = this.f12548j;
        int i7 = this.f12549k;
        int i8 = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.f12544f[i7];
            int i11 = iVar.f12526c;
            if (i10 == i11) {
                this.f12545g[i7] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i7;
            }
            i7 = this.f12547i[i7];
            if (i7 == -1) {
                break;
            }
        }
        q(i8, iVar, f6);
    }

    @Override // o.b.a
    public void clear() {
        int i6 = this.f12548j;
        for (int i7 = 0; i7 < i6; i7++) {
            i iVarH = h(i7);
            if (iVarH != null) {
                iVarH.c(this.f12550l);
            }
        }
        for (int i8 = 0; i8 < this.f12540b; i8++) {
            this.f12544f[i8] = -1;
            this.f12543e[i8] = -1;
        }
        for (int i9 = 0; i9 < this.f12541c; i9++) {
            this.f12542d[i9] = -1;
        }
        this.f12548j = 0;
        this.f12549k = -1;
    }

    @Override // o.b.a
    public int d() {
        return this.f12548j;
    }

    @Override // o.b.a
    public boolean e(i iVar) {
        return p(iVar) != -1;
    }

    @Override // o.b.a
    public float f(b bVar, boolean z5) {
        float fG = g(bVar.f12480a);
        j(bVar.f12480a, z5);
        j jVar = (j) bVar.f12484e;
        int iD = jVar.d();
        int i6 = 0;
        int i7 = 0;
        while (i6 < iD) {
            int i8 = jVar.f12544f[i7];
            if (i8 != -1) {
                b(this.f12551m.f12489d[i8], jVar.f12545g[i7] * fG, z5);
                i6++;
            }
            i7++;
        }
        return fG;
    }

    @Override // o.b.a
    public float g(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f12545g[iP];
        }
        return 0.0f;
    }

    @Override // o.b.a
    public i h(int i6) {
        int i7 = this.f12548j;
        if (i7 == 0) {
            return null;
        }
        int i8 = this.f12549k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6 && i8 != -1) {
                return this.f12551m.f12489d[this.f12544f[i8]];
            }
            i8 = this.f12547i[i8];
            if (i8 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // o.b.a
    public void i(float f6) {
        int i6 = this.f12548j;
        int i7 = this.f12549k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f12545g;
            fArr[i7] = fArr[i7] / f6;
            i7 = this.f12547i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    @Override // o.b.a
    public float j(i iVar, boolean z5) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f6 = this.f12545g[iP];
        if (this.f12549k == iP) {
            this.f12549k = this.f12547i[iP];
        }
        this.f12544f[iP] = -1;
        int[] iArr = this.f12546h;
        int i6 = iArr[iP];
        if (i6 != -1) {
            int[] iArr2 = this.f12547i;
            iArr2[i6] = iArr2[iP];
        }
        int i7 = this.f12547i[iP];
        if (i7 != -1) {
            iArr[i7] = iArr[iP];
        }
        this.f12548j--;
        iVar.f12536m--;
        if (z5) {
            iVar.c(this.f12550l);
        }
        return f6;
    }

    @Override // o.b.a
    public void k() {
        int i6 = this.f12548j;
        int i7 = this.f12549k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f12545g;
            fArr[i7] = fArr[i7] * (-1.0f);
            i7 = this.f12547i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f12548j == 0) {
            return -1;
        }
        int i6 = iVar.f12526c;
        int i7 = this.f12542d[i6 % this.f12541c];
        if (i7 == -1) {
            return -1;
        }
        if (this.f12544f[i7] == i6) {
            return i7;
        }
        do {
            i7 = this.f12543e[i7];
            if (i7 == -1) {
                break;
            }
        } while (this.f12544f[i7] != i6);
        if (i7 != -1 && this.f12544f[i7] == i6) {
            return i7;
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb;
        String str = hashCode() + " { ";
        int i6 = this.f12548j;
        for (int i7 = 0; i7 < i6; i7++) {
            i iVarH = h(i7);
            if (iVarH != null) {
                String str2 = str + iVarH + " = " + a(i7) + " ";
                int iP = p(iVarH);
                String str3 = str2 + "[p: ";
                if (this.f12546h[iP] != -1) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(this.f12551m.f12489d[this.f12544f[this.f12546h[iP]]]);
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append("none");
                }
                String str4 = sb.toString() + ", n: ";
                str = (this.f12547i[iP] != -1 ? str4 + this.f12551m.f12489d[this.f12544f[this.f12547i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
