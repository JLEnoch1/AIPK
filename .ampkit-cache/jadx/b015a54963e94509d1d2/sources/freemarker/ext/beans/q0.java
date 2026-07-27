package freemarker.ext.beans;

import defpackage.bj4;
import defpackage.gj4;
import defpackage.nl2;
import defpackage.zt3;
import freemarker.core._TemplateModelException;
import freemarker.core.j8;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import java.lang.reflect.Array;
import java.lang.reflect.Member;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Member f21261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class[] f21262b;

    protected q0(Member member, Class[] clsArr) {
        this.f21261a = member;
        this.f21262b = clsArr;
    }

    private TemplateModelException b(int i, freemarker.template.l lVar, Class cls) {
        j8 j8Var = new j8(z0.f(this.f21261a), " couldn't be called: Can't convert the ", new gj4(Integer.valueOf(i + 1)), " argument's value to the target Java type, ", ClassUtil.g(cls), ". The type of the actual value was: ", new bj4(lVar));
        if ((lVar instanceof zt3) && cls.isAssignableFrom(String.class)) {
            j8Var.h("A markup output value can be converted to markup string like value?markup_string. But consider if the Java method whose argument it will be can handle markup strings properly.");
        }
        return new _TemplateModelException(j8Var);
    }

    private TemplateModelException d(int i, Class cls) {
        return new _TemplateModelException(z0.f(this.f21261a), " couldn't be called: The value of the ", new gj4(Integer.valueOf(i + 1)), " argument was null, but the target Java parameter type (", ClassUtil.g(cls), ") is primitive and so can't store null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object[] h(List list, Class[] clsArr, boolean z, f fVar) throws TemplateModelException {
        Object objL;
        if (list == null) {
            return null;
        }
        int length = clsArr.length;
        int size = list.size();
        Object[] objArr = new Object[length];
        Iterator it = list.iterator();
        int i = z ? length - 1 : length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            Class cls = clsArr[i3];
            freemarker.template.l lVar = (freemarker.template.l) it.next();
            Object objL2 = fVar.L(lVar, cls);
            if (objL2 == nl2.f24598a) {
                throw b(i3, lVar, cls);
            }
            if (objL2 == null && cls.isPrimitive()) {
                throw d(i3, cls);
            }
            objArr[i3] = objL2;
            i3++;
        }
        if (z) {
            Class cls2 = clsArr[length - 1];
            Class<?> componentType = cls2.getComponentType();
            if (it.hasNext()) {
                freemarker.template.l lVar2 = (freemarker.template.l) it.next();
                int i4 = size - i3;
                if (i4 != 1 || (objL = fVar.L(lVar2, cls2)) == nl2.f24598a) {
                    Object objNewInstance = Array.newInstance(componentType, i4);
                    while (i2 < i4) {
                        freemarker.template.l lVar3 = (freemarker.template.l) (i2 == 0 ? lVar2 : it.next());
                        Object objL3 = fVar.L(lVar3, componentType);
                        if (objL3 == nl2.f24598a) {
                            throw b(i3 + i2, lVar3, componentType);
                        }
                        if (objL3 == null && componentType.isPrimitive()) {
                            throw d(i3 + i2, componentType);
                        }
                        Array.set(objNewInstance, i2, objL3);
                        i2++;
                    }
                    objArr[i3] = objNewInstance;
                } else {
                    objArr[i3] = objL;
                }
            } else {
                objArr[i3] = Array.newInstance(componentType, 0);
            }
        }
        return objArr;
    }

    protected Member e() {
        return this.f21261a;
    }

    Object[] g(List list, f fVar) throws TemplateModelException {
        List list2 = list == null ? Collections.EMPTY_LIST : list;
        boolean zH = z0.h(this.f21261a);
        int length = this.f21262b.length;
        if (zH) {
            int i = length - 1;
            if (i > list2.size()) {
                Object[] objArr = new Object[7];
                objArr[0] = z0.f(this.f21261a);
                objArr[1] = " takes at least ";
                objArr[2] = Integer.valueOf(i);
                objArr[3] = i != 1 ? " arguments" : " argument";
                objArr[4] = ", but ";
                objArr[5] = Integer.valueOf(list2.size());
                objArr[6] = " was given.";
                throw new _TemplateModelException(objArr);
            }
        } else if (length != list2.size()) {
            Object[] objArr2 = new Object[7];
            objArr2[0] = z0.f(this.f21261a);
            objArr2[1] = " takes ";
            objArr2[2] = Integer.valueOf(length);
            objArr2[3] = length != 1 ? " arguments" : " argument";
            objArr2[4] = ", but ";
            objArr2[5] = Integer.valueOf(list2.size());
            objArr2[6] = " was given.";
            throw new _TemplateModelException(objArr2);
        }
        return h(list2, this.f21262b, zH, fVar);
    }
}
