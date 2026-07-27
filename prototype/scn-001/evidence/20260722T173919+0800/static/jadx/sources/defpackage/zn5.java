package defpackage;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: classes3.dex */
public final class zn5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a.g f28746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a.g f28747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a.AbstractC0442a f28748c;
    static final a.AbstractC0442a d;
    public static final Scope e;
    public static final Scope f;
    public static final a g;
    public static final a h;

    static {
        a.g gVar = new a.g();
        f28746a = gVar;
        a.g gVar2 = new a.g();
        f28747b = gVar2;
        km5 km5Var = new km5();
        f28748c = km5Var;
        tm5 tm5Var = new tm5();
        d = tm5Var;
        e = new Scope("profile");
        f = new Scope(NotificationCompat.CATEGORY_EMAIL);
        g = new a("SignIn.API", km5Var, gVar);
        h = new a("SignIn.INTERNAL_API", tm5Var, gVar2);
    }
}
