package freemarker.template;

import freemarker.ext.beans.x0;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c extends d {
    private static final Map<ClassLoader, Map<d, WeakReference<b>>> l = new WeakHashMap();
    private static final ReferenceQueue<b> m = new ReferenceQueue<>();

    private static class a implements x0.a<b, d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f21320a = new a();

        private a() {
        }

        @Override // freemarker.ext.beans.x0.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b a(d dVar) {
            return new b(dVar, true);
        }
    }

    public c(Version version) {
        super(version);
    }

    public b q() {
        return (b) x0.c(this, l, m, a.f21320a);
    }
}
