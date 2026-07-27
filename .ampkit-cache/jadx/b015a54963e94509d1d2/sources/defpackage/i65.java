package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class i65 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HandlerThread f22114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f22115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap<Integer, a> f22116c;

    public interface a {
        void a(Object obj, int i);
    }

    public static void a(Context context, int i, int i2, a aVar, Object obj, long j) {
        if (context == null || aVar == null) {
            return;
        }
        if (f22116c == null) {
            f22116c = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i2 / 100);
        if (!f22116c.containsKey(numValueOf)) {
            f22116c.put(numValueOf, aVar);
        }
        if (f22114a == null || f22115b == null) {
            synchronized (i65.class) {
                try {
                    if (f22114a == null) {
                        HandlerThread handlerThread = new HandlerThread("yumao_ccg");
                        f22114a = handlerThread;
                        handlerThread.start();
                        if (f22115b == null) {
                            f22115b = new k55(f22114a.getLooper());
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        try {
            Handler handler = f22115b;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i;
                messageObtainMessage.arg1 = i2;
                messageObtainMessage.obj = obj;
                f22115b.sendMessageDelayed(messageObtainMessage, j);
            }
        } catch (Throwable unused2) {
        }
    }

    public static void b(Context context, int i, a aVar, Object obj) {
        a(context, 256, i, aVar, obj, 0L);
    }
}
