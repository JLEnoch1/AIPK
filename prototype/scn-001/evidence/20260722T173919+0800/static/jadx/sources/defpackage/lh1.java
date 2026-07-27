package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class lh1 {
    private static int A = 0;
    private static int B = 0;
    private static int C = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f23915b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f23916c = null;
    private static boolean d = false;
    private static mh1 e;
    private static mh1 f;
    private static mh1 g;
    private static HandlerThread h;
    private static Handler i;
    private static String j;
    private static String k;
    private static String l;
    private static String m;
    private static String n;
    private static String o;
    private static volatile lh1 p;
    private static volatile l70 q;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static int v;
    private static int w;
    private static int x;
    private static int y;
    private static int z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23917a;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (lh1.r + lh1.s + lh1.x + lh1.A + lh1.t + lh1.u + lh1.z + lh1.A + lh1.v + lh1.w + lh1.B + lh1.C > 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("oaid", lh1.this.h(lh1.r, lh1.s, lh1.x, lh1.y));
                contentValues.put("vaid", lh1.this.h(lh1.t, lh1.u, lh1.z, lh1.A));
                contentValues.put("aaid", lh1.this.h(lh1.v, lh1.w, lh1.B, lh1.C));
                lh1.q.b(7, AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO, new ContentValues[]{contentValues});
                int unused = lh1.r = lh1.s = lh1.t = lh1.u = lh1.v = lh1.w = 0;
                int unused2 = lh1.x = lh1.y = lh1.z = lh1.A = lh1.B = lh1.C = 0;
            }
        }
    }

    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            if (message.what != 11) {
                Log.e("VMS_SDK_Client", "message type valid");
                return;
            }
            int i = message.getData().getInt("type");
            try {
                String strA = lh1.q.a(i, message.getData().getString("appid"));
                if (i == 0) {
                    String unused = lh1.j = strA;
                    lh1.w(8, lh1.j);
                } else if (i == 1) {
                    if (strA != null) {
                        String unused2 = lh1.k = strA;
                    } else {
                        Log.e("VMS_SDK_Client", "get vaid failed");
                    }
                    lh1.w(9, lh1.k);
                } else if (i == 2) {
                    if (strA != null) {
                        String unused3 = lh1.l = strA;
                    } else {
                        Log.e("VMS_SDK_Client", "get aaid failed");
                    }
                    lh1.w(10, lh1.l);
                } else if (i != 3) {
                    if (i == 4) {
                        String unused4 = lh1.n = strA;
                    } else if (i == 5) {
                        if (strA != null) {
                            String unused5 = lh1.o = strA;
                        } else {
                            Log.e("VMS_SDK_Client", "get guid failed");
                        }
                    }
                } else if (strA != null) {
                    String unused6 = lh1.m = strA;
                } else {
                    Log.e("VMS_SDK_Client", "get udid failed");
                }
            } catch (Exception e) {
                Log.e("VMS_SDK_Client", "readException:" + e.toString());
            }
            synchronized (lh1.f23915b) {
                lh1.f23915b.notify();
            }
        }
    }

    private lh1() {
        d();
        q = new l70(f23916c);
        this.f23917a = t(f23916c);
    }

    private void B(int i2, String str) {
        synchronized (f23915b) {
            l(i2, str);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                f23915b.wait(2000L);
            } catch (InterruptedException unused) {
                Log.e("VMS_SDK_Client", "queryId: lock error");
            }
            if (SystemClock.uptimeMillis() - jUptimeMillis >= 2000) {
                Log.d("VMS_SDK_Client", "query timeout");
            }
        }
    }

    private void c() {
        Executors.newScheduledThreadPool(1).scheduleWithFixedDelay(new a(), 600L, 600L, TimeUnit.SECONDS);
    }

    private static void d() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        h = handlerThread;
        handlerThread.start();
        i = new b(h.getLooper());
    }

    private static void e() {
        d = "1".equals(k("persist.sys.identifierid.supported", "0")) || "1".equals(k("persist.sys.identifierid", "0"));
    }

    static lh1 g(Context context) {
        if (f23916c == null) {
            if (context == null) {
                return null;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            f23916c = context;
        }
        if (p == null) {
            synchronized (lh1.class) {
                if (p == null) {
                    p = new lh1();
                    p.c();
                }
            }
        }
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String h(int i2, int i3, int i4, int i5) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i2);
        stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        stringBuffer.append(i3);
        stringBuffer.append(";");
        stringBuffer.append(i4);
        stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        stringBuffer.append(i5);
        return stringBuffer.toString();
    }

    private static String k(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "0");
            } catch (Exception e2) {
                Log.e("VMS_SDK_Client", "getProperty: invoke is error" + e2.getMessage());
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    private static synchronized void m(Context context, int i2, String str) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (g == null) {
                        g = new mh1(p, 2, str);
                        context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/" + context.getPackageName()), false, g);
                    }
                }
            } else if (f == null) {
                f = new mh1(p, 1, str);
                context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str), false, f);
            }
        } else if (e == null) {
            e = new mh1(p, 0, null);
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, e);
        }
    }

    static boolean n() {
        if (!d) {
            e();
        }
        return d;
    }

    static lh1 p(Context context) {
        if (n()) {
            return g(context);
        }
        return null;
    }

    private static int t(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.vivo.vms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(int i2, String str) {
        if (i2 == 0) {
            if (str == null) {
                s++;
                return;
            }
            r++;
        }
        if (i2 == 1) {
            if (str == null) {
                u++;
                return;
            } else {
                t++;
                return;
            }
        }
        if (i2 == 2) {
            if (str == null) {
                w++;
                return;
            } else {
                v++;
                return;
            }
        }
        switch (i2) {
            case 8:
                if (str != null) {
                    x++;
                } else {
                    y++;
                }
                break;
            case 9:
                if (str != null) {
                    z++;
                } else {
                    A++;
                }
                break;
            case 10:
                if (str != null) {
                    B++;
                } else {
                    C++;
                }
                break;
        }
    }

    void l(int i2, String str) {
        Message messageObtainMessage = i.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i2);
        if (i2 == 1 || i2 == 2 || i2 == 6) {
            bundle.putString("appid", str);
        }
        messageObtainMessage.setData(bundle);
        i.sendMessage(messageObtainMessage);
    }

    String u() {
        String str = j;
        if (str != null) {
            w(0, str);
            return j;
        }
        B(0, null);
        if (e == null) {
            m(f23916c, 0, null);
        }
        w(0, j);
        return j;
    }
}
