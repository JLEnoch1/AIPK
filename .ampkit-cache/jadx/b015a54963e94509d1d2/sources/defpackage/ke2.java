package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class ke2 {

    @Nullable
    private static ke2 e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f23328a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<WeakReference<c>> f23329b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f23330c = new Object();

    @GuardedBy("networkTypeLock")
    private int d = 0;

    @RequiresApi(31)
    private static final class b {

        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ke2 f23331a;

            public a(ke2 ke2Var) {
                this.f23331a = ke2Var;
            }

            @Override // android.telephony.TelephonyCallback.DisplayInfoListener
            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f23331a.k(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        public static void a(Context context, ke2 ke2Var) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) mf.e((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(ke2Var);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                ke2Var.k(5);
            }
        }
    }

    public interface c {
        void a(int i);
    }

    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iG = ke2.g(context);
            if (p54.f25124a < 31 || iG != 5) {
                ke2.this.k(iG);
            } else {
                b.a(context, ke2.this);
            }
        }
    }

    private ke2(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
        context.registerReceiver(new d(), intentFilter);
    }

    public static synchronized ke2 d(Context context) {
        if (e == null) {
            e = new ke2(context);
        }
        return e;
    }

    private static int e(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return p54.f25124a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return e(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(c cVar) {
        cVar.a(f());
    }

    private void j() {
        for (WeakReference<c> weakReference : this.f23329b) {
            if (weakReference.get() == null) {
                this.f23329b.remove(weakReference);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i) {
        synchronized (this.f23330c) {
            if (this.d == i) {
                return;
            }
            this.d = i;
            for (WeakReference<c> weakReference : this.f23329b) {
                c cVar = weakReference.get();
                if (cVar != null) {
                    cVar.a(i);
                } else {
                    this.f23329b.remove(weakReference);
                }
            }
        }
    }

    public int f() {
        int i;
        synchronized (this.f23330c) {
            i = this.d;
        }
        return i;
    }

    public void i(final c cVar) {
        j();
        this.f23329b.add(new WeakReference<>(cVar));
        this.f23328a.post(new Runnable() { // from class: je2
            @Override // java.lang.Runnable
            public final void run() {
                this.f23047a.h(cVar);
            }
        });
    }
}
