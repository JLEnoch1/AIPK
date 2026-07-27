package defpackage;

import android.util.Log;
import com.hihonor.push.sdk.h;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cm5<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public pc5<TResult> f2533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ey4 f2535c;
    public final zl5 d;
    public r63 e;

    public cm5(String str, ey4 ey4Var) {
        this.f2534b = str;
        this.f2535c = ey4Var;
        this.d = zl5.c(str);
    }

    public abstract void a(h hVar, Object obj);

    public final void b(h hVar, Object obj) {
        if (this.f2533a != null) {
            a(hVar, obj);
            return;
        }
        Log.e("TaskApiCall", "This Task has been canceled, uri:" + this.f2534b);
    }
}
