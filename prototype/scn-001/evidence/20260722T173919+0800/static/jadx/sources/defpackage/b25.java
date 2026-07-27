package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import com.taobao.accs.common.Constants;
import defpackage.pf1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b25 {
    private static final int[] i = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115};
    private static final int[] j = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115, 115, 100, 107, 46, 97, 99, 116, 105, 111, 110, 46, 82, 69, 67, 69, 73, 86, 69, 95, 83, 68, 75, 95, 77, 69, 83, 83, 65, 71, 69};
    private static int k = 0;
    private static String l;
    private static boolean m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<cy4> f1996c;
    private List<t25> d;
    private String e;
    private String f;
    private String g;
    private xe1 h;

    class a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f1997a;

        a(Intent intent) {
            this.f1997a = intent;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Bundle bundle = new Bundle();
            bundle.putAll(this.f1997a.getExtras());
            try {
                pf1.a.b(iBinder).l0(bundle);
            } catch (Exception e) {
                dy4.a("bindMcsService exception:" + e);
            }
            b25.this.f1995b.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b25 f1999a = new b25(null);
    }

    private b25() {
        this.f1994a = new Object();
        this.f1996c = new ArrayList();
        this.d = new ArrayList();
        this.g = null;
        synchronized (b25.class) {
            int i2 = k;
            if (i2 > 0) {
                throw new RuntimeException("PushService can't create again!");
            }
            k = i2 + 1;
        }
        i(new qu4());
        i(new pq4());
        h(new dt4());
        h(new mn4());
    }

    /* synthetic */ b25(a aVar) {
        this();
    }

    private String c(Context context) {
        boolean z;
        boolean z2;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("com.mcs.action.RECEIVE_SDK_MESSAGE"), 8192);
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            String str = it.next().serviceInfo.packageName;
            try {
                z = (context.getPackageManager().getApplicationInfo(str, 0).flags & 1) == 1;
                z2 = context.getPackageManager().getPackageUid(str, 0) == context.getPackageManager().getPackageUid("android", 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (z || z2) {
                return str;
            }
        }
        return null;
    }

    private void d(int i2, String str, JSONObject jSONObject) {
        synchronized (this.f1994a) {
            this.f1995b.startService(k(i2, str, jSONObject));
        }
    }

    public static void f(Context context, d82 d82Var) {
        v35.a(context, d82Var);
    }

    private synchronized void h(cy4 cy4Var) {
        if (cy4Var != null) {
            this.f1996c.add(cy4Var);
        }
    }

    private synchronized void i(t25 t25Var) {
        if (t25Var != null) {
            this.d.add(t25Var);
        }
    }

    private Intent k(int i2, String str, JSONObject jSONObject) {
        Intent intent = new Intent();
        intent.setAction(q());
        intent.setPackage(p());
        intent.putExtra("type", i2);
        JSONObject jSONObject2 = new JSONObject();
        try {
            Context context = this.f1995b;
            jSONObject2.putOpt("versionName", p65.f(context, context.getPackageName()));
            Context context2 = this.f1995b;
            jSONObject2.putOpt("versionCode", Integer.valueOf(p65.e(context2, context2.getPackageName())));
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.putOpt(next, jSONObject.get(next));
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            intent.putExtra("extra", jSONObject2.toString());
            throw th;
        }
        intent.putExtra("extra", jSONObject2.toString());
        intent.putExtra("params", str);
        intent.putExtra("appPackage", this.f1995b.getPackageName());
        intent.putExtra(Constants.KEY_APP_KEY, this.e);
        intent.putExtra("appSecret", this.f);
        intent.putExtra("registerID", this.g);
        intent.putExtra(Constants.KEY_SDK_VERSION, v());
        return intent;
    }

    private void m(int i2, JSONObject jSONObject) {
        d(i2, "", jSONObject);
    }

    public static b25 o() {
        return b.f1999a;
    }

    public static String v() {
        return "2.1.0";
    }

    private boolean w() {
        return this.f1995b != null;
    }

    public b25 b(Context context, boolean z) {
        this.f1995b = context.getApplicationContext();
        new nn4().a(this.f1995b);
        dy4.d(z);
        return this;
    }

    public void e(s70 s70Var, String str, int i2) {
        try {
            Intent intent = new Intent();
            intent.setAction(q());
            intent.setPackage(p());
            intent.putExtra("type", 12291);
            intent.putExtra("taskID", s70Var.d());
            intent.putExtra("appPackage", s70Var.a());
            intent.putExtra("messageID", s70Var.c());
            intent.putExtra("messageType", i2);
            intent.putExtra("eventID", str);
            this.f1995b.startService(intent);
        } catch (Exception e) {
            dy4.b("statisticMessage--Exception" + e.getMessage());
        }
    }

    public void g(Context context, String str, String str2, JSONObject jSONObject, xe1 xe1Var) {
        if (context == null) {
            if (xe1Var != null) {
                xe1Var.onRegister(-2, null);
                return;
            }
            return;
        }
        f(context, new d82(context.getPackageName(), "push_register", null));
        if (!r()) {
            if (xe1Var != null) {
                xe1Var.onRegister(-2, null);
            }
        } else {
            this.e = str;
            this.f = str2;
            this.f1995b = context.getApplicationContext();
            this.h = xe1Var;
            m(12289, jSONObject);
        }
    }

    public void j(String str) {
        this.g = str;
    }

    public void l(int i2) {
        Intent intentK = k(i2, "", null);
        this.f1995b.bindService(intentK, new a(intentK), 1);
    }

    public void n() {
        if (w()) {
            l(12313);
        } else {
            dy4.c("mcssdk---", "please call the register first!");
        }
    }

    public String p() {
        boolean z;
        if (l == null) {
            String strC = c(this.f1995b);
            if (strC == null) {
                l = p65.b(i);
                z = false;
            } else {
                l = strC;
                z = true;
            }
            m = z;
        }
        return l;
    }

    public String q() {
        if (l == null) {
            c(this.f1995b);
        }
        return m ? "com.mcs.action.RECEIVE_SDK_MESSAGE" : p65.b(j);
    }

    public boolean r() {
        String strP = p();
        return p65.c(this.f1995b, strP) && p65.e(this.f1995b, strP) >= 1019 && p65.d(this.f1995b, strP, "supportOpenPush");
    }

    public List<t25> s() {
        return this.d;
    }

    public List<cy4> t() {
        return this.f1996c;
    }

    public xe1 u() {
        return this.h;
    }
}
