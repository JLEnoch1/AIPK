package defpackage;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class n91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j43 f24523a;

    public n91(j43 j43Var) {
        this.f24523a = j43Var;
    }

    private void b(vl vlVar, Map<DecodeHintType, ?> map, List<g83> list, int i, int i2, int i3) {
        boolean z;
        float f;
        float f2;
        int i4;
        int i5;
        int i6;
        int i7;
        if (i3 > 4) {
            return;
        }
        try {
            g83 g83VarA = this.f24523a.a(vlVar, map);
            Iterator<g83> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().g().equals(g83VarA.g())) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (!z) {
                list.add(c(g83VarA, i, i2));
            }
            q83[] q83VarArrF = g83VarA.f();
            if (q83VarArrF == null || q83VarArrF.length == 0) {
                return;
            }
            int iE = vlVar.e();
            int iD = vlVar.d();
            float f3 = iE;
            float f4 = iD;
            float f5 = 0.0f;
            float f6 = 0.0f;
            for (q83 q83Var : q83VarArrF) {
                if (q83Var != null) {
                    float fC = q83Var.c();
                    float fD = q83Var.d();
                    if (fC < f3) {
                        f3 = fC;
                    }
                    if (fD < f4) {
                        f4 = fD;
                    }
                    if (fC > f5) {
                        f5 = fC;
                    }
                    if (fD > f6) {
                        f6 = fD;
                    }
                }
            }
            if (f3 > 100.0f) {
                f = f5;
                f2 = f4;
                i4 = iD;
                i5 = iE;
                b(vlVar.a(0, 0, (int) f3, iD), map, list, i, i2, i3 + 1);
            } else {
                f = f5;
                f2 = f4;
                i4 = iD;
                i5 = iE;
            }
            if (f2 > 100.0f) {
                int i8 = (int) f2;
                i6 = i5;
                b(vlVar.a(0, 0, i6, i8), map, list, i, i2, i3 + 1);
            } else {
                i6 = i5;
            }
            float f7 = f;
            if (f7 < i6 - 100) {
                int i9 = (int) f7;
                i7 = i4;
                b(vlVar.a(i9, 0, i6 - i9, i7), map, list, i + i9, i2, i3 + 1);
            } else {
                i7 = i4;
            }
            if (f6 < i7 - 100) {
                int i10 = (int) f6;
                b(vlVar.a(0, i10, i6, i7 - i10), map, list, i, i2 + i10, i3 + 1);
            }
        } catch (ReaderException unused) {
        }
    }

    private static g83 c(g83 g83Var, int i, int i2) {
        q83[] q83VarArrF = g83Var.f();
        if (q83VarArrF == null) {
            return g83Var;
        }
        q83[] q83VarArr = new q83[q83VarArrF.length];
        for (int i3 = 0; i3 < q83VarArrF.length; i3++) {
            q83 q83Var = q83VarArrF[i3];
            if (q83Var != null) {
                q83VarArr[i3] = new q83(q83Var.c() + i, q83Var.d() + i2);
            }
        }
        g83 g83Var2 = new g83(g83Var.g(), g83Var.d(), g83Var.c(), q83VarArr, g83Var.b(), g83Var.h());
        g83Var2.i(g83Var.e());
        return g83Var2;
    }

    public g83[] a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        b(vlVar, map, arrayList, 0, 0, 0);
        if (arrayList.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (g83[]) arrayList.toArray(new g83[arrayList.size()]);
    }
}
