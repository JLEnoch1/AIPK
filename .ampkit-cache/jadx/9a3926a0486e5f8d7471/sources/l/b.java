package l;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Collection, Set {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f11559e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object[] f11560f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Object[] f11561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f11562h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Object[] f11563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f11564l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f11565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f11566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f11568d;

    class a extends f {
        a() {
        }

        @Override // l.f
        protected void a() {
            b.this.clear();
        }

        @Override // l.f
        protected Object b(int i6, int i7) {
            return b.this.f11566b[i6];
        }

        @Override // l.f
        protected Map c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // l.f
        protected int d() {
            return b.this.f11567c;
        }

        @Override // l.f
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // l.f
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // l.f
        protected void g(Object obj, Object obj2) {
            b.this.add(obj);
        }

        @Override // l.f
        protected void h(int i6) {
            b.this.g(i6);
        }

        @Override // l.f
        protected Object i(int i6, Object obj) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    private void a(int i6) {
        if (i6 == 8) {
            synchronized (b.class) {
                Object[] objArr = f11563k;
                if (objArr != null) {
                    this.f11566b = objArr;
                    f11563k = (Object[]) objArr[0];
                    this.f11565a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f11564l--;
                    return;
                }
            }
        } else if (i6 == 4) {
            synchronized (b.class) {
                Object[] objArr2 = f11561g;
                if (objArr2 != null) {
                    this.f11566b = objArr2;
                    f11561g = (Object[]) objArr2[0];
                    this.f11565a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f11562h--;
                    return;
                }
            }
        }
        this.f11565a = new int[i6];
        this.f11566b = new Object[i6];
    }

    private static void c(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (f11564l < 10) {
                    objArr[0] = f11563k;
                    objArr[1] = iArr;
                    for (int i7 = i6 - 1; i7 >= 2; i7--) {
                        objArr[i7] = null;
                    }
                    f11563k = objArr;
                    f11564l++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                if (f11562h < 10) {
                    objArr[0] = f11561g;
                    objArr[1] = iArr;
                    for (int i8 = i6 - 1; i8 >= 2; i8--) {
                        objArr[i8] = null;
                    }
                    f11561g = objArr;
                    f11562h++;
                }
            }
        }
    }

    private f d() {
        if (this.f11568d == null) {
            this.f11568d = new a();
        }
        return this.f11568d;
    }

    private int e(Object obj, int i6) {
        int i7 = this.f11567c;
        if (i7 == 0) {
            return -1;
        }
        int iA = c.a(this.f11565a, i7, i6);
        if (iA < 0 || obj.equals(this.f11566b[iA])) {
            return iA;
        }
        int i8 = iA + 1;
        while (i8 < i7 && this.f11565a[i8] == i6) {
            if (obj.equals(this.f11566b[i8])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = iA - 1; i9 >= 0 && this.f11565a[i9] == i6; i9--) {
            if (obj.equals(this.f11566b[i9])) {
                return i9;
            }
        }
        return ~i8;
    }

    private int f() {
        int i6 = this.f11567c;
        if (i6 == 0) {
            return -1;
        }
        int iA = c.a(this.f11565a, i6, 0);
        if (iA < 0 || this.f11566b[iA] == null) {
            return iA;
        }
        int i7 = iA + 1;
        while (i7 < i6 && this.f11565a[i7] == 0) {
            if (this.f11566b[i7] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iA - 1; i8 >= 0 && this.f11565a[i8] == 0; i8--) {
            if (this.f11566b[i8] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i6;
        int iE;
        if (obj == null) {
            iE = f();
            i6 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i6 = iHashCode;
            iE = e(obj, iHashCode);
        }
        if (iE >= 0) {
            return false;
        }
        int i7 = ~iE;
        int i8 = this.f11567c;
        int[] iArr = this.f11565a;
        if (i8 >= iArr.length) {
            int i9 = 8;
            if (i8 >= 8) {
                i9 = (i8 >> 1) + i8;
            } else if (i8 < 4) {
                i9 = 4;
            }
            Object[] objArr = this.f11566b;
            a(i9);
            int[] iArr2 = this.f11565a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f11566b, 0, objArr.length);
            }
            c(iArr, objArr, this.f11567c);
        }
        int i10 = this.f11567c;
        if (i7 < i10) {
            int[] iArr3 = this.f11565a;
            int i11 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i11, i10 - i7);
            Object[] objArr2 = this.f11566b;
            System.arraycopy(objArr2, i7, objArr2, i11, this.f11567c - i7);
        }
        this.f11565a[i7] = i6;
        this.f11566b[i7] = obj;
        this.f11567c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        b(this.f11567c + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public void b(int i6) {
        int[] iArr = this.f11565a;
        if (iArr.length < i6) {
            Object[] objArr = this.f11566b;
            a(i6);
            int i7 = this.f11567c;
            if (i7 > 0) {
                System.arraycopy(iArr, 0, this.f11565a, 0, i7);
                System.arraycopy(objArr, 0, this.f11566b, 0, this.f11567c);
            }
            c(iArr, objArr, this.f11567c);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i6 = this.f11567c;
        if (i6 != 0) {
            c(this.f11565a, this.f11566b, i6);
            this.f11565a = f11559e;
            this.f11566b = f11560f;
            this.f11567c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f11567c; i6++) {
                try {
                    if (!set.contains(h(i6))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public Object g(int i6) {
        Object[] objArr = this.f11566b;
        Object obj = objArr[i6];
        int i7 = this.f11567c;
        if (i7 <= 1) {
            c(this.f11565a, objArr, i7);
            this.f11565a = f11559e;
            this.f11566b = f11560f;
            this.f11567c = 0;
        } else {
            int[] iArr = this.f11565a;
            if (iArr.length <= 8 || i7 >= iArr.length / 3) {
                int i8 = i7 - 1;
                this.f11567c = i8;
                if (i6 < i8) {
                    int i9 = i6 + 1;
                    System.arraycopy(iArr, i9, iArr, i6, i8 - i6);
                    Object[] objArr2 = this.f11566b;
                    System.arraycopy(objArr2, i9, objArr2, i6, this.f11567c - i6);
                }
                this.f11566b[this.f11567c] = null;
            } else {
                a(i7 > 8 ? i7 + (i7 >> 1) : 8);
                this.f11567c--;
                if (i6 > 0) {
                    System.arraycopy(iArr, 0, this.f11565a, 0, i6);
                    System.arraycopy(objArr, 0, this.f11566b, 0, i6);
                }
                int i10 = this.f11567c;
                if (i6 < i10) {
                    int i11 = i6 + 1;
                    System.arraycopy(iArr, i11, this.f11565a, i6, i10 - i6);
                    System.arraycopy(objArr, i11, this.f11566b, i6, this.f11567c - i6);
                }
            }
        }
        return obj;
    }

    public Object h(int i6) {
        return this.f11566b[i6];
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f11565a;
        int i6 = this.f11567c;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += iArr[i8];
        }
        return i7;
    }

    public int indexOf(Object obj) {
        return obj == null ? f() : e(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f11567c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return d().m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        g(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        boolean z5 = false;
        for (int i6 = this.f11567c - 1; i6 >= 0; i6--) {
            if (!collection.contains(this.f11566b[i6])) {
                g(i6);
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f11567c;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i6 = this.f11567c;
        Object[] objArr = new Object[i6];
        System.arraycopy(this.f11566b, 0, objArr, 0, i6);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11567c * 14);
        sb.append('{');
        for (int i6 = 0; i6 < this.f11567c; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object objH = h(i6);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public b(int i6) {
        if (i6 == 0) {
            this.f11565a = f11559e;
            this.f11566b = f11560f;
        } else {
            a(i6);
        }
        this.f11567c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f11567c) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f11567c);
        }
        System.arraycopy(this.f11566b, 0, objArr, 0, this.f11567c);
        int length = objArr.length;
        int i6 = this.f11567c;
        if (length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
