package defpackage;

import io.sentry.a;
import io.sentry.c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class jd1 {
    private static final Map<String, Class<?>> g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f23018a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f23019b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f23020c = null;
    private a d = null;
    private a e = null;
    private c0 f = null;

    static {
        HashMap map = new HashMap();
        g = map;
        map.put("boolean", Boolean.class);
        map.put("char", Character.class);
        map.put("byte", Byte.class);
        map.put("short", Short.class);
        map.put("int", Integer.class);
        map.put("long", Long.class);
        map.put("float", Float.class);
        map.put("double", Double.class);
    }

    private boolean j(Object obj, Class<?> cls) {
        Class<?> cls2 = g.get(cls.getCanonicalName());
        return obj != null && cls.isPrimitive() && cls2 != null && cls2.isInstance(obj);
    }

    public void a(List<a> list) {
        if (list != null) {
            this.f23019b.addAll(list);
        }
    }

    @ApiStatus.Internal
    public synchronized void b() {
        Iterator<Map.Entry<String, Object>> it = this.f23018a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Object> next = it.next();
            if (next.getKey() == null || !next.getKey().startsWith("sentry:")) {
                it.remove();
            }
        }
    }

    public synchronized Object c(String str) {
        return this.f23018a.get(str);
    }

    public synchronized <T> T d(String str, Class<T> cls) {
        T t = (T) this.f23018a.get(str);
        if (cls.isInstance(t)) {
            return t;
        }
        if (j(t, cls)) {
            return t;
        }
        return null;
    }

    public List<a> e() {
        return new ArrayList(this.f23019b);
    }

    public c0 f() {
        return this.f;
    }

    public a g() {
        return this.f23020c;
    }

    public a h() {
        return this.e;
    }

    public a i() {
        return this.d;
    }

    public synchronized void k(String str, Object obj) {
        this.f23018a.put(str, obj);
    }

    public void l(c0 c0Var) {
        this.f = c0Var;
    }

    public void m(a aVar) {
        this.f23020c = aVar;
    }

    public void n(a aVar) {
        this.e = aVar;
    }

    public void o(a aVar) {
        this.d = aVar;
    }
}
