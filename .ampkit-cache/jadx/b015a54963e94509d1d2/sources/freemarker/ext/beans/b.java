package freemarker.ext.beans;

import freemarker.core.BugException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?>[] f21206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21207b;

    private static class a {
        private a() {
        }
    }

    /* JADX INFO: renamed from: freemarker.ext.beans.b$b, reason: collision with other inner class name */
    private static final class C0675b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l0 f21208a;

        C0675b(l0 l0Var) {
            this.f21208a = l0Var;
        }

        private void h(f fVar, Object[] objArr) throws TemplateModelException {
            Class[] clsArrB = this.f21208a.b();
            int length = clsArrB.length;
            for (int i = 0; i < length; i++) {
                Class cls = clsArrB[i];
                Object obj = objArr[i];
                if (obj != null) {
                    if (cls.isArray() && (obj instanceof List)) {
                        objArr[i] = fVar.E((List) obj, cls, null);
                    }
                    if (obj.getClass().isArray() && cls.isAssignableFrom(List.class)) {
                        objArr[i] = fVar.g(obj);
                    }
                    if (obj instanceof k) {
                        if (cls == Character.class || cls == Character.TYPE || (!cls.isAssignableFrom(String.class) && cls.isAssignableFrom(Character.class))) {
                            objArr[i] = Character.valueOf(((k) obj).a());
                        } else {
                            objArr[i] = ((k) obj).b();
                        }
                    }
                }
            }
        }

        @Override // freemarker.ext.beans.j
        String a() {
            return this.f21208a.a();
        }

        @Override // freemarker.ext.beans.j
        Class<?>[] b() {
            return this.f21208a.b();
        }

        @Override // freemarker.ext.beans.j
        Object c(f fVar, Object[] objArr) throws IllegalAccessException, TemplateModelException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            h(fVar, objArr);
            return this.f21208a.c(fVar, objArr);
        }

        @Override // freemarker.ext.beans.j
        freemarker.template.l d(f fVar, Object obj, Object[] objArr) throws IllegalAccessException, TemplateModelException, InvocationTargetException {
            h(fVar, objArr);
            return this.f21208a.d(fVar, obj, objArr);
        }

        @Override // freemarker.ext.beans.j
        boolean e() {
            return this.f21208a.e();
        }

        @Override // freemarker.ext.beans.j
        boolean f() {
            return this.f21208a.f();
        }

        @Override // freemarker.ext.beans.j
        boolean g() {
            return this.f21208a.g();
        }
    }

    b(Object[] objArr, boolean z) {
        int length = objArr.length;
        Class<?>[] clsArr = new Class[length];
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? z ? a.class : Object.class : obj.getClass();
        }
        this.f21206a = clsArr;
        this.f21207b = z;
    }

    private int b(Class<?> cls, Class<?> cls2) {
        Class<?> clsN = cls.isPrimitive() ? ClassUtil.n(cls) : cls;
        Class<?> clsN2 = cls2.isPrimitive() ? ClassUtil.n(cls2) : cls2;
        if (clsN == clsN2) {
            return clsN != cls ? clsN2 != cls2 ? 0 : 1 : clsN2 != cls2 ? -1 : 0;
        }
        if (clsN2.isAssignableFrom(clsN)) {
            return 2;
        }
        if (clsN.isAssignableFrom(clsN2)) {
            return -2;
        }
        if (clsN == Character.class && clsN2.isAssignableFrom(String.class)) {
            return 2;
        }
        return (clsN2 == Character.class && clsN.isAssignableFrom(String.class)) ? -2 : 0;
    }

    private static Class<?> e(Class<?>[] clsArr, int i, int i2, boolean z) {
        int i3;
        return (!z || i2 < (i3 = i + (-1))) ? clsArr[i2] : clsArr[i3].getComponentType();
    }

    private int f(l0 l0Var, boolean z) {
        Class[] clsArrB = l0Var.b();
        int length = this.f21206a.length;
        int length2 = clsArrB.length - (z ? 1 : 0);
        if (z) {
            if (length < length2) {
                return 2;
            }
        } else if (length != length2) {
            return 2;
        }
        int i = 0;
        for (int i2 = 0; i2 < length2; i2++) {
            int iG = g(clsArrB[i2], this.f21206a[i2]);
            if (iG == 2) {
                return 2;
            }
            if (i < iG) {
                i = iG;
            }
        }
        if (z) {
            Class<?> componentType = clsArrB[length2].getComponentType();
            while (length2 < length) {
                int iG2 = g(componentType, this.f21206a[length2]);
                if (iG2 == 2) {
                    return 2;
                }
                if (i < iG2) {
                    i = iG2;
                }
                length2++;
            }
        }
        return i;
    }

    private int g(Class<?> cls, Class<?> cls2) {
        Class<?> clsN;
        if (cls.isAssignableFrom(cls2) && cls2 != k.class) {
            return 0;
        }
        if (this.f21207b) {
            if (cls.isPrimitive()) {
                if (cls2 == a.class) {
                    return 2;
                }
                clsN = ClassUtil.n(cls);
                if (cls2 == clsN) {
                    return 0;
                }
            } else {
                if (cls2 == a.class) {
                    return 0;
                }
                clsN = cls;
            }
            if (Number.class.isAssignableFrom(cls2) && Number.class.isAssignableFrom(clsN)) {
                return OverloadedNumberUtil.c(cls2, clsN) == Integer.MAX_VALUE ? 2 : 0;
            }
            if (cls.isArray()) {
                return List.class.isAssignableFrom(cls2) ? 1 : 2;
            }
            if (cls2.isArray() && cls.isAssignableFrom(List.class)) {
                return 1;
            }
            return (cls2 == k.class && (cls.isAssignableFrom(String.class) || cls.isAssignableFrom(Character.class) || cls == Character.TYPE)) ? 1 : 2;
        }
        if (cls.isPrimitive()) {
            if (cls == Boolean.TYPE) {
                return cls2 == Boolean.class ? 0 : 2;
            }
            if (cls == Double.TYPE && (cls2 == Double.class || cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (cls == Integer.TYPE && (cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (cls == Long.TYPE && (cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (cls == Float.TYPE && (cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (cls == Character.TYPE) {
                return cls2 == Character.class ? 0 : 2;
            }
            if (cls == Byte.TYPE && cls2 == Byte.class) {
                return 0;
            }
            if (cls == Short.TYPE && (cls2 == Short.class || cls2 == Byte.class)) {
                return 0;
            }
            if (BigDecimal.class.isAssignableFrom(cls2) && ClassUtil.l(cls)) {
                return 0;
            }
        }
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0112  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    int a(Class<?>[] clsArr, Class<?>[] clsArr2, boolean z) {
        int iB;
        int i;
        int i2;
        int iC;
        int i3;
        int iC2;
        int i4;
        Class<?>[] clsArr3 = clsArr;
        Class<?>[] clsArr4 = clsArr2;
        boolean z2 = z;
        int length = this.f21206a.length;
        int length2 = clsArr3.length;
        int length3 = clsArr4.length;
        if (!this.f21207b) {
            ?? r5 = 0;
            int i5 = 0;
            boolean z3 = false;
            int i6 = 0;
            while (i5 < length2) {
                Class<?> clsE = e(clsArr3, length2, i5, z2);
                Class<?> clsE2 = e(clsArr4, length3, i5, z2);
                if (clsE != clsE2) {
                    z3 = z3 || z0.g(clsE, clsE2, r5, r5) != 0;
                    i6 = (i6 == 0 && z0.g(clsE2, clsE, r5, r5) == 0) ? 0 : 1;
                }
                i5++;
                r5 = 0;
            }
            return z3 ? 1 ^ i6 : i6 != 0 ? -1 : 0;
        }
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i7 < length) {
            int i17 = length;
            Class<?> clsE3 = e(clsArr3, length2, i7, z2);
            Class<?> clsE4 = e(clsArr4, length3, i7, z2);
            if (clsE3 == clsE4) {
                i = length2;
                i2 = length3;
            } else {
                Class<?> cls = this.f21206a[i7];
                i = length2;
                boolean zIsAssignableFrom = Number.class.isAssignableFrom(cls);
                i2 = length3;
                if (zIsAssignableFrom && ClassUtil.l(clsE3)) {
                    iC = OverloadedNumberUtil.c(cls, clsE3.isPrimitive() ? ClassUtil.n(clsE3) : clsE3);
                } else {
                    iC = Integer.MAX_VALUE;
                }
                if (zIsAssignableFrom && ClassUtil.l(clsE4)) {
                    iC2 = OverloadedNumberUtil.c(cls, clsE4.isPrimitive() ? ClassUtil.n(clsE4) : clsE4);
                    i3 = Integer.MAX_VALUE;
                } else {
                    i3 = Integer.MAX_VALUE;
                    iC2 = Integer.MAX_VALUE;
                }
                if (iC != i3) {
                    if (iC2 != Integer.MAX_VALUE) {
                        if (iC == iC2) {
                            i4 = (clsE3.isPrimitive() ? 1 : 0) - (clsE4.isPrimitive() ? 1 : 0);
                            if (i4 == 1) {
                                i8++;
                            } else if (i4 == -1) {
                                i10++;
                            }
                        } else if (iC < iC2) {
                            if (iC < 40000 && iC2 > 40000) {
                                i13++;
                            }
                            i4 = 1;
                        } else {
                            if (iC2 < 40000 && iC > 40000) {
                                i14++;
                            }
                            i4 = -1;
                        }
                    }
                    i15++;
                    i4 = 1;
                } else if (iC2 == i3) {
                    int i18 = 2;
                    if (List.class.isAssignableFrom(cls) && (clsE3.isArray() || clsE4.isArray())) {
                        if (!clsE3.isArray()) {
                            if (!Collection.class.isAssignableFrom(clsE3)) {
                                i10++;
                            }
                            i13++;
                            i4 = 1;
                        } else if (clsE4.isArray()) {
                            int iB2 = b(clsE3.getComponentType(), clsE4.getComponentType());
                            if (iB2 > 0) {
                                i14++;
                            } else if (iB2 < 0) {
                                i13++;
                                i18 = 1;
                            } else {
                                i18 = 0;
                            }
                            i4 = i18;
                        } else {
                            if (Collection.class.isAssignableFrom(clsE4)) {
                                i14++;
                            }
                            i8++;
                            i4 = 1;
                        }
                        i4 = 2;
                    } else if (!cls.isArray() || (!List.class.isAssignableFrom(clsE3) && !List.class.isAssignableFrom(clsE4))) {
                        int iB3 = b(clsE3, clsE4);
                        if (iB3 > 0) {
                            if (iB3 > 1) {
                                i15++;
                            } else {
                                i8++;
                            }
                            i4 = 1;
                        } else if (iB3 < 0) {
                            if (iB3 < -1) {
                                i9++;
                            } else {
                                i10++;
                            }
                            i4 = -1;
                        }
                    } else if (!List.class.isAssignableFrom(clsE3)) {
                        i11++;
                        i4 = 1;
                    } else if (!List.class.isAssignableFrom(clsE4)) {
                        i12++;
                        i4 = 2;
                    }
                }
                if (i16 != 0 && i4 != 0) {
                    i16 = i4;
                }
                i7++;
                clsArr3 = clsArr;
                clsArr4 = clsArr2;
                z2 = z;
                length = i17;
                length2 = i;
                length3 = i2;
            }
            i4 = 0;
            if (i16 != 0) {
            }
            i7++;
            clsArr3 = clsArr;
            clsArr4 = clsArr2;
            z2 = z;
            length = i17;
            length2 = i;
            length3 = i2;
        }
        int i19 = length;
        int i20 = length2;
        int i21 = length3;
        if (i11 != i12) {
            return i11 - i12;
        }
        if (i13 != i14) {
            return i13 - i14;
        }
        if (i15 != i9) {
            return i15 - i9;
        }
        if (i8 != i10) {
            return i8 - i10;
        }
        if (i16 != 0) {
            return i16;
        }
        if (!z) {
            return 0;
        }
        if (i20 != i21) {
            return i20 - i21;
        }
        if (i19 != i20 - 1) {
            return 0;
        }
        Class<?> clsE5 = e(clsArr, i20, i19, true);
        Class<?> clsE6 = e(clsArr2, i21, i19, true);
        return (ClassUtil.l(clsE5) && ClassUtil.l(clsE6) && (iB = OverloadedNumberUtil.b(clsE5, clsE6)) != 0) ? iB : b(clsE5, clsE6);
    }

    LinkedList<j> c(List<l0> list, boolean z) {
        LinkedList<j> linkedList = new LinkedList<>();
        for (l0 l0Var : list) {
            int iF = f(l0Var, z);
            if (iF != 2) {
                if (iF == 0) {
                    linkedList.add(l0Var);
                } else {
                    if (iF != 1) {
                        throw new BugException();
                    }
                    linkedList.add(new C0675b(l0Var));
                }
            }
        }
        return linkedList;
    }

    y d(List<l0> list, boolean z) {
        LinkedList<j> linkedListC = c(list, z);
        if (linkedListC.isEmpty()) {
            return s.f21264a;
        }
        if (linkedListC.size() == 1) {
            return linkedListC.getFirst();
        }
        LinkedList linkedList = new LinkedList();
        for (j jVar : linkedListC) {
            Iterator it = linkedList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                int iA = a(jVar.b(), ((j) it.next()).b(), z);
                if (iA > 0) {
                    it.remove();
                } else if (iA < 0) {
                    z2 = true;
                }
            }
            if (!z2) {
                linkedList.addLast(jVar);
            }
        }
        return linkedList.size() > 1 ? s.f21265b : (y) linkedList.getFirst();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (bVar.f21206a.length != this.f21206a.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Class<?>[] clsArr = this.f21206a;
            if (i >= clsArr.length) {
                return true;
            }
            if (bVar.f21206a[i] != clsArr[i]) {
                return false;
            }
            i++;
        }
    }

    public int hashCode() {
        int i = 0;
        int iHashCode = 0;
        while (true) {
            Class<?>[] clsArr = this.f21206a;
            if (i >= clsArr.length) {
                return iHashCode;
            }
            iHashCode ^= clsArr[i].hashCode();
            i++;
        }
    }
}
