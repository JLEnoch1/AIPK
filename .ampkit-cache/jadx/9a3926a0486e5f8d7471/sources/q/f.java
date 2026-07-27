package q;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f12891d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12894g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f12888a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12889b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12890c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f12892e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f12895h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f12896i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12897j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List f12898k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List f12899l = new ArrayList();

    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(m mVar) {
        this.f12891d = mVar;
    }

    @Override // q.d
    public void a(d dVar) {
        Iterator it = this.f12899l.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f12897j) {
                return;
            }
        }
        this.f12890c = true;
        d dVar2 = this.f12888a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f12889b) {
            this.f12891d.a(this);
            return;
        }
        f fVar = null;
        int i6 = 0;
        for (f fVar2 : this.f12899l) {
            if (!(fVar2 instanceof g)) {
                i6++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i6 == 1 && fVar.f12897j) {
            g gVar = this.f12896i;
            if (gVar != null) {
                if (!gVar.f12897j) {
                    return;
                } else {
                    this.f12893f = this.f12895h * gVar.f12894g;
                }
            }
            d(fVar.f12894g + this.f12893f);
        }
        d dVar3 = this.f12888a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f12898k.add(dVar);
        if (this.f12897j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f12899l.clear();
        this.f12898k.clear();
        this.f12897j = false;
        this.f12894g = 0;
        this.f12890c = false;
        this.f12889b = false;
    }

    public void d(int i6) {
        if (this.f12897j) {
            return;
        }
        this.f12897j = true;
        this.f12894g = i6;
        for (d dVar : this.f12898k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12891d.f12915b.p());
        sb.append(":");
        sb.append(this.f12892e);
        sb.append("(");
        sb.append(this.f12897j ? Integer.valueOf(this.f12894g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f12899l.size());
        sb.append(":d=");
        sb.append(this.f12898k.size());
        sb.append(">");
        return sb.toString();
    }
}
