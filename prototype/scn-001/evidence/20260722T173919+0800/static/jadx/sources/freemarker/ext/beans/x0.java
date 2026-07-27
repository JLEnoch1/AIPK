package freemarker.ext.beans;

import freemarker.core.BugException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class x0 {

    public interface a<BW extends f, BWC extends g> {
        BW a(BWC bwc);
    }

    private static <BWC extends g> BWC a(BWC bwc) {
        return (BWC) bwc.a(true);
    }

    public static String b(d dVar) {
        return dVar.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <BW extends f, BWC extends g> BW c(BWC bwc, Map<ClassLoader, Map<BWC, WeakReference<BW>>> map, ReferenceQueue<BW> referenceQueue, a<BW, BWC> aVar) {
        Map map2;
        Reference reference;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        synchronized (map) {
            map2 = (Map) map.get(contextClassLoader);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(contextClassLoader, map2);
                reference = null;
            } else {
                reference = (Reference) map2.get(bwc);
            }
        }
        BW bw = reference != null ? (BW) reference.get() : null;
        if (bw != null) {
            return bw;
        }
        g gVarA = a(bwc);
        BW bw2 = (BW) aVar.a(gVarA);
        if (!bw2.D()) {
            throw new BugException();
        }
        synchronized (map) {
            Reference reference2 = (Reference) map2.get(gVarA);
            f fVar = reference2 != null ? (f) reference2.get() : null;
            if (fVar == null) {
                map2.put(gVarA, new WeakReference(bw2, referenceQueue));
            } else {
                bw2 = (BW) fVar;
            }
        }
        e(map, referenceQueue);
        return bw2;
    }

    public static o d(g gVar) {
        return gVar.b();
    }

    private static <BW extends f, BWC extends g> void e(Map<ClassLoader, Map<BWC, WeakReference<BW>>> map, ReferenceQueue<BW> referenceQueue) {
        while (true) {
            Reference<? extends BW> referencePoll = referenceQueue.poll();
            if (referencePoll == null) {
                return;
            }
            synchronized (map) {
                Iterator<Map<BWC, WeakReference<BW>>> it = map.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Iterator<WeakReference<BW>> it2 = it.next().values().iterator();
                    while (it2.hasNext()) {
                        if (it2.next() == referencePoll) {
                            it2.remove();
                            break;
                        }
                    }
                }
            }
        }
    }
}
