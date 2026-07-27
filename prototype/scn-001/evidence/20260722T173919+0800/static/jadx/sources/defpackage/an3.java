package defpackage;

import freemarker.template.utility.UndeclaredThrowableException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
public class an3 implements y10, fs {
    private static final Method d = b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue f1319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f1320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1321c;

    private static final class a extends SoftReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f1322a;

        a(Object obj, Object obj2, ReferenceQueue referenceQueue) {
            super(obj2, referenceQueue);
            this.f1322a = obj;
        }

        Object a() {
            return this.f1322a;
        }
    }

    public an3() {
        this(new ConcurrentHashMap());
    }

    private static Method b() {
        try {
            return ConcurrentMap.class.getMethod("remove", Object.class, Object.class);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    private void c() {
        while (true) {
            a aVar = (a) this.f1319a.poll();
            if (aVar == null) {
                return;
            }
            Object objA = aVar.a();
            if (this.f1321c) {
                try {
                    d.invoke(this.f1320b, objA, aVar);
                } catch (IllegalAccessException e) {
                    throw new UndeclaredThrowableException(e);
                } catch (InvocationTargetException e2) {
                    throw new UndeclaredThrowableException(e2);
                }
            } else if (this.f1320b.get(objA) == aVar) {
                this.f1320b.remove(objA);
            }
        }
    }

    @Override // defpackage.y10
    public boolean a() {
        return this.f1321c;
    }

    @Override // defpackage.fs
    public void clear() {
        this.f1320b.clear();
        c();
    }

    @Override // defpackage.fs
    public Object get(Object obj) {
        c();
        Reference reference = (Reference) this.f1320b.get(obj);
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    @Override // defpackage.fs
    public void put(Object obj, Object obj2) {
        c();
        this.f1320b.put(obj, new a(obj, obj2, this.f1319a));
    }

    public an3(Map map) {
        this.f1319a = new ReferenceQueue();
        this.f1320b = map;
        this.f1321c = map instanceof ConcurrentMap;
    }
}
