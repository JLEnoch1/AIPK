package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class qc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25520b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f25521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25522b;

        public a b(String str) {
            this.f25521a = str;
            return this;
        }

        public qc5 c() {
            return new qc5(this);
        }

        public a e(String str) {
            this.f25522b = str;
            return this;
        }
    }

    public qc5(a aVar) {
        this.f25519a = aVar.f25521a;
        this.f25520b = aVar.f25522b;
    }

    public String a() {
        return this.f25519a;
    }
}
