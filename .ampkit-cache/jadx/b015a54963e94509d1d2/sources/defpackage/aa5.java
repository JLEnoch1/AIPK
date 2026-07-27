package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class aa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1220c;
    public String d;
    public String e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1223c;
        private String d;
        private String e;

        public a a(String str) {
            this.d = str;
            return this;
        }

        public a c(String str) {
            this.f1221a = str;
            return this;
        }

        public aa5 d() {
            return new aa5(this);
        }

        public a f(String str) {
            this.e = str;
            return this;
        }

        public a i(String str) {
            this.f1222b = str;
            return this;
        }
    }

    public aa5(a aVar) {
        this.f1219b = "";
        this.f1218a = aVar.f1221a;
        this.f1219b = aVar.f1222b;
        this.f1220c = aVar.f1223c;
        this.d = aVar.d;
        this.e = aVar.e;
    }
}
