package com.netease.nimlib.service;

import android.content.Context;
import com.netease.nimlib.d.c;
import com.netease.nimlib.o.aa;
import com.netease.nimlib.o.e;
import com.netease.nimlib.o.j;
import com.netease.nimlib.push.i;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16636b = 0;
    private boolean d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f16635a = new j(2000, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e<Integer> f16637c = new e<>(20);

    private boolean b() {
        List<Integer> listD;
        if (System.currentTimeMillis() - this.f16636b < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL || (listD = this.f16637c.d()) == null || listD.size() < 30) {
            return false;
        }
        Iterator<Integer> it = listD.iterator();
        int i = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue < i) {
                return false;
            }
            i = iIntValue;
        }
        if (c.f().b()) {
            return true;
        }
        com.netease.nimlib.log.c.b.a.O("unable to kill self, as server is not granted");
        return false;
    }

    public void a(Context context, int i) {
        if (com.netease.nimlib.c.l() || com.netease.nimlib.c.j() || com.netease.nimlib.c.k() || !this.f16635a.b()) {
            return;
        }
        if (this.f16636b == 0) {
            this.f16636b = System.currentTimeMillis();
        }
        this.f16637c.a(Integer.valueOf(i));
        if (b()) {
            com.netease.nimlib.log.c.b.a.O("IPC has broken, push process unable to awake UI, kill self!!!");
            i.a(context.getApplicationContext());
            return;
        }
        com.netease.nimlib.log.b.e("awake UI to bind Push process, pending data... " + i);
        if (!aa.a()) {
            ResponseReceiver.a(context);
        }
        ResponseService.a(context);
        this.f16635a.a();
    }

    public void a() {
        this.f16636b = 0L;
        this.f16637c.b();
    }
}
