package o3;

import com.google.gson.q;
import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f12699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l3.d f12700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l3.d f12701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f12702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f12703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f12704f;

    class a extends l3.d {
        a(Class cls) {
            super(cls);
        }
    }

    class b extends l3.d {
        b(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z5;
        q qVar;
        try {
            Class.forName("java.sql.Date");
            z5 = true;
        } catch (ClassNotFoundException unused) {
            z5 = false;
        }
        f12699a = z5;
        if (z5) {
            f12700b = new a(Date.class);
            f12701c = new b(Timestamp.class);
            f12702d = o3.a.f12693b;
            f12703e = o3.b.f12695b;
            qVar = c.f12697b;
        } else {
            qVar = null;
            f12700b = null;
            f12701c = null;
            f12702d = null;
            f12703e = null;
        }
        f12704f = qVar;
    }
}
