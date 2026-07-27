package freemarker.ext.beans;

import freemarker.core.BugException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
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
        To view partially-correct add '--show-bad-code' argument
    */
    int a(java.lang.Class<?>[] r22, java.lang.Class<?>[] r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.ext.beans.b.a(java.lang.Class[], java.lang.Class[], boolean):int");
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
