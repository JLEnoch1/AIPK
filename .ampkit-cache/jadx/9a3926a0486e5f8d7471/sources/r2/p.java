package r2;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f13237c = new p(Collections.emptyMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f13239b;

    public p(Map map) {
        this.f13239b = Collections.unmodifiableMap(map);
    }

    private static void c(HashMap map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), g(entry.getValue()));
        }
    }

    private static Map d(Map map, o oVar) {
        HashMap map2 = new HashMap(map);
        i(map2, oVar.c());
        c(map2, oVar.b());
        return map2;
    }

    private static byte[] g(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(com.google.common.base.b.f5713c);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    private static boolean h(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) entry.getValue(), (byte[]) map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void i(HashMap map, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            map.remove(list.get(i6));
        }
    }

    @Override // r2.n
    public final String a(String str, String str2) {
        byte[] bArr = (byte[]) this.f13239b.get(str);
        return bArr != null ? new String(bArr, com.google.common.base.b.f5713c) : str2;
    }

    @Override // r2.n
    public final long b(String str, long j6) {
        byte[] bArr = (byte[]) this.f13239b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j6;
    }

    public p e(o oVar) {
        Map mapD = d(this.f13239b, oVar);
        return h(this.f13239b, mapD) ? this : new p(mapD);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        return h(this.f13239b, ((p) obj).f13239b);
    }

    public Set f() {
        return this.f13239b.entrySet();
    }

    public int hashCode() {
        if (this.f13238a == 0) {
            int iHashCode = 0;
            for (Map.Entry entry : this.f13239b.entrySet()) {
                iHashCode += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.f13238a = iHashCode;
        }
        return this.f13238a;
    }
}
