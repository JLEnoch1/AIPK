package defpackage;

import defpackage.xz;

/* JADX INFO: loaded from: classes5.dex */
public abstract class xz<MO extends xz<MO>> implements zt3<MO> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28243b;

    protected xz(String str, String str2) {
        this.f28242a = str;
        this.f28243b = str2;
    }

    final String b() {
        return this.f28243b;
    }

    @Override // defpackage.zt3
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public abstract vz<MO> f();

    final String e() {
        return this.f28242a;
    }

    final void g(String str) {
        this.f28243b = str;
    }

    public String toString() {
        StringBuilder sb;
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("markupOutput(format=");
        sb2.append(f().b());
        sb2.append(", ");
        if (this.f28242a != null) {
            sb = new StringBuilder();
            sb.append("plainText=");
            str = this.f28242a;
        } else {
            sb = new StringBuilder();
            sb.append("markup=");
            str = this.f28243b;
        }
        sb.append(str);
        sb2.append(sb.toString());
        sb2.append(")");
        return sb2.toString();
    }
}
