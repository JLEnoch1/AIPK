package com.taobao.accs.messenger;

import android.content.Intent;
import android.os.RemoteException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17974a = e.class.getName() + ".TRY_COUNT";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f17975b = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f17976c;

    public e(a aVar) {
        this.f17976c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, Intent intent) {
        d dVarA = this.f17976c.a(str);
        if (dVarA == null) {
            this.f17976c.a(str, intent);
            c(str, intent);
            return;
        }
        try {
            dVarA.a(intent);
        } catch (RemoteException unused) {
            this.f17976c.b(str, dVarA);
            this.f17976c.a(str, intent);
            c(str, intent);
        }
    }

    private void c(String str, Intent intent) {
        String str2 = f17974a;
        int intExtra = intent.getIntExtra(str2, 0);
        if (intExtra > 10) {
            return;
        }
        intent.putExtra(str2, intExtra + 1);
        this.f17975b.schedule(new f(this, str, intent), 1000L, TimeUnit.MILLISECONDS);
    }

    public void a(String str, Intent intent) {
        b(str, intent);
    }
}
