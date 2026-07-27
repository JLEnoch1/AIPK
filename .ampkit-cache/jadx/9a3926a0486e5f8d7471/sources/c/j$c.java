package c;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class j$c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator f3175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3176c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j$s f3177a;

    static {
        new ConcurrentHashMap(16, 0.75f, 2);
        f3175b = new Comparator() { // from class: c.j$d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((String) ((Map.Entry) obj2).getKey()).length() - ((String) ((Map.Entry) obj).getKey()).length();
            }
        };
    }

    j$c(j$s j_s) {
        this.f3177a = j_s;
    }
}
