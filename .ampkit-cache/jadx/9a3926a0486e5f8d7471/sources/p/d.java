package p;

import java.util.HashSet;
import java.util.Iterator;
import o.i;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f12746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f12747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f12748d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    o.i f12751g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet f12745a = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12749e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12750f = -1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12752a;

        static {
            int[] iArr = new int[b.values().length];
            f12752a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12752a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12752a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12752a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12752a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12752a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12752a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12752a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12752a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f12746b = eVar;
        this.f12747c = bVar;
    }

    public boolean a(d dVar, int i6, int i7, boolean z5) {
        if (dVar == null) {
            k();
            return true;
        }
        if (!z5 && !j(dVar)) {
            return false;
        }
        this.f12748d = dVar;
        if (dVar.f12745a == null) {
            dVar.f12745a = new HashSet();
        }
        this.f12748d.f12745a.add(this);
        if (i6 > 0) {
            this.f12749e = i6;
        } else {
            this.f12749e = 0;
        }
        this.f12750f = i7;
        return true;
    }

    public int b() {
        d dVar;
        if (this.f12746b.M() == 8) {
            return 0;
        }
        return (this.f12750f <= -1 || (dVar = this.f12748d) == null || dVar.f12746b.M() != 8) ? this.f12749e : this.f12750f;
    }

    public final d c() {
        switch (a.f12752a[this.f12747c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f12746b.D;
            case 3:
                return this.f12746b.B;
            case 4:
                return this.f12746b.E;
            case 5:
                return this.f12746b.C;
            default:
                throw new AssertionError(this.f12747c.name());
        }
    }

    public e d() {
        return this.f12746b;
    }

    public o.i e() {
        return this.f12751g;
    }

    public d f() {
        return this.f12748d;
    }

    public b g() {
        return this.f12747c;
    }

    public boolean h() {
        HashSet hashSet = this.f12745a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).c().i()) {
                return true;
            }
        }
        return false;
    }

    public boolean i() {
        return this.f12748d != null;
    }

    public boolean j(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarG = dVar.g();
        b bVar = this.f12747c;
        if (bVarG == bVar) {
            return bVar != b.BASELINE || (dVar.d().Q() && d().Q());
        }
        switch (a.f12752a[bVar.ordinal()]) {
            case 1:
                return (bVarG == b.BASELINE || bVarG == b.CENTER_X || bVarG == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z5 = bVarG == b.LEFT || bVarG == b.RIGHT;
                if (dVar.d() instanceof g) {
                    return z5 || bVarG == b.CENTER_X;
                }
                return z5;
            case 4:
            case 5:
                boolean z6 = bVarG == b.TOP || bVarG == b.BOTTOM;
                if (dVar.d() instanceof g) {
                    return z6 || bVarG == b.CENTER_Y;
                }
                return z6;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f12747c.name());
        }
    }

    public void k() {
        HashSet hashSet;
        d dVar = this.f12748d;
        if (dVar != null && (hashSet = dVar.f12745a) != null) {
            hashSet.remove(this);
        }
        this.f12748d = null;
        this.f12749e = 0;
        this.f12750f = -1;
    }

    public void l(o.c cVar) {
        o.i iVar = this.f12751g;
        if (iVar == null) {
            this.f12751g = new o.i(i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public String toString() {
        return this.f12746b.p() + ":" + this.f12747c.toString();
    }
}
