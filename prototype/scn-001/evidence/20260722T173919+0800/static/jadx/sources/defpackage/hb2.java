package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class hb2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f21816b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static hb2 f21817c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private h10 f21818a;

    private hb2() {
    }

    @NonNull
    public static hb2 c() {
        hb2 hb2Var;
        synchronized (f21816b) {
            mz2.o(f21817c != null, "MlKitContext has not been initialized");
            hb2Var = (hb2) mz2.k(f21817c);
        }
        return hb2Var;
    }

    @NonNull
    public static hb2 d(@NonNull Context context) {
        hb2 hb2VarE;
        synchronized (f21816b) {
            hb2VarE = e(context, rs3.f26003a);
        }
        return hb2VarE;
    }

    @NonNull
    public static hb2 e(@NonNull Context context, @NonNull Executor executor) {
        hb2 hb2Var;
        synchronized (f21816b) {
            mz2.o(f21817c == null, "MlKitContext is already initialized");
            hb2 hb2Var2 = new hb2();
            f21817c = hb2Var2;
            Context contextF = f(context);
            h10 h10VarC = h10.d(executor).b(z00.b(contextF, MlKitComponentDiscoveryService.class).a()).a(r00.l(contextF, Context.class, new Class[0])).a(r00.l(hb2Var2, hb2.class, new Class[0])).c();
            hb2Var2.f21818a = h10VarC;
            h10VarC.g(true);
            hb2Var = f21817c;
        }
        return hb2Var;
    }

    private static Context f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    @NonNull
    public <T> T a(@NonNull Class<T> cls) {
        mz2.o(f21817c == this, "MlKitContext has been deleted");
        mz2.k(this.f21818a);
        return (T) this.f21818a.get(cls);
    }

    @NonNull
    public Context b() {
        return (Context) a(Context.class);
    }
}
