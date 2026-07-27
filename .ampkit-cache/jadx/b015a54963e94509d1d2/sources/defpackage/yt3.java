package defpackage;

import freemarker.cache.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class yt3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final yt3 f28507a = new b();

    private static class b extends yt3 {
        private b() {
        }

        @Override // defpackage.yt3
        public c a(freemarker.cache.b bVar) throws IOException {
            return bVar.d(bVar.c(), bVar.b());
        }

        public String toString() {
            return "TemplateLookupStrategy.DEFAULT_2_3_0";
        }
    }

    public abstract c a(freemarker.cache.b bVar) throws IOException;
}
