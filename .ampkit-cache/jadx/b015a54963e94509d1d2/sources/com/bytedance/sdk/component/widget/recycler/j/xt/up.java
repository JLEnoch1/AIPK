package com.bytedance.sdk.component.widget.recycler.j.xt;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up<K, V> {
    static Object[] cw;
    static Object[] j;
    static int r;
    static int xt;
    int[] up = xt.j;
    Object[] m = xt.cw;
    int ae = 0;

    private static int j(int[] iArr, int i, int i2) {
        try {
            return xt.j(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private void r(int i) {
        if (i == 8) {
            synchronized (j.class) {
                Object[] objArr = cw;
                if (objArr != null) {
                    this.m = objArr;
                    cw = (Object[]) objArr[0];
                    this.up = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    r--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (j.class) {
                Object[] objArr2 = j;
                if (objArr2 != null) {
                    this.m = objArr2;
                    j = (Object[]) objArr2[0];
                    this.up = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    xt--;
                    return;
                }
            }
        }
        this.up = new int[i];
        this.m = new Object[i << 1];
    }

    public void clear() {
        int i = this.ae;
        if (i > 0) {
            int[] iArr = this.up;
            Object[] objArr = this.m;
            this.up = xt.j;
            this.m = xt.cw;
            this.ae = 0;
            j(iArr, objArr, i);
        }
        if (this.ae > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return j(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return xt(obj) >= 0;
    }

    public V cw(int i) {
        Object[] objArr = this.m;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.ae;
        int i4 = 0;
        if (i3 <= 1) {
            j(this.up, objArr, i3);
            this.up = xt.j;
            this.m = xt.cw;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.up;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i6 = i + 1;
                    int i7 = i5 - i;
                    System.arraycopy(iArr, i6, iArr, i, i7);
                    Object[] objArr2 = this.m;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i2, i7 << 1);
                }
                Object[] objArr3 = this.m;
                int i8 = i5 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                r(i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i3 != this.ae) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.up, 0, i);
                    System.arraycopy(objArr, 0, this.m, 0, i2);
                }
                if (i < i5) {
                    int i9 = i + 1;
                    int i10 = i5 - i;
                    System.arraycopy(iArr, i9, this.up, i, i10);
                    System.arraycopy(objArr, i9 << 1, this.m, i2, i10 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 != this.ae) {
            throw new ConcurrentModificationException();
        }
        this.ae = i4;
        return v;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof up) {
            up upVar = (up) obj;
            if (size() != upVar.size()) {
                return false;
            }
            for (int i = 0; i < this.ae; i++) {
                try {
                    K kJ = j(i);
                    V vXt = xt(i);
                    Object obj2 = upVar.get(kJ);
                    if (vXt == null) {
                        if (obj2 != null || !upVar.containsKey(kJ)) {
                            return false;
                        }
                    } else if (!vXt.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.ae; i2++) {
            try {
                K kJ2 = j(i2);
                V vXt2 = xt(i2);
                Object obj3 = map.get(kJ2);
                if (vXt2 == null) {
                    if (obj3 != null || !map.containsKey(kJ2)) {
                        return false;
                    }
                } else if (!vXt2.equals(obj3)) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused2) {
                return false;
            }
        }
        return true;
    }

    public V get(Object obj) {
        int iJ = j(obj);
        if (iJ >= 0) {
            return (V) this.m[(iJ << 1) + 1];
        }
        return null;
    }

    public int hashCode() {
        int[] iArr = this.up;
        Object[] objArr = this.m;
        int i = this.ae;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.ae <= 0;
    }

    public V put(K k, V v) {
        int i;
        int iJ;
        int i2 = this.ae;
        if (k == null) {
            iJ = j();
            i = 0;
        } else {
            int iHashCode = k.hashCode();
            i = iHashCode;
            iJ = j(k, iHashCode);
        }
        if (iJ >= 0) {
            int i3 = (iJ << 1) + 1;
            Object[] objArr = this.m;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = ~iJ;
        int[] iArr = this.up;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            Object[] objArr2 = this.m;
            r(i5);
            if (i2 != this.ae) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.up;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.m, 0, objArr2.length);
            }
            j(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.up;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.m;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.ae - i4) << 1);
        }
        int i7 = this.ae;
        if (i2 == i7) {
            int[] iArr4 = this.up;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.m;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.ae = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V remove(Object obj) {
        int iJ = j(obj);
        if (iJ >= 0) {
            return cw(iJ);
        }
        return null;
    }

    public int size() {
        return this.ae;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.ae * 28);
        sb.append('{');
        for (int i = 0; i < this.ae; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K kJ = j(i);
            if (kJ != this) {
                sb.append(kJ);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vXt = xt(i);
            if (vXt != this) {
                sb.append(vXt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    int xt(Object obj) {
        int i = this.ae * 2;
        Object[] objArr = this.m;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    int j(Object obj, int i) {
        int i2 = this.ae;
        if (i2 == 0) {
            return -1;
        }
        int iJ = j(this.up, i2, i);
        if (iJ < 0 || obj.equals(this.m[iJ << 1])) {
            return iJ;
        }
        int i3 = iJ + 1;
        while (i3 < i2 && this.up[i3] == i) {
            if (obj.equals(this.m[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iJ - 1; i4 >= 0 && this.up[i4] == i; i4--) {
            if (obj.equals(this.m[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public V xt(int i) {
        return (V) this.m[(i << 1) + 1];
    }

    int j() {
        int i = this.ae;
        if (i == 0) {
            return -1;
        }
        int iJ = j(this.up, i, 0);
        if (iJ < 0 || this.m[iJ << 1] == null) {
            return iJ;
        }
        int i2 = iJ + 1;
        while (i2 < i && this.up[i2] == 0) {
            if (this.m[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iJ - 1; i3 >= 0 && this.up[i3] == 0; i3--) {
            if (this.m[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private static void j(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (j.class) {
                if (r < 10) {
                    objArr[0] = cw;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    cw = objArr;
                    r++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (j.class) {
                if (xt < 10) {
                    objArr[0] = j;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    j = objArr;
                    xt++;
                }
            }
        }
    }

    public int j(Object obj) {
        return obj == null ? j() : j(obj, obj.hashCode());
    }

    public K j(int i) {
        return (K) this.m[i << 1];
    }
}
