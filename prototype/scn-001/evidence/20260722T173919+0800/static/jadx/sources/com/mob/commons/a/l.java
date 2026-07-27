package com.mob.commons.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mob.commons.c;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobHandlerThread;
import com.mob.tools.MobLog;

/* JADX INFO: loaded from: classes4.dex */
public class l implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f13289a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f13290b;

    private l() {
        String str;
        if (TextUtils.isEmpty("M-")) {
            str = null;
        } else {
            str = z.f13533a + a("004?gdidilig");
        }
        this.f13290b = MobHandlerThread.newHandler(str, this);
    }

    public static l a() {
        return f13289a;
    }

    public Handler b() {
        return this.f13290b;
    }

    public Looper c() {
        Handler handler = this.f13290b;
        if (handler != null) {
            return handler.getLooper();
        }
        return null;
    }

    public boolean d(long j, Runnable runnable) {
        return b(1005, j, runnable);
    }

    public void e(long j, Runnable runnable) {
        if (this.f13290b.hasMessages(1007)) {
            return;
        }
        b(1007, j, runnable);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        c cVar;
        try {
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        if (!com.mob.commons.b.d()) {
            Message messageObtain = Message.obtain();
            messageObtain.copyFrom(message);
            this.f13290b.sendMessageDelayed(messageObtain, 60000L);
            return false;
        }
        int i = message.what;
        if (i == 1003 || i == 1004 || i == 1006) {
            Runnable runnable = (Runnable) message.obj;
            if (runnable != null) {
                z.d.execute(runnable);
            }
        } else if (i == 1002) {
            c.b bVar = (c.b) message.obj;
            if (bVar != null) {
                if (!bVar.f13375a) {
                    bVar.f13375a = true;
                }
                z.d.execute(bVar);
                int i2 = message.arg1;
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 1002;
                messageObtain2.obj = bVar;
                messageObtain2.arg1 = i2;
                a(messageObtain2, i2 * 1000);
            }
        } else if (i == 1005 || i == 1007) {
            Runnable runnable2 = (Runnable) message.obj;
            if (runnable2 != null) {
                z.f13535c.execute(runnable2);
            }
        } else if ((i >= 10000 || i < -10000) && (cVar = (c) message.obj) != null) {
            cVar.h();
        }
        return false;
    }

    public <T extends c> void a(long j, T t, int i) {
        int iA = a(t);
        if (i == 1) {
            this.f13290b.removeMessages(iA);
        } else if (i == 2 && this.f13290b.hasMessages(iA)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = iA;
        messageObtain.obj = t;
        a(messageObtain, j * 1000);
    }

    public boolean b(long j, Runnable runnable) {
        return a(1004, j * 1000, runnable);
    }

    public void d() {
        this.f13290b.removeMessages(1002);
    }

    private boolean b(int i, long j, Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = runnable;
        a(messageObtain, j);
        return true;
    }

    public boolean c(long j, Runnable runnable) {
        return a(1006, j * 1000, runnable);
    }

    public boolean a(long j, Runnable runnable) {
        return a(1003, j * 1000, runnable);
    }

    public void a(long j, int i, c.b bVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1002;
        messageObtain.arg1 = i;
        messageObtain.obj = bVar;
        a(messageObtain, j * 1000);
    }

    private boolean a(int i, long j, Runnable runnable) {
        if (this.f13290b.hasMessages(i)) {
            return false;
        }
        b(i, j, runnable);
        return true;
    }

    private <T extends c> int a(T t) {
        int iK = t.k();
        return iK > 0 ? iK + 10000 : iK - 10000;
    }

    private void a(Message message, long j) {
        if (j > 0) {
            this.f13290b.sendMessageDelayed(message, j);
        } else {
            this.f13290b.sendMessage(message);
        }
    }

    public static String a(String str) {
        return v.a(str, 100);
    }
}
