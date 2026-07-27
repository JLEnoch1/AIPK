package defpackage;

import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public final class d12 implements kl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deque<Map.Entry<String, Object>> f19996a;

    public d12(Map<String, Object> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f19996a = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, map));
    }

    private <T> T D() throws IOException {
        try {
            return (T) E(null, null);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    private <T> T E(mf1 mf1Var, xq1<T> xq1Var) throws Exception {
        Map.Entry<String, Object> entryPeekLast = this.f19996a.peekLast();
        if (entryPeekLast == null) {
            return null;
        }
        T t = (T) entryPeekLast.getValue();
        if (xq1Var != null && mf1Var != null) {
            return xq1Var.a(this, mf1Var);
        }
        this.f19996a.removeLast();
        return t;
    }

    public void A() throws IOException {
        if (D() == null) {
            return;
        }
        throw new IOException("Expected null but was " + peek());
    }

    @Override // defpackage.kl2
    public TimeZone B0(mf1 mf1Var) throws IOException {
        String strF0 = f0();
        if (strF0 != null) {
            return TimeZone.getTimeZone(strF0);
        }
        return null;
    }

    @Override // defpackage.kl2
    public Date E0(mf1 mf1Var) throws IOException {
        return jl2.a(f0(), mf1Var);
    }

    @Override // defpackage.kl2
    public Integer W() throws IOException {
        Object objD = D();
        if (objD instanceof Number) {
            return Integer.valueOf(((Number) objD).intValue());
        }
        return null;
    }

    @Override // defpackage.kl2
    public <T> T X(mf1 mf1Var, xq1<T> xq1Var) throws Exception {
        return (T) E(mf1Var, xq1Var);
    }

    @Override // defpackage.kl2
    public Long Y() throws IOException {
        Object objD = D();
        if (objD instanceof Number) {
            return Long.valueOf(((Number) objD).longValue());
        }
        return null;
    }

    @Override // defpackage.kl2
    public void a0(mf1 mf1Var, Map<String, Object> map, String str) {
        try {
            map.put(str, x0());
        } catch (Exception e) {
            mf1Var.a(SentryLevel.ERROR, e, "Error deserializing unknown key: %s", str);
        }
    }

    @Override // defpackage.kl2
    public void beginObject() throws IOException {
        Map.Entry<String, Object> entryRemoveLast = this.f19996a.removeLast();
        if (entryRemoveLast == null) {
            throw new IOException("No more entries");
        }
        Object value = entryRemoveLast.getValue();
        if (!(value instanceof Map)) {
            throw new IOException("Current token is not an object");
        }
        this.f19996a.addLast(new AbstractMap.SimpleEntry(null, JsonToken.END_OBJECT));
        Iterator it = ((Map) value).entrySet().iterator();
        while (it.hasNext()) {
            this.f19996a.addLast((Map.Entry) it.next());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f19996a.clear();
    }

    @Override // defpackage.kl2
    public float e0() throws IOException {
        Object objD = D();
        if (objD instanceof Number) {
            return ((Number) objD).floatValue();
        }
        throw new IOException("Expected float");
    }

    @Override // defpackage.kl2
    public void endObject() throws IOException {
        if (this.f19996a.size() > 1) {
            this.f19996a.removeLast();
        }
    }

    @Override // defpackage.kl2
    public String f0() throws IOException {
        return (String) D();
    }

    public void h() throws IOException {
        Map.Entry<String, Object> entryRemoveLast = this.f19996a.removeLast();
        if (entryRemoveLast == null) {
            throw new IOException("No more entries");
        }
        Object value = entryRemoveLast.getValue();
        if (!(value instanceof List)) {
            throw new IOException("Current token is not an object");
        }
        this.f19996a.addLast(new AbstractMap.SimpleEntry(null, JsonToken.END_ARRAY));
        List list = (List) value;
        for (int size = list.size() - 1; size >= 0; size--) {
            this.f19996a.addLast(new AbstractMap.SimpleEntry(null, list.get(size)));
        }
    }

    @Override // defpackage.kl2
    public <T> List<T> j0(mf1 mf1Var, xq1<T> xq1Var) throws IOException {
        if (peek() == JsonToken.NULL) {
            A();
            return null;
        }
        try {
            h();
            ArrayList arrayList = new ArrayList();
            if (w()) {
                do {
                    try {
                        arrayList.add(xq1Var.a(this, mf1Var));
                    } catch (Exception e) {
                        mf1Var.b(SentryLevel.WARNING, "Failed to deserialize object in list.", e);
                    }
                } while (peek() == JsonToken.BEGIN_OBJECT);
            }
            q();
            return arrayList;
        } catch (Exception e2) {
            throw new IOException(e2);
        }
    }

    @Override // defpackage.kl2
    public double nextDouble() throws IOException {
        Object objD = D();
        if (objD instanceof Number) {
            return ((Number) objD).doubleValue();
        }
        throw new IOException("Expected double");
    }

    @Override // defpackage.kl2
    public int nextInt() throws IOException {
        Object objD = D();
        if (objD instanceof Number) {
            return ((Number) objD).intValue();
        }
        throw new IOException("Expected int");
    }

    @Override // defpackage.kl2
    public long nextLong() throws IOException {
        Object objD = D();
        if (objD instanceof Number) {
            return ((Number) objD).longValue();
        }
        throw new IOException("Expected long");
    }

    @Override // defpackage.kl2
    public String nextName() throws IOException {
        Map.Entry<String, Object> entryPeekLast = this.f19996a.peekLast();
        if (entryPeekLast != null && entryPeekLast.getKey() != null) {
            return entryPeekLast.getKey();
        }
        throw new IOException("Expected a name but was " + peek());
    }

    @Override // defpackage.kl2
    public String nextString() throws IOException {
        String str = (String) D();
        if (str != null) {
            return str;
        }
        throw new IOException("Expected string");
    }

    @Override // defpackage.kl2
    public JsonToken peek() throws IOException {
        if (this.f19996a.isEmpty()) {
            return JsonToken.END_DOCUMENT;
        }
        Map.Entry<String, Object> entryPeekLast = this.f19996a.peekLast();
        if (entryPeekLast == null) {
            return JsonToken.END_DOCUMENT;
        }
        if (entryPeekLast.getKey() != null) {
            return JsonToken.NAME;
        }
        Object value = entryPeekLast.getValue();
        return value instanceof Map ? JsonToken.BEGIN_OBJECT : value instanceof List ? JsonToken.BEGIN_ARRAY : value instanceof String ? JsonToken.STRING : value instanceof Number ? JsonToken.NUMBER : value instanceof Boolean ? JsonToken.BOOLEAN : value instanceof JsonToken ? (JsonToken) value : JsonToken.END_DOCUMENT;
    }

    public void q() throws IOException {
        if (this.f19996a.size() > 1) {
            this.f19996a.removeLast();
        }
    }

    @Override // defpackage.kl2
    public <T> Map<String, List<T>> r0(mf1 mf1Var, xq1<T> xq1Var) throws IOException {
        if (peek() == JsonToken.NULL) {
            A();
            return null;
        }
        HashMap map = new HashMap();
        try {
            beginObject();
            if (w()) {
                while (true) {
                    String strNextName = nextName();
                    List<T> listJ0 = j0(mf1Var, xq1Var);
                    if (listJ0 != null) {
                        map.put(strNextName, listJ0);
                    }
                    if (peek() != JsonToken.BEGIN_OBJECT && peek() != JsonToken.NAME) {
                        break;
                    }
                }
            }
            endObject();
            return map;
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.kl2
    public Float s0() throws IOException {
        Object objD = D();
        if (objD instanceof Number) {
            return Float.valueOf(((Number) objD).floatValue());
        }
        return null;
    }

    @Override // defpackage.kl2
    public void setLenient(boolean z) {
    }

    @Override // defpackage.kl2
    public void skipValue() throws IOException {
    }

    @Override // defpackage.kl2
    public Double v() throws IOException {
        Object objD = D();
        if (objD instanceof Number) {
            return Double.valueOf(((Number) objD).doubleValue());
        }
        return null;
    }

    public boolean w() throws IOException {
        return !this.f19996a.isEmpty();
    }

    @Override // defpackage.kl2
    public <T> Map<String, T> w0(mf1 mf1Var, xq1<T> xq1Var) throws IOException {
        if (peek() == JsonToken.NULL) {
            A();
            return null;
        }
        try {
            beginObject();
            HashMap map = new HashMap();
            if (w()) {
                while (true) {
                    try {
                        map.put(nextName(), xq1Var.a(this, mf1Var));
                    } catch (Exception e) {
                        mf1Var.b(SentryLevel.WARNING, "Failed to deserialize object in map.", e);
                    }
                    if (peek() != JsonToken.BEGIN_OBJECT && peek() != JsonToken.NAME) {
                        break;
                    }
                }
            }
            endObject();
            return map;
        } catch (Exception e2) {
            throw new IOException(e2);
        }
    }

    @Override // defpackage.kl2
    public Object x0() throws IOException {
        return D();
    }

    @Override // defpackage.kl2
    public Boolean y() throws IOException {
        return (Boolean) D();
    }
}
