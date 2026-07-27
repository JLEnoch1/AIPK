package defpackage;

import android.annotation.TargetApi;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public class xy4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ValueSet f27907c = b(0).k();
    public static final Bridge d;
    public static final Function<SparseArray<Object>, Object> e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<Object> f27908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ValueSet f27909b;

    private static final class b implements ValueSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<Object> f27910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ValueSet f27911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f27912c;

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public <T> T[] arrayValue(int i, Class<T> cls) {
            Object obj = this.f27910a.get(i);
            if (obj == null) {
                ValueSet valueSet = this.f27911b;
                if (valueSet != null) {
                    return (T[]) valueSet.arrayValue(i, cls);
                }
                return null;
            }
            Class<?> cls2 = obj.getClass();
            if (cls2.isArray() && cls.isAssignableFrom(cls2.getComponentType())) {
                return (T[]) ((Object[]) obj);
            }
            return null;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public boolean booleanValue(int i) {
            return booleanValue(i, false);
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public boolean containsKey(int i) {
            ValueSet valueSet;
            int iIndexOfKey = this.f27910a.indexOfKey(i);
            return (iIndexOfKey >= 0 || (valueSet = this.f27911b) == null) ? iIndexOfKey >= 0 : valueSet.containsKey(i);
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public double doubleValue(int i) {
            ValueSet valueSet;
            Object obj = this.f27910a.get(i);
            if (obj == null && (valueSet = this.f27911b) != null) {
                return valueSet.doubleValue(i);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            if (obj instanceof Double) {
                return ((Double) obj).doubleValue();
            }
            return 0.0d;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public float floatValue(int i) {
            return floatValue(i, 0.0f);
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public int intValue(int i) {
            return intValue(i, 0);
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public boolean isEmpty() {
            return size() <= 0;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public Set<Integer> keys() {
            int size = this.f27910a.size();
            HashSet hashSet = new HashSet();
            for (int i = 0; i < size; i++) {
                hashSet.add(Integer.valueOf(this.f27910a.keyAt(i)));
            }
            ValueSet valueSet = this.f27911b;
            if (valueSet != null) {
                hashSet.addAll(valueSet.keys());
            }
            this.f27912c = hashSet.size();
            return hashSet;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public long longValue(int i) {
            return longValue(i, 0L);
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public <T> T objectValue(int i, Class<T> cls) {
            Supplier supplier = (T) this.f27910a.get(i);
            if (supplier == null) {
                ValueSet valueSet = this.f27911b;
                if (valueSet != null) {
                    return (T) valueSet.objectValue(i, cls);
                }
                return null;
            }
            if (supplier instanceof Supplier) {
                supplier = (T) supplier.get();
            }
            if (cls.isInstance(supplier)) {
                return (T) supplier;
            }
            return null;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public void remove(int i) {
            this.f27910a.remove(i);
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public int size() {
            if (this.f27912c < 0) {
                keys();
            }
            return this.f27912c;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public SparseArray<Object> sparseArray() {
            SparseArray<Object> sparseArray;
            SparseArray<Object> sparseArray2 = new SparseArray<>();
            ValueSet valueSet = this.f27911b;
            if (valueSet != null && (sparseArray = valueSet.sparseArray()) != null && sparseArray.size() > 0) {
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
            SparseArray<Object> sparseArray3 = this.f27910a;
            if (sparseArray3 != null && sparseArray3.size() > 0) {
                for (int i2 = 0; i2 < this.f27910a.size(); i2++) {
                    sparseArray2.put(this.f27910a.keyAt(i2), this.f27910a.valueAt(i2));
                }
            }
            return sparseArray2;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public String stringValue(int i) {
            return stringValue(i, null);
        }

        private b(SparseArray<Object> sparseArray, ValueSet valueSet) {
            this.f27912c = -1;
            this.f27910a = sparseArray;
            this.f27911b = valueSet;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public boolean booleanValue(int i, boolean z) {
            ValueSet valueSet;
            Object obj = this.f27910a.get(i);
            if (obj == null && (valueSet = this.f27911b) != null) {
                return valueSet.booleanValue(i, z);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public float floatValue(int i, float f) {
            ValueSet valueSet;
            Object obj = this.f27910a.get(i);
            if (obj == null && (valueSet = this.f27911b) != null) {
                return valueSet.floatValue(i, f);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Float ? ((Float) obj).floatValue() : f;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public int intValue(int i, int i2) {
            ValueSet valueSet;
            Object obj = this.f27910a.get(i);
            if (obj == null && (valueSet = this.f27911b) != null) {
                return valueSet.intValue(i, i2);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Integer ? ((Integer) obj).intValue() : i2;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public long longValue(int i, long j) {
            ValueSet valueSet;
            Object obj = this.f27910a.get(i);
            if (obj == null && (valueSet = this.f27911b) != null) {
                return valueSet.longValue(i, j);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Long ? ((Long) obj).longValue() : j;
        }

        @Override // com.bykv.vk.openvk.api.proto.ValueSet
        public String stringValue(int i, String str) {
            ValueSet valueSet;
            Object obj = this.f27910a.get(i);
            if (obj == null && (valueSet = this.f27911b) != null) {
                return valueSet.stringValue(i, str);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof String ? obj.toString() : str;
        }
    }

    private static final class c implements Bridge {
        private c() {
        }

        @Override // com.bykv.vk.openvk.api.proto.Caller
        public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return (T) Boolean.FALSE;
            }
            if (cls == Integer.TYPE || cls == Integer.class) {
                return (T) 0;
            }
            if (cls == Long.TYPE || cls == Long.class) {
                return (T) 0L;
            }
            if (cls == Double.TYPE || cls == Double.class) {
                return (T) Double.valueOf(0.0d);
            }
            if (cls == Float.TYPE || cls == Float.class) {
                return (T) Float.valueOf(0.0f);
            }
            return null;
        }

        @Override // com.bykv.vk.openvk.api.proto.Bridge
        public ValueSet values() {
            return xy4.f27907c;
        }
    }

    @TargetApi(24)
    private static final class d<T, R> implements Function<T, R> {
        private d() {
        }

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
    }

    static {
        d = new c();
        e = new d();
    }

    private xy4(SparseArray<Object> sparseArray) {
        this.f27908a = sparseArray == null ? new SparseArray<>() : sparseArray;
    }

    public static final xy4 a() {
        return new xy4(new SparseArray());
    }

    public static final xy4 b(int i) {
        return new xy4(new SparseArray(i));
    }

    public static final xy4 j(SparseArray<Object> sparseArray) {
        return new xy4(sparseArray);
    }

    public xy4 c(int i, double d2) {
        this.f27908a.put(i, Double.valueOf(d2));
        return this;
    }

    public xy4 d(int i, float f) {
        this.f27908a.put(i, Float.valueOf(f));
        return this;
    }

    public xy4 e(int i, int i2) {
        this.f27908a.put(i, Integer.valueOf(i2));
        return this;
    }

    public xy4 f(int i, long j) {
        this.f27908a.put(i, Long.valueOf(j));
        return this;
    }

    public xy4 g(int i, Object obj) {
        this.f27908a.put(i, obj);
        return this;
    }

    public xy4 h(int i, String str) {
        this.f27908a.put(i, str);
        return this;
    }

    public xy4 i(int i, boolean z) {
        this.f27908a.put(i, Boolean.valueOf(z));
        return this;
    }

    public ValueSet k() {
        return new b(this.f27908a, this.f27909b);
    }
}
