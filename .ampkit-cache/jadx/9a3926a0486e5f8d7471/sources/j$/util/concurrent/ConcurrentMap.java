package j$.util.concurrent;

import j$.util.Map;
import j$.util.function.BiConsumer;
import j$.util.function.BiFunction;
import j$.util.function.Function;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ConcurrentMap extends Map {

    /* JADX INFO: renamed from: j$.util.concurrent.ConcurrentMap$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Object $default$compute(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, BiFunction biFunction) {
            Object objP;
            biFunction.getClass();
            while (true) {
                Object objPutIfAbsent = concurrentMap.get(obj);
                do {
                    objP = biFunction.p(obj, objPutIfAbsent);
                    if (objP == null) {
                        if ((objPutIfAbsent == null && !concurrentMap.containsKey(obj)) || concurrentMap.remove(obj, objPutIfAbsent)) {
                            return null;
                        }
                    } else if (objPutIfAbsent == null) {
                        objPutIfAbsent = concurrentMap.putIfAbsent(obj, objP);
                    } else if (concurrentMap.replace(obj, objPutIfAbsent, objP)) {
                        return objP;
                    }
                } while (objPutIfAbsent != null);
                return objP;
            }
        }

        public static Object $default$computeIfAbsent(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Function function) {
            Object objA;
            function.getClass();
            Object objPutIfAbsent = concurrentMap.get(obj);
            return (objPutIfAbsent == null && (objA = function.a(obj)) != null && (objPutIfAbsent = concurrentMap.putIfAbsent(obj, objA)) == null) ? objA : objPutIfAbsent;
        }

        public static Object $default$computeIfPresent(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, BiFunction biFunction) {
            biFunction.getClass();
            while (true) {
                Object obj2 = concurrentMap.get(obj);
                if (obj2 == null) {
                    return obj2;
                }
                Object objP = biFunction.p(obj, obj2);
                if (objP != null) {
                    if (concurrentMap.replace(obj, obj2, objP)) {
                        return objP;
                    }
                } else if (concurrentMap.remove(obj, obj2)) {
                    return null;
                }
            }
        }

        public static void $default$forEach(java.util.concurrent.ConcurrentMap concurrentMap, BiConsumer biConsumer) {
            biConsumer.getClass();
            for (Map.Entry entry : concurrentMap.entrySet()) {
                try {
                    biConsumer.n(entry.getKey(), entry.getValue());
                } catch (IllegalStateException unused) {
                }
            }
        }

        public static Object $default$getOrDefault(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Object obj2) {
            Object obj3 = concurrentMap.get(obj);
            return obj3 != null ? obj3 : obj2;
        }

        public static Object $default$merge(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Object obj2, BiFunction biFunction) {
            biFunction.getClass();
            obj2.getClass();
            while (true) {
                Object objPutIfAbsent = concurrentMap.get(obj);
                while (objPutIfAbsent == null) {
                    objPutIfAbsent = concurrentMap.putIfAbsent(obj, obj2);
                    if (objPutIfAbsent == null) {
                        return obj2;
                    }
                }
                Object objP = biFunction.p(objPutIfAbsent, obj2);
                if (objP != null) {
                    if (concurrentMap.replace(obj, objPutIfAbsent, objP)) {
                        return objP;
                    }
                } else if (concurrentMap.remove(obj, objPutIfAbsent)) {
                    return null;
                }
            }
        }

        public static void $default$replaceAll(final java.util.concurrent.ConcurrentMap concurrentMap, final BiFunction biFunction) {
            biFunction.getClass();
            BiConsumer biConsumer = new BiConsumer() { // from class: j$.util.concurrent.t
                @Override // j$.util.function.BiConsumer
                public final void n(Object obj, Object obj2) {
                    do {
                        Object objP = biFunction.p(obj, obj2);
                        java.util.concurrent.ConcurrentMap concurrentMap2 = concurrentMap;
                        if (concurrentMap2.replace(obj, obj2, objP)) {
                            return;
                        } else {
                            obj2 = concurrentMap2.get(obj);
                        }
                    } while (obj2 != null);
                }
            };
            if (concurrentMap instanceof ConcurrentMap) {
                ((ConcurrentMap) concurrentMap).forEach(biConsumer);
            } else {
                $default$forEach(concurrentMap, biConsumer);
            }
        }
    }

    @Override // j$.util.Map
    Object compute(Object obj, BiFunction biFunction);

    @Override // j$.util.Map
    Object computeIfAbsent(Object obj, Function function);

    @Override // j$.util.Map
    Object computeIfPresent(Object obj, BiFunction biFunction);

    @Override // j$.util.Map
    void forEach(BiConsumer biConsumer);

    @Override // java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    Object getOrDefault(Object obj, Object obj2);

    @Override // j$.util.Map
    Object merge(Object obj, Object obj2, BiFunction biFunction);

    @Override // j$.util.Map
    void replaceAll(BiFunction biFunction);
}
