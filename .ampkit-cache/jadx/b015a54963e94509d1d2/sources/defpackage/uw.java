package defpackage;

import defpackage.sd3;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class uw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final cz3 f26911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26913c;
    private final long d;
    private final int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long[] k;
    private int[] l;

    public uw(int i, int i2, long j, int i3, cz3 cz3Var) {
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        mf.a(z);
        this.d = j;
        this.e = i3;
        this.f26911a = cz3Var;
        this.f26912b = d(i, i2 == 2 ? 1667497984 : 1651965952);
        this.f26913c = i2 == 2 ? d(i, 1650720768) : -1;
        this.k = new long[512];
        this.l = new int[512];
    }

    private static int d(int i, int i2) {
        return (((i % 10) + 48) << 8) | ((i / 10) + 48) | i2;
    }

    private long e(int i) {
        return (this.d * ((long) i)) / ((long) this.e);
    }

    private ud3 h(int i) {
        return new ud3(((long) this.l[i]) * g(), this.k[i]);
    }

    public void a() {
        this.h++;
    }

    public void b(long j) {
        if (this.j == this.l.length) {
            long[] jArr = this.k;
            this.k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.l;
            this.l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.k;
        int i = this.j;
        jArr2[i] = j;
        this.l[i] = this.i;
        this.j = i + 1;
    }

    public void c() {
        this.k = Arrays.copyOf(this.k, this.j);
        this.l = Arrays.copyOf(this.l, this.j);
    }

    public long f() {
        return e(this.h);
    }

    public long g() {
        return e(1);
    }

    public sd3.a i(long j) {
        int iG = (int) (j / g());
        int iH = p54.h(this.l, iG, true, true);
        if (this.l[iH] == iG) {
            return new sd3.a(h(iH));
        }
        ud3 ud3VarH = h(iH);
        int i = iH + 1;
        return i < this.k.length ? new sd3.a(ud3VarH, h(i)) : new sd3.a(ud3VarH);
    }

    public boolean j(int i) {
        return this.f26912b == i || this.f26913c == i;
    }

    public void k() {
        this.i++;
    }

    public boolean l() {
        return Arrays.binarySearch(this.l, this.h) >= 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean m(os0 os0Var) throws IOException {
        int i = this.g;
        int iE = i - this.f26911a.e(os0Var, i, false);
        this.g = iE;
        boolean z = iE == 0;
        if (z) {
            if (this.f > 0) {
                this.f26911a.b(f(), l() ? 1 : 0, this.f, 0, null);
            }
            a();
        }
        return z;
    }

    public void n(int i) {
        this.f = i;
        this.g = i;
    }

    public void o(long j) {
        if (this.j == 0) {
            this.h = 0;
        } else {
            this.h = this.l[p54.i(this.k, j, true, true)];
        }
    }
}
