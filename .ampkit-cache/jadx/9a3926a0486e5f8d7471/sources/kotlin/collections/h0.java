package kotlin.collections;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class h0 {
    public static final Set a(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        kotlin.jvm.internal.l.c(setSingleton, "singleton(element)");
        return setSingleton;
    }
}
