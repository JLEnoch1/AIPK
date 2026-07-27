package defpackage;

/* JADX INFO: loaded from: classes4.dex */
class d64 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f20035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f20037c = System.currentTimeMillis() + 86400000;

    public d64(String str, int i) {
        this.f20035a = str;
        this.f20036b = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f20035a + "', code=" + this.f20036b + ", expired=" + this.f20037c + '}';
    }
}
