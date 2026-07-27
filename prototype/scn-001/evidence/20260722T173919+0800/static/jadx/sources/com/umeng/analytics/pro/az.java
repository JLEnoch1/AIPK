package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Handler f18253a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18254b = 101;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HandlerThread f18255c = null;
    private static HashMap<Integer, a> d = null;
    private static final int e = 256;

    public interface a {
        void a(Object obj, int i);
    }

    private az() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Message message) {
        int i = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i / 100);
        HashMap<Integer, a> map = d;
        if (map == null) {
            return;
        }
        a aVar = map.containsKey(numValueOf) ? d.get(numValueOf) : null;
        if (aVar != null) {
            aVar.a(obj, i);
        }
    }

    public static void a(Context context, int i, int i2, a aVar, Object obj, long j) {
        if (context == null || aVar == null) {
            return;
        }
        if (d == null) {
            d = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i2 / 100);
        if (!d.containsKey(numValueOf)) {
            d.put(numValueOf, aVar);
        }
        if (f18255c == null || f18253a == null) {
            a();
        }
        try {
            Handler handler = f18253a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i;
                messageObtainMessage.arg1 = i2;
                messageObtainMessage.obj = obj;
                f18253a.sendMessageDelayed(messageObtainMessage, j);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, int i, a aVar, Object obj) {
        a(context, 256, i, aVar, obj, 0L);
    }

    public static void a(Context context, int i, a aVar, Object obj, long j) {
        a(context, 256, i, aVar, obj, j);
    }

    private static synchronized void a() {
        try {
            if (f18255c == null) {
                HandlerThread handlerThread = new HandlerThread("ck_dispatch");
                f18255c = handlerThread;
                handlerThread.start();
                if (f18253a == null) {
                    f18253a = new Handler(f18255c.getLooper()) { // from class: com.umeng.analytics.pro.az.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            if (message.what != 256) {
                                return;
                            }
                            az.b(message);
                        }
                    };
                }
            }
        } catch (Throwable unused) {
        }
    }
}
