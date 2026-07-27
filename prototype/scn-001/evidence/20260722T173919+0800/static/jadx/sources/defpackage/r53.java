package defpackage;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class r53 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f25810a = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f25811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g23 f25812b;

        public <RemoteT extends q53> a(@NonNull Class<RemoteT> cls, @NonNull g23<Object> g23Var) {
            this.f25811a = cls;
            this.f25812b = g23Var;
        }

        final g23 a() {
            return this.f25812b;
        }

        final Class b() {
            return this.f25811a;
        }
    }

    public r53(@NonNull Set<a> set) {
        for (a aVar : set) {
            this.f25810a.put(aVar.b(), aVar.a());
        }
    }
}
