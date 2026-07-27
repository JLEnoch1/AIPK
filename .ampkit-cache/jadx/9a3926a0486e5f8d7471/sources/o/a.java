package o;

import java.util.Arrays;
import o.b;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f12468l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f12470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f12471c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12469a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12472d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f12473e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f12474f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f12475g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f12476h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12477i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12478j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12479k = false;

    a(b bVar, c cVar) {
        this.f12470b = bVar;
        this.f12471c = cVar;
    }

    @Override // o.b.a
    public float a(int i6) {
        int i7 = this.f12477i;
        for (int i8 = 0; i7 != -1 && i8 < this.f12469a; i8++) {
            if (i8 == i6) {
                return this.f12476h[i7];
            }
            i7 = this.f12475g[i7];
        }
        return 0.0f;
    }

    @Override // o.b.a
    public void b(i iVar, float f6, boolean z5) {
        float f7 = f12468l;
        if (f6 <= (-f7) || f6 >= f7) {
            int i6 = this.f12477i;
            if (i6 == -1) {
                this.f12477i = 0;
                this.f12476h[0] = f6;
                this.f12474f[0] = iVar.f12526c;
                this.f12475g[0] = -1;
                iVar.f12536m++;
                iVar.a(this.f12470b);
                this.f12469a++;
                if (this.f12479k) {
                    return;
                }
                int i7 = this.f12478j + 1;
                this.f12478j = i7;
                int[] iArr = this.f12474f;
                if (i7 >= iArr.length) {
                    this.f12479k = true;
                    this.f12478j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i8 = -1;
            for (int i9 = 0; i6 != -1 && i9 < this.f12469a; i9++) {
                int i10 = this.f12474f[i6];
                int i11 = iVar.f12526c;
                if (i10 == i11) {
                    float[] fArr = this.f12476h;
                    float f8 = fArr[i6] + f6;
                    float f9 = f12468l;
                    if (f8 > (-f9) && f8 < f9) {
                        f8 = 0.0f;
                    }
                    fArr[i6] = f8;
                    if (f8 == 0.0f) {
                        if (i6 == this.f12477i) {
                            this.f12477i = this.f12475g[i6];
                        } else {
                            int[] iArr2 = this.f12475g;
                            iArr2[i8] = iArr2[i6];
                        }
                        if (z5) {
                            iVar.c(this.f12470b);
                        }
                        if (this.f12479k) {
                            this.f12478j = i6;
                        }
                        iVar.f12536m--;
                        this.f12469a--;
                        return;
                    }
                    return;
                }
                if (i10 < i11) {
                    i8 = i6;
                }
                i6 = this.f12475g[i6];
            }
            int length = this.f12478j;
            int i12 = length + 1;
            if (this.f12479k) {
                int[] iArr3 = this.f12474f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i12;
            }
            int[] iArr4 = this.f12474f;
            if (length >= iArr4.length && this.f12469a < iArr4.length) {
                int i13 = 0;
                while (true) {
                    int[] iArr5 = this.f12474f;
                    if (i13 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i13] == -1) {
                        length = i13;
                        break;
                    }
                    i13++;
                }
            }
            int[] iArr6 = this.f12474f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i14 = this.f12472d * 2;
                this.f12472d = i14;
                this.f12479k = false;
                this.f12478j = length - 1;
                this.f12476h = Arrays.copyOf(this.f12476h, i14);
                this.f12474f = Arrays.copyOf(this.f12474f, this.f12472d);
                this.f12475g = Arrays.copyOf(this.f12475g, this.f12472d);
            }
            this.f12474f[length] = iVar.f12526c;
            this.f12476h[length] = f6;
            int[] iArr7 = this.f12475g;
            if (i8 != -1) {
                iArr7[length] = iArr7[i8];
                iArr7[i8] = length;
            } else {
                iArr7[length] = this.f12477i;
                this.f12477i = length;
            }
            iVar.f12536m++;
            iVar.a(this.f12470b);
            this.f12469a++;
            if (!this.f12479k) {
                this.f12478j++;
            }
            int i15 = this.f12478j;
            int[] iArr8 = this.f12474f;
            if (i15 >= iArr8.length) {
                this.f12479k = true;
                this.f12478j = iArr8.length - 1;
            }
        }
    }

    @Override // o.b.a
    public final void c(i iVar, float f6) {
        if (f6 == 0.0f) {
            j(iVar, true);
            return;
        }
        int i6 = this.f12477i;
        if (i6 == -1) {
            this.f12477i = 0;
            this.f12476h[0] = f6;
            this.f12474f[0] = iVar.f12526c;
            this.f12475g[0] = -1;
            iVar.f12536m++;
            iVar.a(this.f12470b);
            this.f12469a++;
            if (this.f12479k) {
                return;
            }
            int i7 = this.f12478j + 1;
            this.f12478j = i7;
            int[] iArr = this.f12474f;
            if (i7 >= iArr.length) {
                this.f12479k = true;
                this.f12478j = iArr.length - 1;
                return;
            }
            return;
        }
        int i8 = -1;
        for (int i9 = 0; i6 != -1 && i9 < this.f12469a; i9++) {
            int i10 = this.f12474f[i6];
            int i11 = iVar.f12526c;
            if (i10 == i11) {
                this.f12476h[i6] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i6;
            }
            i6 = this.f12475g[i6];
        }
        int length = this.f12478j;
        int i12 = length + 1;
        if (this.f12479k) {
            int[] iArr2 = this.f12474f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i12;
        }
        int[] iArr3 = this.f12474f;
        if (length >= iArr3.length && this.f12469a < iArr3.length) {
            int i13 = 0;
            while (true) {
                int[] iArr4 = this.f12474f;
                if (i13 >= iArr4.length) {
                    break;
                }
                if (iArr4[i13] == -1) {
                    length = i13;
                    break;
                }
                i13++;
            }
        }
        int[] iArr5 = this.f12474f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i14 = this.f12472d * 2;
            this.f12472d = i14;
            this.f12479k = false;
            this.f12478j = length - 1;
            this.f12476h = Arrays.copyOf(this.f12476h, i14);
            this.f12474f = Arrays.copyOf(this.f12474f, this.f12472d);
            this.f12475g = Arrays.copyOf(this.f12475g, this.f12472d);
        }
        this.f12474f[length] = iVar.f12526c;
        this.f12476h[length] = f6;
        int[] iArr6 = this.f12475g;
        if (i8 != -1) {
            iArr6[length] = iArr6[i8];
            iArr6[i8] = length;
        } else {
            iArr6[length] = this.f12477i;
            this.f12477i = length;
        }
        iVar.f12536m++;
        iVar.a(this.f12470b);
        int i15 = this.f12469a + 1;
        this.f12469a = i15;
        if (!this.f12479k) {
            this.f12478j++;
        }
        int[] iArr7 = this.f12474f;
        if (i15 >= iArr7.length) {
            this.f12479k = true;
        }
        if (this.f12478j >= iArr7.length) {
            this.f12479k = true;
            this.f12478j = iArr7.length - 1;
        }
    }

    @Override // o.b.a
    public final void clear() {
        int i6 = this.f12477i;
        for (int i7 = 0; i6 != -1 && i7 < this.f12469a; i7++) {
            i iVar = this.f12471c.f12489d[this.f12474f[i6]];
            if (iVar != null) {
                iVar.c(this.f12470b);
            }
            i6 = this.f12475g[i6];
        }
        this.f12477i = -1;
        this.f12478j = -1;
        this.f12479k = false;
        this.f12469a = 0;
    }

    @Override // o.b.a
    public int d() {
        return this.f12469a;
    }

    @Override // o.b.a
    public boolean e(i iVar) {
        int i6 = this.f12477i;
        if (i6 == -1) {
            return false;
        }
        for (int i7 = 0; i6 != -1 && i7 < this.f12469a; i7++) {
            if (this.f12474f[i6] == iVar.f12526c) {
                return true;
            }
            i6 = this.f12475g[i6];
        }
        return false;
    }

    @Override // o.b.a
    public float f(b bVar, boolean z5) {
        float fG = g(bVar.f12480a);
        j(bVar.f12480a, z5);
        b.a aVar = bVar.f12484e;
        int iD = aVar.d();
        for (int i6 = 0; i6 < iD; i6++) {
            i iVarH = aVar.h(i6);
            b(iVarH, aVar.g(iVarH) * fG, z5);
        }
        return fG;
    }

    @Override // o.b.a
    public final float g(i iVar) {
        int i6 = this.f12477i;
        for (int i7 = 0; i6 != -1 && i7 < this.f12469a; i7++) {
            if (this.f12474f[i6] == iVar.f12526c) {
                return this.f12476h[i6];
            }
            i6 = this.f12475g[i6];
        }
        return 0.0f;
    }

    @Override // o.b.a
    public i h(int i6) {
        int i7 = this.f12477i;
        for (int i8 = 0; i7 != -1 && i8 < this.f12469a; i8++) {
            if (i8 == i6) {
                return this.f12471c.f12489d[this.f12474f[i7]];
            }
            i7 = this.f12475g[i7];
        }
        return null;
    }

    @Override // o.b.a
    public void i(float f6) {
        int i6 = this.f12477i;
        for (int i7 = 0; i6 != -1 && i7 < this.f12469a; i7++) {
            float[] fArr = this.f12476h;
            fArr[i6] = fArr[i6] / f6;
            i6 = this.f12475g[i6];
        }
    }

    @Override // o.b.a
    public final float j(i iVar, boolean z5) {
        if (this.f12473e == iVar) {
            this.f12473e = null;
        }
        int i6 = this.f12477i;
        if (i6 == -1) {
            return 0.0f;
        }
        int i7 = 0;
        int i8 = -1;
        while (i6 != -1 && i7 < this.f12469a) {
            if (this.f12474f[i6] == iVar.f12526c) {
                if (i6 == this.f12477i) {
                    this.f12477i = this.f12475g[i6];
                } else {
                    int[] iArr = this.f12475g;
                    iArr[i8] = iArr[i6];
                }
                if (z5) {
                    iVar.c(this.f12470b);
                }
                iVar.f12536m--;
                this.f12469a--;
                this.f12474f[i6] = -1;
                if (this.f12479k) {
                    this.f12478j = i6;
                }
                return this.f12476h[i6];
            }
            i7++;
            i8 = i6;
            i6 = this.f12475g[i6];
        }
        return 0.0f;
    }

    @Override // o.b.a
    public void k() {
        int i6 = this.f12477i;
        for (int i7 = 0; i6 != -1 && i7 < this.f12469a; i7++) {
            float[] fArr = this.f12476h;
            fArr[i6] = fArr[i6] * (-1.0f);
            i6 = this.f12475g[i6];
        }
    }

    public String toString() {
        int i6 = this.f12477i;
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        for (int i7 = 0; i6 != -1 && i7 < this.f12469a; i7++) {
            str = ((str + " -> ") + this.f12476h[i6] + " : ") + this.f12471c.f12489d[this.f12474f[i6]];
            i6 = this.f12475g[i6];
        }
        return str;
    }
}
