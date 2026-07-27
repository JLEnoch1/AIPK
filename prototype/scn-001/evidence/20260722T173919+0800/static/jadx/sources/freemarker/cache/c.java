package freemarker.cache;

import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    private static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f20907a = new b();

        private b() {
            super();
        }

        @Override // freemarker.cache.c
        Object c() {
            return null;
        }

        @Override // freemarker.cache.c
        public String d() {
            return null;
        }

        @Override // freemarker.cache.c
        public boolean e() {
            return false;
        }
    }

    /* JADX INFO: renamed from: freemarker.cache.c$c, reason: collision with other inner class name */
    private static final class C0670c extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f20909b;

        @Override // freemarker.cache.c
        Object c() {
            return this.f20909b;
        }

        @Override // freemarker.cache.c
        public String d() {
            return this.f20908a;
        }

        @Override // freemarker.cache.c
        public boolean e() {
            return true;
        }

        private C0670c(String str, Object obj) {
            super();
            NullArgumentException.check("templateName", str);
            NullArgumentException.check("templateSource", obj);
            if (obj instanceof c) {
                throw new IllegalArgumentException();
            }
            this.f20908a = str;
            this.f20909b = obj;
        }
    }

    static c a() {
        return b.f20907a;
    }

    static c b(String str, Object obj) {
        return obj != null ? new C0670c(str, obj) : a();
    }

    abstract Object c();

    public abstract String d();

    public abstract boolean e();

    private c() {
    }
}
