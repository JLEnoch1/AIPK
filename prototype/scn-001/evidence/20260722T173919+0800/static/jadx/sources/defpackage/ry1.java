package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.b;

/* JADX INFO: loaded from: classes3.dex */
public class ry1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a.g<ht5> f26029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a.AbstractC0442a<ht5, a.d.c> f26030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a<a.d.c> f26031c;

    @Deprecated
    public static final j41 d;

    @Deprecated
    public static final t91 e;

    @Deprecated
    public static final ki3 f;

    public static abstract class a<R extends f83> extends b<R, ht5> {
        public a(c cVar) {
            super(ry1.f26031c, cVar);
        }
    }

    static {
        a.g<ht5> gVar = new a.g<>();
        f26029a = gVar;
        pq5 pq5Var = new pq5();
        f26030b = pq5Var;
        f26031c = new com.google.android.gms.common.api.a<>("LocationServices.API", pq5Var, gVar);
        d = new hn6();
        e = new br5();
        f = new uu5();
    }

    public static k41 a(@NonNull Context context) {
        return new k41(context);
    }

    public static li3 b(@NonNull Context context) {
        return new li3(context);
    }
}
