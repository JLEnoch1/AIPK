package freemarker.core;

import defpackage.du3;
import defpackage.kt3;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.ut3;
import freemarker.core.f5;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
final class a5 extends f5 {
    private static Class[] j;
    private final f5 g;
    private final f5 h;
    private boolean i;

    class a implements du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f21021c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean e;
        final /* synthetic */ du3 f;
        final /* synthetic */ int g;

        a(boolean z, int i, boolean z2, du3 du3Var, int i2) {
            this.f21021c = z;
            this.d = i;
            this.e = z2;
            this.f = du3Var;
            this.g = i2;
        }

        public void a() throws TemplateModelException {
            if (this.f21019a) {
                return;
            }
            a5.this.m0(this.f, this.g);
            this.f21020b = this.g;
            this.f21019a = true;
        }

        @Override // defpackage.du3
        public boolean hasNext() throws TemplateModelException {
            a();
            return (this.f21021c || this.f21020b <= this.d) && (!this.e || this.f.hasNext());
        }

        @Override // defpackage.du3
        public freemarker.template.l next() throws TemplateModelException {
            a();
            if (!this.f21021c && this.f21020b > this.d) {
                throw new _TemplateModelException("Iterator has no more elements (at index ", Integer.valueOf(this.f21020b), ")");
            }
            if (!this.e && !this.f.hasNext()) {
                throw a5.this.l0(this.f21020b, this.d);
            }
            freemarker.template.l next = this.f.next();
            this.f21020b++;
            return next;
        }
    }

    static {
        Class[] clsArr = new Class[NonStringException.STRING_COERCABLE_TYPES.length + 1];
        j = clsArr;
        int i = 0;
        clsArr[0] = ou3.class;
        while (true) {
            Class[] clsArr2 = NonStringException.STRING_COERCABLE_TYPES;
            if (i >= clsArr2.length) {
                return;
            }
            int i2 = i + 1;
            j[i2] = clsArr2[i];
            i = i2;
        }
    }

    a5(f5 f5Var, f5 f5Var2) {
        this.h = f5Var;
        this.g = f5Var2;
        f5Var.J();
    }

    private freemarker.template.l f0(freemarker.template.l lVar, int i, Environment environment) throws TemplateException {
        int size;
        if (lVar instanceof ou3) {
            ou3 ou3Var = (ou3) lVar;
            try {
                size = ou3Var.size();
            } catch (Exception unused) {
                size = Integer.MAX_VALUE;
            }
            if (i < size) {
                return ou3Var.get(i);
            }
            return null;
        }
        int i2 = 0;
        if (lVar instanceof e6) {
            e6 e6Var = (e6) lVar;
            if (e6Var.d()) {
                if (i < 0) {
                    return null;
                }
                du3 it = e6Var.iterator();
                while (it.hasNext()) {
                    freemarker.template.l next = it.next();
                    if (i == i2) {
                        return next;
                    }
                    i2++;
                }
                return null;
            }
        }
        try {
            String strL = this.h.L(environment);
            try {
                return new SimpleScalar(strL.substring(i, i + 1));
            } catch (IndexOutOfBoundsException e) {
                if (i < 0) {
                    throw new _MiscTemplateException("Negative index not allowed: ", Integer.valueOf(i));
                }
                if (i >= strL.length()) {
                    throw new _MiscTemplateException("String index out of range: The index was ", Integer.valueOf(i), " (0-based), but the length of the string is only ", Integer.valueOf(strL.length()), ".");
                }
                throw new RuntimeException("Can't explain exception", e);
            }
        } catch (NonStringException unused2) {
            throw new UnexpectedTypeException(this.h, lVar, "sequence or string or something automatically convertible to string (number, date or boolean)", j, lVar instanceof ut3 ? "You had a numberical value inside the []. Currently that's only supported for sequences (lists) and strings. To get a Map item with a non-string key, use myMap?api.get(myKey)." : null, environment);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private freemarker.template.l g0(freemarker.template.l lVar, RangeModel rangeModel, Environment environment) throws TemplateException {
        String strL;
        ou3 ou3Var;
        e6 e6Var;
        boolean zIsRightUnbounded;
        int begining;
        int size;
        boolean z;
        int size2;
        int i;
        if (lVar instanceof ou3) {
            ou3Var = (ou3) lVar;
            strL = null;
        } else {
            try {
                if (lVar instanceof e6) {
                    e6 e6Var2 = (e6) lVar;
                    if (e6Var2.d()) {
                        e6Var = e6Var2;
                        strL = null;
                        ou3Var = null;
                        int size3 = rangeModel.size();
                        zIsRightUnbounded = rangeModel.isRightUnbounded();
                        boolean zIsRightAdaptive = rangeModel.isRightAdaptive();
                        if (zIsRightUnbounded && size3 == 0) {
                            return i0(ou3Var != null);
                        }
                        begining = rangeModel.getBegining();
                        if (begining >= 0) {
                            throw new _MiscTemplateException(this.g, "Negative range start index (", Integer.valueOf(begining), ") isn't allowed for a range used for slicing.");
                        }
                        int step = rangeModel.getStep();
                        if (strL != null) {
                            size2 = strL.length();
                        } else if (ou3Var != null) {
                            size2 = ou3Var.size();
                        } else {
                            if (e6Var instanceof kt3) {
                                size = ((kt3) e6Var).size();
                                z = true;
                                String str = ResIdentify.RES_TYPE_STRING;
                                if (!z && (!(zIsRightAdaptive && step == 1) ? begining < size : begining <= size)) {
                                    f5 f5Var = this.g;
                                    Object[] objArr = new Object[10];
                                    objArr[0] = "Range start index ";
                                    objArr[1] = Integer.valueOf(begining);
                                    objArr[2] = " is out of bounds, because the sliced ";
                                    if (strL == null) {
                                        str = "sequence";
                                    }
                                    objArr[3] = str;
                                    objArr[4] = " has only ";
                                    objArr[5] = Integer.valueOf(size);
                                    objArr[6] = " ";
                                    objArr[7] = strL == null ? "element(s)" : "character(s)";
                                    objArr[8] = ". ";
                                    objArr[9] = "(Note that indices are 0-based).";
                                    throw new _MiscTemplateException(f5Var, objArr);
                                }
                                if (zIsRightUnbounded) {
                                    size3 = z ? size - begining : -1;
                                } else {
                                    int i2 = ((size3 - 1) * step) + begining;
                                    if (i2 < 0) {
                                        if (!zIsRightAdaptive) {
                                            throw new _MiscTemplateException(this.g, "Negative range end index (", Integer.valueOf(i2), ") isn't allowed for a range used for slicing.");
                                        }
                                        size3 = begining + 1;
                                    } else if (z && i2 >= size) {
                                        if (!zIsRightAdaptive) {
                                            f5 f5Var2 = this.g;
                                            Object[] objArr2 = new Object[9];
                                            objArr2[0] = "Range end index ";
                                            objArr2[1] = Integer.valueOf(i2);
                                            objArr2[2] = " is out of bounds, because the sliced ";
                                            if (strL == null) {
                                                str = "sequence";
                                            }
                                            objArr2[3] = str;
                                            objArr2[4] = " has only ";
                                            objArr2[5] = Integer.valueOf(size);
                                            objArr2[6] = " ";
                                            objArr2[7] = strL == null ? "element(s)" : "character(s)";
                                            objArr2[8] = ". (Note that indices are 0-based).";
                                            throw new _MiscTemplateException(f5Var2, objArr2);
                                        }
                                        size3 = Math.abs(size - begining);
                                    }
                                }
                                if (size3 == 0) {
                                    return i0(ou3Var != null);
                                }
                                if (ou3Var != null) {
                                    ArrayList arrayList = new ArrayList(size3);
                                    for (int i3 = 0; i3 < size3; i3++) {
                                        arrayList.add(ou3Var.get(begining));
                                        begining += step;
                                    }
                                    return new SimpleSequence(arrayList, (freemarker.template.h) null);
                                }
                                if (e6Var != null) {
                                    if (step == 1) {
                                        return j0(e6Var.iterator(), rangeModel, size3, z);
                                    }
                                    if (step == -1) {
                                        return k0(e6Var.iterator(), rangeModel, size3);
                                    }
                                    throw new AssertionError();
                                }
                                if (step >= 0 || size3 <= 1) {
                                    i = size3 + begining;
                                } else {
                                    if (!rangeModel.isAffectedByStringSlicingBug() || size3 != 2) {
                                        throw new _MiscTemplateException(this.g, "Decreasing ranges aren't allowed for slicing strings (as it would give reversed text). The index range was: first = ", Integer.valueOf(begining), ", last = ", Integer.valueOf(begining + ((size3 - 1) * step)));
                                    }
                                    i = begining;
                                }
                                return new SimpleScalar(strL.substring(begining, i));
                            }
                            size = Integer.MAX_VALUE;
                            z = false;
                            String str2 = ResIdentify.RES_TYPE_STRING;
                            if (!z) {
                            }
                            if (zIsRightUnbounded) {
                            }
                            if (size3 == 0) {
                            }
                        }
                        size = size2;
                        z = true;
                        String str22 = ResIdentify.RES_TYPE_STRING;
                        if (!z) {
                        }
                        if (zIsRightUnbounded) {
                        }
                        if (size3 == 0) {
                        }
                    }
                }
                strL = this.h.L(environment);
                ou3Var = null;
            } catch (NonStringException unused) {
                f5 f5Var3 = this.h;
                throw new UnexpectedTypeException(f5Var3, f5Var3.K(environment), "sequence or string or something automatically convertible to string (number, date or boolean)", j, environment);
            }
        }
        e6Var = null;
        int size32 = rangeModel.size();
        zIsRightUnbounded = rangeModel.isRightUnbounded();
        boolean zIsRightAdaptive2 = rangeModel.isRightAdaptive();
        if (zIsRightUnbounded) {
        }
        begining = rangeModel.getBegining();
        if (begining >= 0) {
        }
    }

    private freemarker.template.l h0(freemarker.template.l lVar, String str, Environment environment) throws TemplateException {
        if (lVar instanceof ut3) {
            return ((ut3) lVar).get(str);
        }
        throw new NonHashException(this.h, lVar, environment);
    }

    private freemarker.template.l i0(boolean z) {
        return z ? freemarker.template.n.j(this) < freemarker.template.n.d ? new SimpleSequence(Collections.EMPTY_LIST, (freemarker.template.h) null) : Constants.i : nu3.g0;
    }

    private freemarker.template.l j0(du3 du3Var, RangeModel rangeModel, int i, boolean z) throws TemplateModelException {
        int begining = rangeModel.getBegining();
        int size = begining + (rangeModel.size() - 1);
        boolean zIsRightAdaptive = rangeModel.isRightAdaptive();
        boolean zIsRightUnbounded = rangeModel.isRightUnbounded();
        if (this.i) {
            a aVar = new a(zIsRightUnbounded, size, zIsRightAdaptive, du3Var, begining);
            return (i == -1 || !z) ? new j6(aVar, true) : new g6(aVar, i, true);
        }
        ArrayList arrayList = i != -1 ? new ArrayList(i) : new ArrayList();
        m0(du3Var, begining);
        while (true) {
            if (!zIsRightUnbounded && begining > size) {
                break;
            }
            if (du3Var.hasNext()) {
                arrayList.add(du3Var.next());
                begining++;
            } else if (!zIsRightAdaptive) {
                throw l0(begining, size);
            }
        }
        return new SimpleSequence(arrayList, (freemarker.template.h) null);
    }

    private freemarker.template.l k0(du3 du3Var, RangeModel rangeModel, int i) throws TemplateException {
        int begining = rangeModel.getBegining();
        int i2 = 0;
        int iMax = Math.max(begining - (rangeModel.size() - 1), 0);
        int i3 = (begining - iMax) + 1;
        freemarker.template.l[] lVarArr = new freemarker.template.l[i3];
        int i4 = i3 - 1;
        while (i2 <= begining && du3Var.hasNext()) {
            freemarker.template.l next = du3Var.next();
            if (i2 >= iMax) {
                lVarArr[i4] = next;
                i4--;
            }
            i2++;
        }
        if (i4 == -1) {
            return new SimpleSequence(Arrays.asList(lVarArr), (freemarker.template.h) null);
        }
        throw new _MiscTemplateException(this, "Range top index " + begining + " (0-based) is outside the sliced sequence of length " + i2 + ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public _TemplateModelException l0(int i, int i2) {
        return new _TemplateModelException(this.g, "Range end index ", Integer.valueOf(i2), " is out of bounds, as sliced sequence only has ", Integer.valueOf(i), " elements.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(du3 du3Var, int i) throws TemplateModelException {
        for (int i2 = 0; i2 < i; i2++) {
            if (!du3Var.hasNext()) {
                throw new _TemplateModelException(this.g, "Range start index ", Integer.valueOf(i), " is out of bounds, as the sliced sequence only has ", Integer.valueOf(i2), " elements.");
            }
            du3Var.next();
        }
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.h.K(environment);
        if (lVarK == null) {
            if (environment.z0()) {
                return null;
            }
            throw InvalidReferenceException.getInstance(this.h, environment);
        }
        freemarker.template.l lVarK2 = this.g.K(environment);
        if (lVarK2 == null) {
            if (environment.z0()) {
                lVarK2 = nu3.g0;
            } else {
                this.g.G(null, environment);
            }
        }
        freemarker.template.l lVar = lVarK2;
        if (lVar instanceof lu3) {
            return f0(lVarK, this.g.c0(lVar, environment).intValue(), environment);
        }
        if (lVar instanceof nu3) {
            return h0(lVarK, d5.q((nu3) lVar, this.g, environment), environment);
        }
        if (lVar instanceof RangeModel) {
            return g0(lVarK, (RangeModel) lVar, environment);
        }
        throw new UnexpectedTypeException(this.g, lVar, "number, range, or string", new Class[]{lu3.class, nu3.class, k7.class}, environment);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new a5(this.h.H(str, f5Var, aVar), this.g.H(str, f5Var, aVar));
    }

    @Override // freemarker.core.f5
    void J() {
        this.i = true;
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.f != null || (this.h.Y() && this.g.Y());
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.h.n() + "[" + this.g.n() + "]";
    }

    @Override // freemarker.core.z7
    String q() {
        return "...[...]";
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        return i == 0 ? h7.f21066c : h7.e;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        return i == 0 ? this.h : this.g;
    }
}
