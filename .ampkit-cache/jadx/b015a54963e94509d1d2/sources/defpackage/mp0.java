package defpackage;

import androidx.annotation.GuardedBy;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
class mp0 implements qq3, o23 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    private final Map<Class<?>, ConcurrentHashMap<op0<Object>, Executor>> f24291a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    private Queue<jp0<?>> f24292b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f24293c;

    mp0(Executor executor) {
        this.f24293c = executor;
    }

    private synchronized Set<Map.Entry<op0<Object>, Executor>> b(jp0<?> jp0Var) {
        ConcurrentHashMap<op0<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.f24291a.get(jp0Var.getType());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    void a() {
        Queue<jp0<?>> queue;
        synchronized (this) {
            queue = this.f24292b;
            if (queue != null) {
                this.f24292b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            Iterator<jp0<?>> it = queue.iterator();
            while (it.hasNext()) {
                d(it.next());
            }
        }
    }

    public void d(jp0<?> jp0Var) {
        oz2.b(jp0Var);
        synchronized (this) {
            Queue<jp0<?>> queue = this.f24292b;
            if (queue != null) {
                queue.add(jp0Var);
                return;
            }
            for (Map.Entry<op0<Object>, Executor> entry : b(jp0Var)) {
                entry.getValue().execute(lp0.a(entry, jp0Var));
            }
        }
    }
}
