package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
class hr3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f21978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Boolean f21979b;

    hr3() {
    }

    void a(boolean z) {
        this.f21979b = Boolean.valueOf(z);
    }

    boolean b() {
        return this.f21979b != null;
    }

    boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f21978a, str);
    }

    void d(String str) {
        this.f21978a = str;
    }

    boolean e() {
        Boolean bool = this.f21979b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
