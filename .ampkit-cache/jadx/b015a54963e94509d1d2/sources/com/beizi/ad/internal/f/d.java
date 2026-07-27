package com.beizi.ad.internal.f;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.beizi.ad.internal.h.e;
import com.beizi.ad.internal.h.h;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f6544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<a> f6545b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Timer f6546c;
    private boolean d;

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f6551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6552b = 0;

        a(String str) {
            this.f6551a = str;
        }
    }

    private d(Context context) {
        if (context != null) {
            this.d = context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0;
        }
    }

    private void c(Context context) {
        if (this.f6546c == null) {
            final WeakReference weakReference = new WeakReference(context);
            Timer timer = new Timer();
            this.f6546c = timer;
            timer.scheduleAtFixedRate(new TimerTask() { // from class: com.beizi.ad.internal.f.d.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        d.this.a();
                        return;
                    }
                    while (!d.this.f6545b.isEmpty() && d.this.b(context2)) {
                        boolean z = false;
                        final a aVar = (a) d.this.f6545b.remove(0);
                        if (aVar.f6552b < 3) {
                            new com.beizi.ad.internal.h.d(z, true) { // from class: com.beizi.ad.internal.f.d.1.1
                                /* JADX INFO: Access modifiers changed from: protected */
                                @Override // com.beizi.ad.internal.h.d, android.os.AsyncTask
                                /* JADX INFO: renamed from: a */
                                public void onPostExecute(e eVar) {
                                    if (eVar == null || (!eVar.a() && eVar.b() == h.CONNECTION_FAILURE)) {
                                        aVar.f6552b++;
                                        d.this.f6545b.add(aVar);
                                    }
                                }

                                @Override // com.beizi.ad.internal.h.d
                                protected String a() {
                                    return aVar.f6551a;
                                }
                            }.execute(new Void[0]);
                        }
                    }
                    if (d.this.f6545b.isEmpty()) {
                        d.this.a();
                    }
                }
            }, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
        }
    }

    public static d a(Context context) {
        if (f6544a == null) {
            f6544a = new d(context);
        }
        return f6544a;
    }

    public boolean b(Context context) {
        try {
            if (!this.d) {
                return true;
            }
            if (context == null) {
                return false;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public synchronized void a(String str, Context context) {
        this.f6545b.add(new a(str));
        c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Timer timer = this.f6546c;
        if (timer != null) {
            timer.cancel();
            this.f6546c = null;
        }
    }
}
