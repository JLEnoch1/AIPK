package defpackage;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.i.xt.j;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public class o95 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PluginValueSet f24767c = b(0).k();
    public static final Function<SparseArray<Object>, Object> d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<Object> f24768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PluginValueSet f24769b;

    private static final class b<T, R> implements Function<T, R> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.Function
        public R apply(T t) {
            if (!(t instanceof SparseArray)) {
                return null;
            }
            Class cls = (Class) ((SparseArray) t).get(-99999985);
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return (R) Boolean.FALSE;
            }
            if (cls == Integer.TYPE || cls == Integer.class) {
                return (R) 0;
            }
            if (cls == Long.TYPE || cls == Long.class) {
                return (R) 0L;
            }
            if (cls == Double.TYPE || cls == Double.class) {
                return (R) Double.valueOf(0.0d);
            }
            if (cls == Float.TYPE || cls == Float.class) {
                return (R) Float.valueOf(0.0f);
            }
            return null;
        }

        private b() {
        }
    }

    private static final class c implements PluginValueSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<Object> f24770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PluginValueSet f24771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24772c;

        private boolean a() {
            return ua5.a().c() >= 6803 && ua5.a().c() < 7000;
        }

        private boolean b(Object obj) {
            return a() ? (!(obj instanceof Supplier) || (obj instanceof Function) || (obj instanceof ValueSet)) ? false : true : (obj instanceof Supplier) && !(obj instanceof Function);
        }

        private boolean c() {
            if (this.f24770a instanceof j) {
                return true;
            }
            PluginValueSet pluginValueSet = this.f24771b;
            return pluginValueSet != null && (pluginValueSet.sparseArray() instanceof j);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public <T> T[] arrayValue(int i, Class<T> cls) {
            Object obj = this.f24770a.get(i);
            if (obj == null) {
                PluginValueSet pluginValueSet = this.f24771b;
                if (pluginValueSet != null) {
                    return (T[]) pluginValueSet.arrayValue(i, cls);
                }
                return null;
            }
            Class<?> cls2 = obj.getClass();
            if (cls2.isArray() && cls.isAssignableFrom(cls2.getComponentType())) {
                return (T[]) ((Object[]) obj);
            }
            return null;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public boolean booleanValue(int i) {
            return booleanValue(i, false);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public boolean containsKey(int i) {
            PluginValueSet pluginValueSet;
            int iIndexOfKey = this.f24770a.indexOfKey(i);
            return (iIndexOfKey >= 0 || (pluginValueSet = this.f24771b) == null) ? iIndexOfKey >= 0 : pluginValueSet.containsKey(i);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public double doubleValue(int i) {
            PluginValueSet pluginValueSet;
            Object obj = this.f24770a.get(i);
            if (obj == null && (pluginValueSet = this.f24771b) != null) {
                return pluginValueSet.doubleValue(i);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            if (obj instanceof Double) {
                return ((Double) obj).doubleValue();
            }
            return 0.0d;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public float floatValue(int i) {
            return floatValue(i, 0.0f);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public int intValue(int i) {
            return intValue(i, 0);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public boolean isEmpty() {
            return size() <= 0;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public Set<Integer> keys() {
            int size = this.f24770a.size();
            HashSet hashSet = new HashSet();
            for (int i = 0; i < size; i++) {
                hashSet.add(Integer.valueOf(this.f24770a.keyAt(i)));
            }
            PluginValueSet pluginValueSet = this.f24771b;
            if (pluginValueSet != null) {
                hashSet.addAll(pluginValueSet.keys());
            }
            this.f24772c = hashSet.size();
            return hashSet;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public long longValue(int i) {
            return longValue(i, 0L);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public <T> T objectValue(int i, Class<T> cls) {
            Supplier supplier = (T) this.f24770a.get(i);
            if (supplier == null) {
                PluginValueSet pluginValueSet = this.f24771b;
                if (pluginValueSet != null) {
                    return (T) pluginValueSet.objectValue(i, cls);
                }
                return null;
            }
            if (b(supplier)) {
                supplier = (T) supplier.get();
            }
            if (cls.isInstance(supplier)) {
                return (T) supplier;
            }
            return null;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public void remove(int i) {
            this.f24770a.remove(i);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public int size() {
            if (this.f24772c < 0) {
                keys();
            }
            return this.f24772c;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public SparseArray<Object> sparseArray() {
            SparseArray<Object> sparseArray;
            if (ua5.a().c() < 6803 && c()) {
                return new j(this);
            }
            SparseArray<Object> sparseArray2 = new SparseArray<>();
            PluginValueSet pluginValueSet = this.f24771b;
            if (pluginValueSet != null && (sparseArray = pluginValueSet.sparseArray()) != null && sparseArray.size() > 0) {
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
            SparseArray<Object> sparseArray3 = this.f24770a;
            if (sparseArray3 != null && sparseArray3.size() > 0) {
                for (int i2 = 0; i2 < this.f24770a.size(); i2++) {
                    sparseArray2.put(this.f24770a.keyAt(i2), this.f24770a.valueAt(i2));
                }
            }
            return sparseArray2;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public String stringValue(int i) {
            return stringValue(i, null);
        }

        private c(SparseArray<Object> sparseArray, PluginValueSet pluginValueSet) {
            this.f24772c = -1;
            this.f24770a = sparseArray;
            this.f24771b = pluginValueSet;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public boolean booleanValue(int i, boolean z) {
            PluginValueSet pluginValueSet;
            Object obj = this.f24770a.get(i);
            if (obj == null && (pluginValueSet = this.f24771b) != null) {
                return pluginValueSet.booleanValue(i, z);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public float floatValue(int i, float f) {
            PluginValueSet pluginValueSet;
            Object obj = this.f24770a.get(i);
            if (obj == null && (pluginValueSet = this.f24771b) != null) {
                return pluginValueSet.floatValue(i, f);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Float ? ((Float) obj).floatValue() : f;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public int intValue(int i, int i2) {
            PluginValueSet pluginValueSet;
            Object obj = this.f24770a.get(i);
            if (obj == null && (pluginValueSet = this.f24771b) != null) {
                return pluginValueSet.intValue(i, i2);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Integer ? ((Integer) obj).intValue() : i2;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public long longValue(int i, long j) {
            PluginValueSet pluginValueSet;
            Object obj = this.f24770a.get(i);
            if (obj == null && (pluginValueSet = this.f24771b) != null) {
                return pluginValueSet.longValue(i, j);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Long ? ((Long) obj).longValue() : j;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public String stringValue(int i, String str) {
            PluginValueSet pluginValueSet;
            Object obj = this.f24770a.get(i);
            if (obj == null && (pluginValueSet = this.f24771b) != null) {
                return pluginValueSet.stringValue(i, str);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof String ? obj.toString() : str;
        }
    }

    private o95(SparseArray<Object> sparseArray, PluginValueSet pluginValueSet) {
        this.f24768a = sparseArray;
        this.f24769b = pluginValueSet;
    }

    public static final o95 a() {
        return new o95(new SparseArray());
    }

    public static final o95 b(int i) {
        return new o95(new SparseArray(i));
    }

    public static final o95 i(SparseArray<Object> sparseArray) {
        return new o95(sparseArray);
    }

    public static final o95 j(PluginValueSet pluginValueSet) {
        return new o95(new SparseArray(), pluginValueSet);
    }

    public o95 c(int i, double d2) {
        this.f24768a.put(i, Double.valueOf(d2));
        return this;
    }

    public o95 d(int i, float f) {
        this.f24768a.put(i, Float.valueOf(f));
        return this;
    }

    public o95 e(int i, int i2) {
        this.f24768a.put(i, Integer.valueOf(i2));
        return this;
    }

    public o95 f(int i, Object obj) {
        this.f24768a.put(i, obj);
        return this;
    }

    public o95 g(int i, String str) {
        this.f24768a.put(i, str);
        return this;
    }

    public o95 h(int i, boolean z) {
        this.f24768a.put(i, Boolean.valueOf(z));
        return this;
    }

    public PluginValueSet k() {
        return new c(this.f24768a, this.f24769b);
    }

    private o95(SparseArray<Object> sparseArray) {
        this.f24768a = sparseArray == null ? new SparseArray<>() : sparseArray;
    }
}
