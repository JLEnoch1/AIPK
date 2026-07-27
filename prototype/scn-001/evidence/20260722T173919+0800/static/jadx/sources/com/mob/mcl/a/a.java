package com.mob.mcl.a;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.mob.MobSDK;
import com.mob.apc.b;
import com.mob.mcl.MobMCL;
import com.mob.mcl.c.h;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.network.StringPart;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f13545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<String> f13546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f13547c;

    private a() {
    }

    public boolean b() {
        return this.f13546b != null && this.f13546b.size() > 0;
    }

    public static a a() {
        if (f13545a == null) {
            synchronized (a.class) {
                if (f13545a == null) {
                    f13545a = new a();
                }
            }
        }
        return f13545a;
    }

    public void b(String str, com.mob.apc.a aVar) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putString("data", str);
            aVar.e = bundle;
        }
    }

    public void a(Context context, b.InterfaceC0497b interfaceC0497b) {
        this.f13547c = MobMCL.SDK_TAG;
        com.mob.apc.b.a(context);
        boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
        com.mob.mcl.d.b.a().b("init apc, main p: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            com.mob.apc.b.a(this.f13547c, interfaceC0497b);
        }
    }

    public void a(final e<Void> eVar) {
        if (!h.b().j) {
            if (eVar != null) {
                eVar.a(null);
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
        com.mob.mcl.d.b.a().b("qy tp svc, main p: " + zIsInMainProcess);
        if (!zIsInMainProcess) {
            arrayList.add(MobSDK.getContext().getPackageName());
        }
        com.mob.apc.b.a(new e<List<String>>() { // from class: com.mob.mcl.a.a.1
            @Override // com.mob.tools.utils.e
            public void a(List<String> list) {
                Bundle bundle;
                arrayList.addAll(list);
                com.mob.mcl.d.b.a().b("qy : " + arrayList.toString());
                a.this.f13546b = new LinkedHashSet();
                for (String str : arrayList) {
                    com.mob.apc.a aVar = new com.mob.apc.a();
                    aVar.f13199a = 1;
                    try {
                        com.mob.mcl.d.b.a().b("sd apc mg : " + aVar.toString() + " to ->" + str);
                        com.mob.apc.a aVarA = com.mob.apc.b.a(1, str, a.this.f13547c, aVar, PushUIConfig.dismissTime);
                        if (aVarA != null && (bundle = aVarA.e) != null && aVarA.f13199a == 1 && bundle.getBoolean("isTcpAvailable")) {
                            a.this.f13546b.add(str);
                        }
                    } catch (Throwable th) {
                        com.mob.mcl.d.b.a().b("query tcp exp : " + th.getMessage());
                    }
                }
                com.mob.mcl.d.b.a().b("apc available pg : " + a.this.f13546b.toString());
                e eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.a(null);
                }
            }
        });
    }

    public com.mob.apc.a a(int i, Bundle bundle, String str, int i2) {
        try {
            com.mob.apc.a aVar = new com.mob.apc.a();
            aVar.f13199a = i;
            aVar.e = bundle;
            com.mob.mcl.d.b.a().b("apc fw mg : " + i + " " + aVar.toString() + " to ->" + str);
            return com.mob.apc.b.a(1, str, this.f13547c, aVar, i2);
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return null;
        }
    }

    public String a(String str, String str2, HashMap<String, String> map, StringPart stringPart, int i, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        Bundle bundle;
        if (b()) {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.addAll(this.f13546b);
            for (String str3 : arrayList) {
                com.mob.apc.a aVar = new com.mob.apc.a();
                aVar.f13199a = 2;
                aVar.e = b.a(str, str2, map, stringPart, i, networkTimeOut);
                try {
                    com.mob.mcl.d.b.a().b("apc sd mg : " + aVar.toString() + " to ->" + str3);
                    com.mob.apc.a aVarA = com.mob.apc.b.a(1, str3, this.f13547c, aVar, (long) networkTimeOut.readTimout);
                    if (aVarA != null && aVarA.f13199a == 2 && (bundle = aVarA.e) != null) {
                        com.mob.mcl.d.b.a().b("apc receive rp mg : " + bundle.getString("data"));
                        str = bundle.getString("data");
                        return str;
                    }
                    com.mob.mcl.d.b.a().b("apc receive rp : " + aVarA);
                } catch (Throwable th) {
                    com.mob.mcl.d.b.a().a(th);
                }
            }
            return null;
        }
        com.mob.mcl.d.b.a().a("apc list is null");
        return null;
    }

    public com.mob.apc.a a(String str, com.mob.apc.a aVar) {
        com.mob.mcl.d.b.a().a("apc received mg " + aVar + " from -> " + str);
        if (aVar == null) {
            return null;
        }
        com.mob.apc.a aVar2 = new com.mob.apc.a();
        aVar2.f13199a = aVar.f13199a;
        int i = aVar.f13199a;
        if (i == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isTcpAvailable", h.b().e());
            aVar2.e = bundle;
            return aVar2;
        }
        if (i == 2) {
            aVar2.d = b.a(aVar.e);
            return aVar2;
        }
        if (i == 9004) {
            return aVar2;
        }
        return null;
    }
}
