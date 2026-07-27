package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Handler f18353a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18354b = 101;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18355c = 102;
    public static final int d = 103;
    public static final int e = 104;
    public static final int f = 105;
    public static final int g = 106;
    public static final int h = 107;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 201;
    public static final int m = 202;
    public static final int n = 203;
    public static final int o = 204;
    public static final int p = 305;
    private static HandlerThread q = null;
    private static HashMap<Integer, a> r = null;
    private static final int s = 256;

    public interface a {
        void a(Object obj, int i);
    }

    private ck() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Message message) {
        int i2 = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i2 / 100);
        HashMap<Integer, a> map = r;
        if (map == null) {
            return;
        }
        a aVar = map.containsKey(numValueOf) ? r.get(numValueOf) : null;
        if (aVar != null) {
            aVar.a(obj, i2);
        }
    }

    public static void a(Context context, int i2, int i3, a aVar, Object obj, long j2) {
        if (context == null || aVar == null) {
            return;
        }
        if (r == null) {
            r = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i3 / 100);
        if (!r.containsKey(numValueOf)) {
            r.put(numValueOf, aVar);
        }
        if (q == null || f18353a == null) {
            a();
        }
        try {
            Handler handler = f18353a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i2;
                messageObtainMessage.arg1 = i3;
                messageObtainMessage.obj = obj;
                f18353a.sendMessageDelayed(messageObtainMessage, j2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, int i2, a aVar, Object obj) {
        a(context, 256, i2, aVar, obj, 0L);
    }

    public static void a(Context context, int i2, a aVar, Object obj, long j2) {
        a(context, 256, i2, aVar, obj, j2);
    }

    private static synchronized void a() {
        try {
            if (q == null) {
                HandlerThread handlerThread = new HandlerThread("ncc_dispatch");
                q = handlerThread;
                handlerThread.start();
                if (f18353a == null) {
                    f18353a = new Handler(q.getLooper()) { // from class: com.umeng.analytics.pro.ck.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            if (message.what != 256) {
                                return;
                            }
                            ck.b(message);
                        }
                    };
                }
            }
        } catch (Throwable unused) {
        }
    }
}
