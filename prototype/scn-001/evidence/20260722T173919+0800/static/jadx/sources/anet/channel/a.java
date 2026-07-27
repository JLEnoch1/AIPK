package anet.channel;

import android.content.Intent;
import anet.channel.util.ALog;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f1502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AccsSessionManager f1503b;

    a(AccsSessionManager accsSessionManager, Intent intent) {
        this.f1503b = accsSessionManager;
        this.f1502a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = AccsSessionManager.f1467c.iterator();
        while (it.hasNext()) {
            try {
                ((ISessionListener) it.next()).onConnectionChanged(this.f1502a);
            } catch (Exception e) {
                ALog.e("awcn.AccsSessionManager", "notifyListener exception.", null, e, new Object[0]);
            }
        }
    }
}
