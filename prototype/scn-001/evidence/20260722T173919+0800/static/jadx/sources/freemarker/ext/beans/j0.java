package freemarker.ext.beans;

import defpackage.nl2;
import freemarker.core.BugException;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class j0 extends i0 {
    j0(boolean z) {
        super(z);
    }

    private Object l(Object[] objArr, List list, j jVar, f fVar) throws TemplateModelException {
        Class[] clsArrB = jVar.b();
        int length = clsArrB.length;
        int i = length - 1;
        Class<?> componentType = clsArrB[i].getComponentType();
        int length2 = objArr.length;
        if (objArr.length == length) {
            Object objL = fVar.L((freemarker.template.l) list.get(i), componentType);
            if (objL == nl2.f24598a) {
                return Integer.valueOf(i + 1);
            }
            Object objNewInstance = Array.newInstance(componentType, 1);
            Array.set(objNewInstance, 0, objL);
            objArr[i] = objNewInstance;
            return objArr;
        }
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        Object objNewInstance2 = Array.newInstance(componentType, length2 - i);
        for (int i2 = i; i2 < length2; i2++) {
            Object objL2 = fVar.L((freemarker.template.l) list.get(i2), componentType);
            if (objL2 == nl2.f24598a) {
                return Integer.valueOf(i2 + 1);
            }
            Array.set(objNewInstance2, i2 - i, objL2);
        }
        objArr2[i] = objNewInstance2;
        return objArr2;
    }

    private void m(int i, Class[] clsArr, int[] iArr) {
        Class[] clsArr2 = i()[i];
        if (clsArr2 == null) {
            return;
        }
        int length = clsArr2.length;
        int length2 = clsArr.length;
        int iMin = Math.min(length2, length);
        for (int i2 = 0; i2 < iMin; i2++) {
            clsArr2[i2] = d(clsArr2[i2], clsArr[i2]);
        }
        if (length > length2) {
            Class cls = clsArr[length2 - 1];
            while (length2 < length) {
                clsArr2[length2] = d(clsArr2[length2], cls);
                length2++;
            }
        }
        if (this.e) {
            j(i, iArr);
        }
    }

    @Override // freemarker.ext.beans.i0
    void b(Class[] clsArr, int[] iArr) {
        Class[] clsArr2;
        int length = clsArr.length;
        Class[][] clsArrI = i();
        int i = length - 1;
        int i2 = i;
        while (true) {
            if (i2 < 0) {
                break;
            }
            Class[] clsArr3 = clsArrI[i2];
            if (clsArr3 != null) {
                m(length, clsArr3, h(i2));
                break;
            }
            i2--;
        }
        int i3 = length + 1;
        if (i3 < clsArrI.length && (clsArr2 = clsArrI[i3]) != null) {
            m(length, clsArr2, h(i3));
        }
        while (i3 < clsArrI.length) {
            m(i3, clsArr, iArr);
            i3++;
        }
        if (length > 0) {
            m(i, clsArr, iArr);
        }
    }

    @Override // freemarker.ext.beans.i0
    z e(List list, f fVar) throws TemplateModelException {
        List list2 = list == null ? Collections.EMPTY_LIST : list;
        int size = list2.size();
        Class<?>[][] clsArrI = i();
        Object[] objArr = new Object[size];
        int iMin = Math.min(size + 1, clsArrI.length - 1);
        int[] iArrH = null;
        loop0: while (iMin >= 0) {
            Class<?>[] clsArr = clsArrI[iMin];
            if (clsArr != null) {
                iArrH = h(iMin);
                if (iArrH == i0.f) {
                    iArrH = null;
                }
                Iterator it = list2.iterator();
                int i = 0;
                while (i < size) {
                    int i2 = i < iMin ? i : iMin - 1;
                    Object objM = fVar.M((freemarker.template.l) it.next(), clsArr[i2], iArrH != null ? iArrH[i2] : 0);
                    if (objM == nl2.f24598a) {
                        break;
                    }
                    objArr[i] = objM;
                    i++;
                }
                break loop0;
            }
            if (iMin == 0) {
                return t.d;
            }
            iMin--;
        }
        y yVarF = f(objArr, true);
        if (!(yVarF instanceof j)) {
            return t.b((s) yVarF, objArr);
        }
        j jVar = (j) yVarF;
        Object objL = l(objArr, list2, jVar, fVar);
        if (!(objL instanceof Object[])) {
            return t.f(((Integer) objL).intValue());
        }
        Object[] objArr2 = (Object[]) objL;
        if (!this.e) {
            f.j(jVar.b(), objArr2);
        } else if (iArrH != null) {
            c(objArr2, jVar.b(), iArrH);
        }
        return new a0(jVar, objArr2);
    }

    @Override // freemarker.ext.beans.i0
    Class[] k(j jVar) {
        Class[] clsArr = (Class[]) jVar.b().clone();
        int length = clsArr.length - 1;
        Class<?> componentType = clsArr[length].getComponentType();
        if (componentType == null) {
            throw new BugException("Only varargs methods should be handled here");
        }
        clsArr[length] = componentType;
        return clsArr;
    }
}
