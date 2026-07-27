package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.xiaomi.push.Cif;
import com.xiaomi.push.bg;
import com.xiaomi.push.bl;
import com.xiaomi.push.cy;
import com.xiaomi.push.el;
import com.xiaomi.push.hf;
import com.xiaomi.push.hg;
import com.xiaomi.push.hj;
import com.xiaomi.push.hk;
import com.xiaomi.push.hp;
import com.xiaomi.push.hs;
import com.xiaomi.push.ib;
import com.xiaomi.push.ie;
import com.xiaomi.push.il;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.service.az;
import com.xiaomi.push.service.bc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static an f19220a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ArrayList<a> f209a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f19221b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f210a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f212a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f213a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f217a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f216a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19222c = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Intent f211a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Integer f214a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f215a = null;

    static class a<T extends iq<T, ?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        hf f19223a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        T f218a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f219a;

        a() {
        }
    }

    private an(Context context) {
        this.f217a = false;
        this.f212a = null;
        this.f210a = context.getApplicationContext();
        this.f217a = m177c();
        f19221b = m178d();
        this.f212a = new ao(this, Looper.getMainLooper());
        if (com.xiaomi.push.l.m675a(context)) {
            com.xiaomi.push.service.d.a(new ap(this));
        }
        Intent intentB = b();
        if (intentB != null) {
            b(intentB);
        }
    }

    private synchronized int a() {
        return this.f210a.getSharedPreferences("mipush_extra", 0).getInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, -1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private Intent m172a() {
        return (!m182a() || "com.xiaomi.xmsf".equals(this.f210a.getPackageName())) ? e() : d();
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    public static synchronized an a(Context context) {
        if (f19220a == null) {
            f19220a = new an(context);
        }
        return f19220a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m175a() {
        try {
            return this.f210a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, at atVar, boolean z, HashMap<String, String> map) {
        ie ieVar;
        String str2;
        if (b.m189a(this.f210a).m196b() && bg.b(this.f210a)) {
            ie ieVar2 = new ie();
            ieVar2.a(true);
            Intent intentM172a = m172a();
            if (TextUtils.isEmpty(str)) {
                str = com.xiaomi.push.service.at.a();
                ieVar2.a(str);
                ieVar = z ? new ie(str, true) : null;
                synchronized (ae.class) {
                    ae.a(this.f210a).m168a(str);
                }
            } else {
                ieVar2.a(str);
                ieVar = z ? new ie(str, true) : null;
            }
            switch (as.f19228a[atVar.ordinal()]) {
                case 1:
                    hp hpVar = hp.DisablePushMessage;
                    ieVar2.c(hpVar.f652a);
                    ieVar.c(hpVar.f652a);
                    if (map != null) {
                        ieVar2.a(map);
                        ieVar.a(map);
                    }
                    str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                    intentM172a.setAction(str2);
                    break;
                case 2:
                    hp hpVar2 = hp.EnablePushMessage;
                    ieVar2.c(hpVar2.f652a);
                    ieVar.c(hpVar2.f652a);
                    if (map != null) {
                        ieVar2.a(map);
                        ieVar.a(map);
                    }
                    str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                    intentM172a.setAction(str2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    ieVar2.c(hp.ThirdPartyRegUpdate.f652a);
                    if (map != null) {
                        ieVar2.a(map);
                    }
                    break;
            }
            com.xiaomi.channel.commonutils.logger.b.e("type:" + atVar + ", " + str);
            ieVar2.b(b.m189a(this.f210a).m190a());
            ieVar2.d(this.f210a.getPackageName());
            hf hfVar = hf.Notification;
            a(ieVar2, hfVar, false, (hs) null);
            if (z) {
                ieVar.b(b.m189a(this.f210a).m190a());
                ieVar.d(this.f210a.getPackageName());
                Context context = this.f210a;
                byte[] bArrA = ip.a(ah.a(context, ieVar, hfVar, false, context.getPackageName(), b.m189a(this.f210a).m190a()));
                if (bArrA != null) {
                    cy.a(this.f210a.getPackageName(), this.f210a, ieVar, hfVar, bArrA.length);
                    intentM172a.putExtra("mipush_payload", bArrA);
                    intentM172a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    intentM172a.putExtra("mipush_app_id", b.m189a(this.f210a).m190a());
                    intentM172a.putExtra("mipush_app_token", b.m189a(this.f210a).b());
                    c(intentM172a);
                }
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 19;
            int iOrdinal = atVar.ordinal();
            messageObtain.obj = str;
            messageObtain.arg1 = iOrdinal;
            this.f212a.sendMessageDelayed(messageObtain, PushUIConfig.dismissTime);
        }
    }

    private Intent b() {
        if (!"com.xiaomi.xmsf".equals(this.f210a.getPackageName())) {
            return c();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel xmsf create own channel");
        return e();
    }

    private void b(Intent intent) {
        try {
            if (com.xiaomi.push.l.m674a() || Build.VERSION.SDK_INT < 26) {
                this.f210a.startService(intent);
            } else {
                d(intent);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private Intent c() {
        if (m182a()) {
            com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start miui china channel");
            return d();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start  own channel");
        return e();
    }

    private synchronized void c(int i) {
        this.f210a.getSharedPreferences("mipush_extra", 0).edit().putInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, i).commit();
    }

    private void c(Intent intent) {
        com.xiaomi.push.service.aq aqVarA = com.xiaomi.push.service.aq.a(this.f210a);
        int iA = hk.ServiceBootMode.a();
        hg hgVar = hg.START;
        int iA2 = aqVarA.a(iA, hgVar.a());
        int iA3 = a();
        hg hgVar2 = hg.BIND;
        boolean z = iA2 == hgVar2.a() && f19221b;
        int iA4 = z ? hgVar2.a() : hgVar.a();
        if (iA4 != iA3) {
            m183a(iA4);
        }
        if (z) {
            d(intent);
        } else {
            b(intent);
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m177c() {
        try {
            PackageInfo packageInfo = this.f210a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    private Intent d() {
        Intent intent = new Intent();
        String packageName = this.f210a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m175a());
        intent.putExtra("mipush_app_package", packageName);
        f();
        return intent;
    }

    private synchronized void d(Intent intent) {
        if (this.f19222c) {
            Message messageA = a(intent);
            if (this.f216a.size() >= 50) {
                this.f216a.remove(0);
            }
            this.f216a.add(messageA);
            return;
        }
        if (this.f213a == null) {
            this.f210a.bindService(intent, new ar(this), 1);
            this.f19222c = true;
            this.f216a.clear();
            this.f216a.add(a(intent));
        } else {
            try {
                this.f213a.send(a(intent));
            } catch (RemoteException unused) {
                this.f213a = null;
                this.f19222c = false;
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m178d() {
        if (m182a()) {
            try {
                return this.f210a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private Intent e() {
        Intent intent = new Intent();
        String packageName = this.f210a.getPackageName();
        g();
        intent.setComponent(new ComponentName(this.f210a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m179e() {
        String packageName = this.f210a.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f210a.getApplicationInfo().flags & 1) != 0;
    }

    private void f() {
        try {
            PackageManager packageManager = this.f210a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f210a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    private void g() {
        try {
            PackageManager packageManager = this.f210a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f210a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m180a() {
        b(m172a());
    }

    public void a(int i) {
        Intent intentM172a = m172a();
        intentM172a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM172a.putExtra(az.A, this.f210a.getPackageName());
        intentM172a.putExtra(az.B, i);
        c(intentM172a);
    }

    void a(int i, String str) {
        Intent intentM172a = m172a();
        intentM172a.setAction("com.xiaomi.mipush.thirdparty");
        intentM172a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        intentM172a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        b(intentM172a);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m181a(Intent intent) {
        intent.fillIn(m172a(), 24);
        c(intent);
    }

    public final void a(hj hjVar) {
        Intent intentM172a = m172a();
        byte[] bArrA = ip.a(hjVar);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        intentM172a.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        intentM172a.putExtra("mipush_payload", bArrA);
        b(intentM172a);
    }

    public final void a(Cif cif, boolean z) {
        el.a(this.f210a.getApplicationContext()).a(this.f210a.getPackageName(), "E100003", cif.a(), 6001, null);
        this.f211a = null;
        b.m189a(this.f210a).f224a = cif.a();
        Intent intentM172a = m172a();
        byte[] bArrA = ip.a(ah.a(this.f210a, cif, hf.Registration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("register fail, because msgBytes is null.");
            return;
        }
        intentM172a.setAction("com.xiaomi.mipush.REGISTER_APP");
        intentM172a.putExtra("mipush_app_id", b.m189a(this.f210a).m190a());
        intentM172a.putExtra("mipush_payload", bArrA);
        intentM172a.putExtra("mipush_session", this.f215a);
        intentM172a.putExtra("mipush_env_chanage", z);
        intentM172a.putExtra("mipush_env_type", b.m189a(this.f210a).a());
        if (bg.b(this.f210a) && m185b()) {
            c(intentM172a);
        } else {
            this.f211a = intentM172a;
        }
    }

    public final void a(il ilVar) {
        byte[] bArrA = ip.a(ah.a(this.f210a, ilVar, hf.UnRegistration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent intentM172a = m172a();
        intentM172a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        intentM172a.putExtra("mipush_app_id", b.m189a(this.f210a).m190a());
        intentM172a.putExtra("mipush_payload", bArrA);
        c(intentM172a);
    }

    public final <T extends iq<T, ?>> void a(T t, hf hfVar, hs hsVar) {
        a(t, hfVar, !hfVar.equals(hf.Registration), hsVar);
    }

    public <T extends iq<T, ?>> void a(T t, hf hfVar, boolean z) {
        a aVar = new a();
        aVar.f218a = t;
        aVar.f19223a = hfVar;
        aVar.f219a = z;
        ArrayList<a> arrayList = f209a;
        synchronized (arrayList) {
            arrayList.add(aVar);
            if (arrayList.size() > 10) {
                arrayList.remove(0);
            }
        }
    }

    public final <T extends iq<T, ?>> void a(T t, hf hfVar, boolean z, hs hsVar) {
        a(t, hfVar, z, true, hsVar, true);
    }

    public final <T extends iq<T, ?>> void a(T t, hf hfVar, boolean z, hs hsVar, boolean z2) {
        a(t, hfVar, z, true, hsVar, z2);
    }

    public final <T extends iq<T, ?>> void a(T t, hf hfVar, boolean z, boolean z2, hs hsVar, boolean z3) {
        a(t, hfVar, z, z2, hsVar, z3, this.f210a.getPackageName(), b.m189a(this.f210a).m190a());
    }

    public final <T extends iq<T, ?>> void a(T t, hf hfVar, boolean z, boolean z2, hs hsVar, boolean z3, String str, String str2) {
        a(t, hfVar, z, z2, hsVar, z3, str, str2, true);
    }

    public final <T extends iq<T, ?>> void a(T t, hf hfVar, boolean z, boolean z2, hs hsVar, boolean z3, String str, String str2, boolean z4) {
        if (!b.m189a(this.f210a).m198c()) {
            if (z2) {
                a(t, hfVar, z);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m148a("drop the message before initialization.");
                return;
            }
        }
        Context context = this.f210a;
        ib ibVarA = z4 ? ah.a(context, t, hfVar, z, str, str2) : ah.b(context, t, hfVar, z, str, str2);
        if (hsVar != null) {
            ibVarA.a(hsVar);
        }
        byte[] bArrA = ip.a(ibVarA);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("send message fail, because msgBytes is null.");
            return;
        }
        cy.a(this.f210a.getPackageName(), this.f210a, t, hfVar, bArrA.length);
        Intent intentM172a = m172a();
        intentM172a.setAction("com.xiaomi.mipush.SEND_MESSAGE");
        intentM172a.putExtra("mipush_payload", bArrA);
        intentM172a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
        c(intentM172a);
    }

    public final void a(String str, at atVar, e eVar) {
        ae.a(this.f210a).a(atVar, "syncing");
        a(str, atVar, false, i.a(this.f210a, eVar));
    }

    public void a(String str, String str2) {
        Intent intentM172a = m172a();
        intentM172a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM172a.putExtra(az.A, this.f210a.getPackageName());
        intentM172a.putExtra(az.F, str);
        intentM172a.putExtra(az.G, str2);
        c(intentM172a);
    }

    public final void a(boolean z) {
        a(z, (String) null);
    }

    public final void a(boolean z, String str) {
        at atVar;
        ae aeVarA;
        at atVar2;
        if (z) {
            ae aeVarA2 = ae.a(this.f210a);
            atVar = at.DISABLE_PUSH;
            aeVarA2.a(atVar, "syncing");
            aeVarA = ae.a(this.f210a);
            atVar2 = at.ENABLE_PUSH;
        } else {
            ae aeVarA3 = ae.a(this.f210a);
            atVar = at.ENABLE_PUSH;
            aeVarA3.a(atVar, "syncing");
            aeVarA = ae.a(this.f210a);
            atVar2 = at.DISABLE_PUSH;
        }
        aeVarA.a(atVar2, "");
        a(str, atVar, true, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m182a() {
        return this.f217a && 1 == b.m189a(this.f210a).a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m183a(int i) {
        if (!b.m189a(this.f210a).m196b()) {
            return false;
        }
        c(i);
        ie ieVar = new ie();
        ieVar.a(com.xiaomi.push.service.at.a());
        ieVar.b(b.m189a(this.f210a).m190a());
        ieVar.d(this.f210a.getPackageName());
        ieVar.c(hp.ClientABTest.f652a);
        HashMap map = new HashMap();
        ieVar.f793a = map;
        map.put("boot_mode", i + "");
        a(this.f210a).a(ieVar, hf.Notification, false, (hs) null);
        return true;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m184b() {
        Intent intentM172a = m172a();
        intentM172a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        c(intentM172a);
    }

    public void b(int i) {
        Intent intentM172a = m172a();
        intentM172a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM172a.putExtra(az.A, this.f210a.getPackageName());
        intentM172a.putExtra(az.C, i);
        intentM172a.putExtra(az.E, bl.b(this.f210a.getPackageName() + i));
        c(intentM172a);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m185b() {
        if (!m182a() || !m179e()) {
            return true;
        }
        if (this.f214a == null) {
            Integer numValueOf = Integer.valueOf(bc.a(this.f210a).a());
            this.f214a = numValueOf;
            if (numValueOf.intValue() == 0) {
                this.f210a.getContentResolver().registerContentObserver(bc.a(this.f210a).m746a(), false, new aq(this, new Handler(Looper.getMainLooper())));
            }
        }
        return this.f214a.intValue() != 0;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m186c() {
        Intent intent = this.f211a;
        if (intent != null) {
            c(intent);
            this.f211a = null;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m187d() {
        ArrayList<a> arrayList = f209a;
        synchronized (arrayList) {
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            for (a aVar : arrayList) {
                a(aVar.f218a, aVar.f19223a, aVar.f219a, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f209a.clear();
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public void m188e() {
        Intent intentM172a = m172a();
        intentM172a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM172a.putExtra(az.A, this.f210a.getPackageName());
        intentM172a.putExtra(az.E, bl.b(this.f210a.getPackageName()));
        c(intentM172a);
    }
}
