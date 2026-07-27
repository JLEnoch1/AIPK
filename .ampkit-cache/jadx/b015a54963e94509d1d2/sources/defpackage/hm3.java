package defpackage;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import defpackage.o20;
import defpackage.ra1;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class hm3 {
    private static volatile hm3 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f21923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    final Set<o20.a> f21924b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    private boolean f21925c;

    class a implements ra1.b<ConnectivityManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f21926a;

        a(Context context) {
            this.f21926a = context;
        }

        @Override // ra1.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f21926a.getSystemService("connectivity");
        }
    }

    class b implements o20.a {
        b() {
        }

        @Override // o20.a
        public void a(boolean z) {
            ArrayList arrayList;
            o54.b();
            synchronized (hm3.this) {
                arrayList = new ArrayList(hm3.this.f21924b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((o20.a) it.next()).a(z);
            }
        }
    }

    private interface c {
        boolean register();

        void unregister();
    }

    @RequiresApi(24)
    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f21929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o20.a f21930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ra1.b<ConnectivityManager> f21931c;
        private final ConnectivityManager.NetworkCallback d = new a();

        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: hm3$d$a$a, reason: collision with other inner class name */
            class RunnableC0683a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f21933a;

                RunnableC0683a(boolean z) {
                    this.f21933a = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f21933a);
                }
            }

            a() {
            }

            private void b(boolean z) {
                o54.u(new RunnableC0683a(z));
            }

            void a(boolean z) {
                o54.b();
                d dVar = d.this;
                boolean z2 = dVar.f21929a;
                dVar.f21929a = z;
                if (z2 != z) {
                    dVar.f21930b.a(z);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                b(false);
            }
        }

        d(ra1.b<ConnectivityManager> bVar, o20.a aVar) {
            this.f21931c = bVar;
            this.f21930b = aVar;
        }

        @Override // hm3.c
        @SuppressLint({"MissingPermission"})
        public boolean register() {
            this.f21929a = this.f21931c.get().getActiveNetwork() != null;
            try {
                this.f21931c.get().registerDefaultNetworkCallback(this.d);
                return true;
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e);
                }
                return false;
            }
        }

        @Override // hm3.c
        public void unregister() {
            this.f21931c.get().unregisterNetworkCallback(this.d);
        }
    }

    private static final class e implements c {
        static final Executor g = AsyncTask.SERIAL_EXECUTOR;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f21935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o20.a f21936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ra1.b<ConnectivityManager> f21937c;
        volatile boolean d;
        volatile boolean e;
        final BroadcastReceiver f = new a();

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NonNull Context context, Intent intent) {
                e.this.c();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.d = eVar.a();
                try {
                    e eVar2 = e.this;
                    eVar2.f21935a.registerReceiver(eVar2.f, new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION));
                    e.this.e = true;
                } catch (SecurityException e) {
                    if (Log.isLoggable("ConnectivityMonitor", 5)) {
                        Log.w("ConnectivityMonitor", "Failed to register", e);
                    }
                    e.this.e = false;
                }
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (e.this.e) {
                    e.this.e = false;
                    e eVar = e.this;
                    eVar.f21935a.unregisterReceiver(eVar.f);
                }
            }
        }

        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z = e.this.d;
                e eVar = e.this;
                eVar.d = eVar.a();
                if (z != e.this.d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.d);
                    }
                    e eVar2 = e.this;
                    eVar2.b(eVar2.d);
                }
            }
        }

        /* JADX INFO: renamed from: hm3$e$e, reason: collision with other inner class name */
        class RunnableC0684e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f21942a;

            RunnableC0684e(boolean z) {
                this.f21942a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f21936b.a(this.f21942a);
            }
        }

        e(Context context, ra1.b<ConnectivityManager> bVar, o20.a aVar) {
            this.f21935a = context.getApplicationContext();
            this.f21937c = bVar;
            this.f21936b = aVar;
        }

        @SuppressLint({"MissingPermission"})
        boolean a() {
            try {
                NetworkInfo activeNetworkInfo = this.f21937c.get().getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
                }
                return true;
            }
        }

        void b(boolean z) {
            o54.u(new RunnableC0684e(z));
        }

        void c() {
            g.execute(new d());
        }

        @Override // hm3.c
        public boolean register() {
            g.execute(new b());
            return true;
        }

        @Override // hm3.c
        public void unregister() {
            g.execute(new c());
        }
    }

    private hm3(@NonNull Context context) {
        ra1.b bVarA = ra1.a(new a(context));
        b bVar = new b();
        this.f21923a = Build.VERSION.SDK_INT >= 24 ? new d(bVarA, bVar) : new e(context, bVarA, bVar);
    }

    static hm3 a(@NonNull Context context) {
        if (d == null) {
            synchronized (hm3.class) {
                if (d == null) {
                    d = new hm3(context.getApplicationContext());
                }
            }
        }
        return d;
    }

    @GuardedBy("this")
    private void b() {
        if (this.f21925c || this.f21924b.isEmpty()) {
            return;
        }
        this.f21925c = this.f21923a.register();
    }

    @GuardedBy("this")
    private void c() {
        if (this.f21925c && this.f21924b.isEmpty()) {
            this.f21923a.unregister();
            this.f21925c = false;
        }
    }

    synchronized void d(o20.a aVar) {
        this.f21924b.add(aVar);
        b();
    }

    synchronized void e(o20.a aVar) {
        this.f21924b.remove(aVar);
        c();
    }
}
