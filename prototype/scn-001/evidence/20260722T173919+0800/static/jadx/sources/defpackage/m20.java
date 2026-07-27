package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class m20 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f24080b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static volatile m20 f24081c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    public final ConcurrentHashMap f24082a = new ConcurrentHashMap();

    private m20() {
    }

    @NonNull
    public static m20 a() {
        if (f24081c == null) {
            synchronized (f24080b) {
                if (f24081c == null) {
                    f24081c = new m20();
                }
            }
        }
        m20 m20Var = f24081c;
        mz2.k(m20Var);
        return m20Var;
    }

    private static void c(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    private final boolean d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, boolean z, @Nullable Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((sg4.a(context).a(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!e(serviceConnection)) {
            return f(context, intent, serviceConnection, i, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.f24082a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean zF = f(context, intent, serviceConnection, i, executor);
            if (zF) {
                return zF;
            }
            return false;
        } finally {
            this.f24082a.remove(serviceConnection, serviceConnection);
        }
    }

    private static boolean e(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof zr6);
    }

    private static final boolean f(Context context, Intent intent, ServiceConnection serviceConnection, int i, @Nullable Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!ax2.g() || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
    }

    @ResultIgnorabilityUnspecified
    public final boolean b(@NonNull Context context, @NonNull String str, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i, @Nullable Executor executor) {
        return d(context, str, intent, serviceConnection, 4225, true, executor);
    }

    @ResultIgnorabilityUnspecified
    public boolean bindService(@NonNull Context context, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i) {
        return d(context, context.getClass().getName(), intent, serviceConnection, i, true, null);
    }

    public void unbindService(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        if (!e(serviceConnection) || !this.f24082a.containsKey(serviceConnection)) {
            c(context, serviceConnection);
            return;
        }
        try {
            c(context, (ServiceConnection) this.f24082a.get(serviceConnection));
        } finally {
            this.f24082a.remove(serviceConnection);
        }
    }
}
