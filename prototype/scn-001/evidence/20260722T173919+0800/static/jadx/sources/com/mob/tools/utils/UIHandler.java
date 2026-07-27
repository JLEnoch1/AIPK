package com.mob.tools.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mob.tools.proguard.PublicMemberKeeper;

/* JADX INFO: loaded from: classes4.dex */
public class UIHandler implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Handler f14071a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Message f14072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler.Callback f14073b;

        public a(Message message, Handler.Callback callback) {
            this.f14072a = message;
            this.f14073b = callback;
        }
    }

    private static void b() {
        f14071a = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.mob.tools.utils.UIHandler.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                UIHandler.b(message);
                return false;
            }
        });
    }

    public static boolean sendEmptyMessage(int i, Handler.Callback callback) {
        a();
        return f14071a.sendMessage(a(i, callback));
    }

    public static boolean sendEmptyMessageDelayed(int i, long j, Handler.Callback callback) {
        a();
        return f14071a.sendMessageDelayed(a(i, callback), j);
    }

    public static boolean sendMessage(Message message, Handler.Callback callback) {
        a();
        return f14071a.sendMessage(a(message, callback));
    }

    public static boolean sendMessageDelayed(Message message, long j, Handler.Callback callback) {
        a();
        return f14071a.sendMessageDelayed(a(message, callback), j);
    }

    private static synchronized void a() {
        if (f14071a == null) {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Message message) {
        a aVar = (a) message.obj;
        Message message2 = aVar.f14072a;
        Handler.Callback callback = aVar.f14073b;
        if (callback != null) {
            callback.handleMessage(message2);
        }
    }

    private static Message a(Message message, Handler.Callback callback) {
        Message message2 = new Message();
        message2.obj = new a(message, callback);
        return message2;
    }

    private static Message a(int i, Handler.Callback callback) {
        Message message = new Message();
        message.what = i;
        return a(message, callback);
    }
}
