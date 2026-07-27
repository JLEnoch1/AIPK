package defpackage;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class de0 implements r30 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final de0 f20115c = new de0(Collections.emptyMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, byte[]> f20117b;

    public de0() {
        this(Collections.emptyMap());
    }

    private static void b(HashMap<String, byte[]> map, Map<String, Object> map2) {
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            map.put(entry.getKey(), f(entry.getValue()));
        }
    }

    private static Map<String, byte[]> c(Map<String, byte[]> map, s30 s30Var) {
        HashMap map2 = new HashMap(map);
        h(map2, s30Var.c());
        b(map2, s30Var.b());
        return map2;
    }

    private static byte[] f(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(iw.f22876c);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    private static boolean g(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void h(HashMap<String, byte[]> map, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            map.remove(list.get(i));
        }
    }

    @Override // defpackage.r30
    public final long a(String str, long j) {
        byte[] bArr = this.f20117b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j;
    }

    public de0 d(s30 s30Var) {
        Map<String, byte[]> mapC = c(this.f20117b, s30Var);
        return g(this.f20117b, mapC) ? this : new de0(mapC);
    }

    public Set<Map.Entry<String, byte[]>> e() {
        return this.f20117b.entrySet();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || de0.class != obj.getClass()) {
            return false;
        }
        return g(this.f20117b, ((de0) obj).f20117b);
    }

    @Override // defpackage.r30
    @Nullable
    public final String get(String str, @Nullable String str2) {
        byte[] bArr = this.f20117b.get(str);
        return bArr != null ? new String(bArr, iw.f22876c) : str2;
    }

    public int hashCode() {
        if (this.f20116a == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.f20117b.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f20116a = iHashCode;
        }
        return this.f20116a;
    }

    public de0(Map<String, byte[]> map) {
        this.f20117b = Collections.unmodifiableMap(map);
    }
}
