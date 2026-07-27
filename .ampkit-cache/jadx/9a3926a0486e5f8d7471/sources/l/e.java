package l;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f11578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11585h;

    public e(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f11580c = i6;
        this.f11578a = new LinkedHashMap(0, 0.75f, true);
    }

    private int e(Object obj, Object obj2) {
        int iF = f(obj, obj2);
        if (iF >= 0) {
            return iF;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }

    protected Object a(Object obj) {
        return null;
    }

    protected void b(boolean z5, Object obj, Object obj2, Object obj3) {
    }

    public final Object c(Object obj) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            Object obj2 = this.f11578a.get(obj);
            if (obj2 != null) {
                this.f11584g++;
                return obj2;
            }
            this.f11585h++;
            Object objA = a(obj);
            if (objA == null) {
                return null;
            }
            synchronized (this) {
                this.f11582e++;
                objPut = this.f11578a.put(obj, objA);
                if (objPut != null) {
                    this.f11578a.put(obj, objPut);
                } else {
                    this.f11579b += e(obj, objA);
                }
            }
            if (objPut != null) {
                b(false, obj, objA, objPut);
                return objPut;
            }
            g(this.f11580c);
            return objA;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f11581d++;
            this.f11579b += e(obj, obj2);
            objPut = this.f11578a.put(obj, obj2);
            if (objPut != null) {
                this.f11579b -= e(obj, objPut);
            }
        }
        if (objPut != null) {
            b(false, obj, objPut, obj2);
        }
        g(this.f11580c);
        return objPut;
    }

    protected int f(Object obj, Object obj2) {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(int i6) {
        Object key;
        Object value;
        while (true) {
            synchronized (this) {
                if (this.f11579b >= 0 && (!this.f11578a.isEmpty() || this.f11579b == 0)) {
                    if (this.f11579b <= i6 || this.f11578a.isEmpty()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) this.f11578a.entrySet().iterator().next();
                    key = entry.getKey();
                    value = entry.getValue();
                    this.f11578a.remove(key);
                    this.f11579b -= e(key, value);
                    this.f11583f++;
                } else {
                    break;
                }
            }
            b(true, key, value, null);
        }
    }

    public final synchronized String toString() {
        int i6;
        int i7;
        i6 = this.f11584g;
        i7 = this.f11585h + i6;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f11580c), Integer.valueOf(this.f11584g), Integer.valueOf(this.f11585h), Integer.valueOf(i7 != 0 ? (i6 * 100) / i7 : 0));
    }
}
