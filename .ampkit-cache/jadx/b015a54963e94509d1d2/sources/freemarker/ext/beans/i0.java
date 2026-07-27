package freemarker.ext.beans;

import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import freemarker.template.utility.NullArgumentException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
abstract class i0 {
    static final int[] f;
    private static final int[][] g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class[][] f21232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[][] f21233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f21234c = new ConcurrentHashMap(6, 0.75f, 1);
    private final List d = new LinkedList();
    protected final boolean e;

    static {
        int[] iArr = new int[0];
        f = iArr;
        g = new int[][]{iArr};
    }

    i0(boolean z) {
        this.e = z;
    }

    void a(l0 l0Var) {
        this.d.add(l0Var);
        Class[] clsArrK = k(l0Var);
        int length = clsArrK.length;
        Class[][] clsArr = this.f21232a;
        if (clsArr == null) {
            Class[][] clsArr2 = new Class[length + 1][];
            this.f21232a = clsArr2;
            clsArr2[length] = (Class[]) clsArrK.clone();
        } else if (clsArr.length <= length) {
            Class[][] clsArr3 = new Class[length + 1][];
            System.arraycopy(clsArr, 0, clsArr3, 0, clsArr.length);
            this.f21232a = clsArr3;
            clsArr3[length] = (Class[]) clsArrK.clone();
        } else {
            Class[] clsArr4 = clsArr[length];
            if (clsArr4 == null) {
                clsArr[length] = (Class[]) clsArrK.clone();
            } else {
                for (int i = 0; i < clsArrK.length; i++) {
                    clsArr4[i] = d(clsArr4[i], clsArrK[i]);
                }
            }
        }
        int[] iArr = f;
        if (this.e) {
            for (int i2 = 0; i2 < length; i2++) {
                int iA = v0.a(clsArrK[i2]);
                if (iA != 0) {
                    if (iArr == f) {
                        iArr = new int[length];
                    }
                    iArr[i2] = iA;
                }
            }
            j(length, iArr);
        }
        if (!this.e) {
            clsArrK = this.f21232a[length];
        }
        b(clsArrK, iArr);
    }

    abstract void b(Class[] clsArr, int[] iArr);

    protected void c(Object[] objArr, Class[] clsArr, int[] iArr) {
        int length = clsArr.length;
        int length2 = objArr.length;
        int i = 0;
        while (i < length2) {
            int i2 = i < length ? i : length - 1;
            if ((iArr[i2] & 1) != 0) {
                Object obj = objArr[i];
                if (obj instanceof Number) {
                    Number numberM = f.m((Number) obj, clsArr[i2], this.e);
                    if (numberM != null) {
                        objArr[i] = numberM;
                    }
                }
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0104, code lost:
    
        if (r8.size() > 1) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Class d(Class cls, Class cls2) {
        boolean z;
        boolean z2;
        if (cls == cls2) {
            return cls;
        }
        if (this.e) {
            if (cls.isPrimitive()) {
                cls = ClassUtil.n(cls);
                z = true;
            } else {
                z = false;
            }
            if (cls2.isPrimitive()) {
                cls2 = ClassUtil.n(cls2);
                z2 = true;
            } else {
                z2 = false;
            }
            if (cls == cls2) {
                return cls;
            }
            if (Number.class.isAssignableFrom(cls) && Number.class.isAssignableFrom(cls2)) {
                return Number.class;
            }
            if (z || z2) {
                return Object.class;
            }
        } else if (cls2.isPrimitive()) {
            if (cls2 == Byte.TYPE) {
                cls2 = Byte.class;
            } else if (cls2 == Short.TYPE) {
                cls2 = Short.class;
            } else if (cls2 == Character.TYPE) {
                cls2 = Character.class;
            } else if (cls2 == Integer.TYPE) {
                cls2 = Integer.class;
            } else if (cls2 == Float.TYPE) {
                cls2 = Float.class;
            } else if (cls2 == Long.TYPE) {
                cls2 = Long.class;
            } else if (cls2 == Double.TYPE) {
                cls2 = Double.class;
            }
        }
        Set<Class> setB = z0.b(cls, cls2);
        setB.retainAll(z0.b(cls2, cls));
        if (setB.isEmpty()) {
            return Object.class;
        }
        ArrayList arrayList = new ArrayList();
        for (Class cls3 : setB) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList.add(cls3);
                    break;
                }
                Class cls4 = (Class) it.next();
                if (z0.g(cls4, cls3, false, 0) != 0) {
                    break;
                }
                if (z0.g(cls3, cls4, false, 0) != 0) {
                    it.remove();
                }
            }
        }
        if (arrayList.size() > 1) {
            if (this.e) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Class cls5 = (Class) it2.next();
                    if (!cls5.isInterface()) {
                        if (cls5 != Object.class) {
                            return cls5;
                        }
                        it2.remove();
                    }
                }
                arrayList.remove(Cloneable.class);
                if (arrayList.size() > 1) {
                    arrayList.remove(Serializable.class);
                    if (arrayList.size() > 1) {
                        arrayList.remove(Comparable.class);
                    }
                }
            }
            return Object.class;
        }
        return (Class) arrayList.get(0);
    }

    abstract z e(List list, f fVar) throws TemplateModelException;

    final y f(Object[] objArr, boolean z) {
        b bVar = new b(objArr, this.e);
        y yVarD = (y) this.f21234c.get(bVar);
        if (yVarD == null) {
            synchronized (this.f21234c) {
                yVarD = (y) this.f21234c.get(bVar);
                if (yVarD == null) {
                    yVarD = bVar.d(this.d, z);
                    this.f21234c.put(bVar, yVarD);
                }
            }
        }
        return yVarD;
    }

    Iterator g() {
        return this.d.iterator();
    }

    protected final int[] h(int i) {
        int[][] iArr = this.f21233b;
        if (iArr == null || iArr.length <= i) {
            return null;
        }
        return iArr[i];
    }

    Class[][] i() {
        return this.f21232a;
    }

    protected final void j(int i, int[] iArr) {
        int i2;
        NullArgumentException.check("srcTypesFlagsByParamIdx", iArr);
        int i3 = 0;
        if (i == 0) {
            int[][] iArr2 = this.f21233b;
            if (iArr2 == null) {
                this.f21233b = g;
                return;
            } else {
                if (iArr2 != g) {
                    iArr2[0] = f;
                    return;
                }
                return;
            }
        }
        int[][] iArr3 = this.f21233b;
        if (iArr3 == null) {
            this.f21233b = new int[i + 1][];
        } else if (iArr3.length <= i) {
            int[][] iArr4 = new int[i + 1][];
            System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            this.f21233b = iArr4;
        }
        int[][] iArr5 = this.f21233b;
        int[] iArr6 = iArr5[i];
        if (iArr6 == null) {
            int[] iArr7 = f;
            if (iArr != iArr7) {
                int length = iArr.length;
                int[] iArr8 = new int[i];
                while (i3 < i) {
                    iArr8[i3] = iArr[i3 < length ? i3 : length - 1];
                    i3++;
                }
                iArr7 = iArr8;
            }
            this.f21233b[i] = iArr7;
            return;
        }
        if (iArr == iArr6) {
            return;
        }
        if (iArr6 == f && i > 0) {
            iArr6 = new int[i];
            iArr5[i] = iArr6;
        }
        int i4 = 0;
        while (i4 < i) {
            if (iArr != f) {
                int length2 = iArr.length;
                i2 = iArr[i4 < length2 ? i4 : length2 - 1];
            } else {
                i2 = 0;
            }
            int i5 = iArr6[i4];
            if (i5 != i2) {
                int i6 = i2 | i5;
                if ((i6 & 2044) != 0) {
                    i6 |= 1;
                }
                iArr6[i4] = i6;
            }
            i4++;
        }
    }

    abstract Class[] k(j jVar);
}
