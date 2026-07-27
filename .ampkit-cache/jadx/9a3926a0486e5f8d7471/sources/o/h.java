package o;

import java.util.Arrays;
import java.util.Comparator;
import o.b;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class h extends o.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f12514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f12515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f12517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f12518l;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f12526c - iVar2.f12526c;
        }
    }

    class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f12520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f12521b;

        public b(h hVar) {
            this.f12521b = hVar;
        }

        public boolean a(i iVar, float f6) {
            boolean z5 = true;
            if (!this.f12520a.f12524a) {
                for (int i6 = 0; i6 < 9; i6++) {
                    float f7 = iVar.f12532i[i6];
                    if (f7 != 0.0f) {
                        float f8 = f7 * f6;
                        if (Math.abs(f8) < 1.0E-4f) {
                            f8 = 0.0f;
                        }
                        this.f12520a.f12532i[i6] = f8;
                    } else {
                        this.f12520a.f12532i[i6] = 0.0f;
                    }
                }
                return true;
            }
            for (int i7 = 0; i7 < 9; i7++) {
                float[] fArr = this.f12520a.f12532i;
                float f9 = fArr[i7] + (iVar.f12532i[i7] * f6);
                fArr[i7] = f9;
                if (Math.abs(f9) < 1.0E-4f) {
                    this.f12520a.f12532i[i7] = 0.0f;
                } else {
                    z5 = false;
                }
            }
            if (z5) {
                h.this.G(this.f12520a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f12520a = iVar;
        }

        public final boolean c() {
            for (int i6 = 8; i6 >= 0; i6--) {
                float f6 = this.f12520a.f12532i[i6];
                if (f6 > 0.0f) {
                    return false;
                }
                if (f6 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f12520a.f12526c - ((i) obj).f12526c;
        }

        public final boolean d(i iVar) {
            int i6 = 8;
            while (true) {
                if (i6 < 0) {
                    break;
                }
                float f6 = iVar.f12532i[i6];
                float f7 = this.f12520a.f12532i[i6];
                if (f7 == f6) {
                    i6--;
                } else if (f7 < f6) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f12520a.f12532i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f12520a != null) {
                for (int i6 = 0; i6 < 9; i6++) {
                    str = str + this.f12520a.f12532i[i6] + " ";
                }
            }
            return str + "] " + this.f12520a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f12513g = 128;
        this.f12514h = new i[128];
        this.f12515i = new i[128];
        this.f12516j = 0;
        this.f12517k = new b(this);
        this.f12518l = cVar;
    }

    private final void F(i iVar) {
        int i6;
        int i7 = this.f12516j + 1;
        i[] iVarArr = this.f12514h;
        if (i7 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f12514h = iVarArr2;
            this.f12515i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f12514h;
        int i8 = this.f12516j;
        iVarArr3[i8] = iVar;
        int i9 = i8 + 1;
        this.f12516j = i9;
        if (i9 > 1 && iVarArr3[i9 - 1].f12526c > iVar.f12526c) {
            int i10 = 0;
            while (true) {
                i6 = this.f12516j;
                if (i10 >= i6) {
                    break;
                }
                this.f12515i[i10] = this.f12514h[i10];
                i10++;
            }
            Arrays.sort(this.f12515i, 0, i6, new a());
            for (int i11 = 0; i11 < this.f12516j; i11++) {
                this.f12514h[i11] = this.f12515i[i11];
            }
        }
        iVar.f12524a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i6 = 0;
        while (i6 < this.f12516j) {
            if (this.f12514h[i6] == iVar) {
                while (true) {
                    int i7 = this.f12516j;
                    if (i6 >= i7 - 1) {
                        this.f12516j = i7 - 1;
                        iVar.f12524a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f12514h;
                        int i8 = i6 + 1;
                        iVarArr[i6] = iVarArr[i8];
                        i6 = i8;
                    }
                }
            } else {
                i6++;
            }
        }
    }

    @Override // o.b
    public void C(o.b bVar, boolean z5) {
        i iVar = bVar.f12480a;
        if (iVar == null) {
            return;
        }
        b.a aVar = bVar.f12484e;
        int iD = aVar.d();
        for (int i6 = 0; i6 < iD; i6++) {
            i iVarH = aVar.h(i6);
            float fA = aVar.a(i6);
            this.f12517k.b(iVarH);
            if (this.f12517k.a(iVar, fA)) {
                F(iVarH);
            }
            this.f12481b += bVar.f12481b * fA;
        }
        G(iVar);
    }

    @Override // o.b, o.d.a
    public void a(i iVar) {
        this.f12517k.b(iVar);
        this.f12517k.e();
        iVar.f12532i[iVar.f12528e] = 1.0f;
        F(iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // o.b, o.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i b(d dVar, boolean[] zArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < this.f12516j; i7++) {
            i iVar = this.f12514h[i7];
            if (!zArr[iVar.f12526c]) {
                this.f12517k.b(iVar);
                b bVar = this.f12517k;
                if (i6 == -1) {
                    if (bVar.c()) {
                        i6 = i7;
                    }
                } else if (bVar.d(this.f12514h[i6])) {
                }
            }
        }
        if (i6 == -1) {
            return null;
        }
        return this.f12514h[i6];
    }

    @Override // o.b, o.d.a
    public void clear() {
        this.f12516j = 0;
        this.f12481b = 0.0f;
    }

    @Override // o.b
    public String toString() {
        String str = HttpUrl.FRAGMENT_ENCODE_SET + " goal -> (" + this.f12481b + ") : ";
        for (int i6 = 0; i6 < this.f12516j; i6++) {
            this.f12517k.b(this.f12514h[i6]);
            str = str + this.f12517k + " ";
        }
        return str;
    }
}
