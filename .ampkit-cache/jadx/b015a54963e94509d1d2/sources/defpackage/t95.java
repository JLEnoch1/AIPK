package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.downloadlib.j.j.xt;
import com.umeng.analytics.pro.bt;
import defpackage.az4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class t95 {
    private static String k = "";
    private static String l = "";
    private static String m = "";
    private static volatile t95 n;
    private Context d;
    public az4 f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f26424a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26425b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f26426c = false;
    private final List<Pair<xt, cg5>> e = new ArrayList();
    public final List<Object> g = new ArrayList();
    private final ServiceConnection h = new a();
    private String i = "";
    public final Object j = new Object();

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (t95.this.j) {
                t95.this.e(false);
                t95.this.f = az4.a.b(iBinder);
                t95.this.a();
                Iterator<Object> it = t95.this.g.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (t95.this.j) {
                t95.this.e(false);
                t95 t95Var = t95.this;
                t95Var.f = null;
                Iterator<Object> it = t95Var.g.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    private t95() {
    }

    public static t95 c() {
        if (n == null) {
            synchronized (t95.class) {
                if (n == null) {
                    n = new t95();
                }
            }
        }
        return n;
    }

    public void a() {
        for (Pair<xt, cg5> pair : this.e) {
            try {
                this.f.U((xt) pair.first, (cg5) pair.second);
            } catch (RemoteException e) {
                vl.j(e);
            }
        }
        this.e.clear();
    }

    public Intent b(Context context) {
        Intent intent = new Intent();
        intent.setAction(k);
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            return null;
        }
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            if (l.equals(str)) {
                ComponentName componentName = new ComponentName(str, str2);
                Intent intent2 = new Intent(intent);
                intent2.setComponent(componentName);
                return intent2;
            }
        }
        return null;
    }

    public void d(xt xtVar, cg5 cg5Var) {
        synchronized (this.j) {
            xtVar.e = m;
            if (TextUtils.isEmpty(xtVar.f)) {
                xtVar.f = this.i;
            }
            az4 az4Var = this.f;
            if (az4Var != null) {
                try {
                    az4Var.U(xtVar, cg5Var);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            } else if (g() || f(this.d, this.f26425b)) {
                this.e.add(Pair.create(xtVar, cg5Var));
            }
        }
    }

    public void e(boolean z) {
        this.f26426c = z;
    }

    public boolean f(Context context, boolean z) {
        if (TextUtils.isEmpty(k)) {
            JSONObject jSONObjectF = ij5.f();
            String strOptString = jSONObjectF.optString("s");
            k = iz4.b(jSONObjectF.optString("q"), strOptString);
            l = iz4.b(jSONObjectF.optString(bt.aF), strOptString);
            m = iz4.b(jSONObjectF.optString("w"), strOptString);
        }
        this.f26425b = z;
        if (context == null) {
            return true;
        }
        this.d = context.getApplicationContext();
        if (TextUtils.isEmpty(m)) {
            m = this.d.getPackageName();
        }
        if (this.f != null || g()) {
            return true;
        }
        return this.d.bindService(b(context), this.h, 33);
    }

    public boolean g() {
        return this.f26426c;
    }

    public void h() {
        if (this.f != null) {
            this.d.unbindService(this.h);
            this.f = null;
        }
        this.g.clear();
        this.e.clear();
    }
}
