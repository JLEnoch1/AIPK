package com.mob.mgs.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.mob.MobSDK;
import com.mob.apc.b;
import com.mob.commons.j;
import com.mob.commons.u;
import com.mob.elp.MobELP;
import com.mob.mcl.MobMCL;
import com.mob.mcl.a;
import com.mob.mgs.MobMGS;
import com.mob.tools.MobLog;
import com.mob.tools.utils.ActivityTracker;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.ResHelper;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class c implements b.a, b.InterfaceC0497b, b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f13647a = {"com.mob.intent.MOB_GUARD_SERVICE", "com.mob.intent.MOB_ID_SERVICE"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f13648b = {"com.mob.guard.MobGuardPullUpService", "com.mob.id.MobIDService"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f13649c = {"com.mob.guard.MobTranPullUpActivity", "com.mob.id.MobIDActivity"};
    private static c d = new c();
    private static AtomicBoolean e = new AtomicBoolean(false);
    private boolean m;
    private boolean n;
    private ExecutorService f = Executors.newSingleThreadExecutor();
    private String g = null;
    private boolean h = false;
    private int i = 0;
    private int j = 0;
    private List<HashMap<String, Object>> k = null;
    private HashMap<String, Integer> l = null;
    private Context o = MobSDK.getContext();

    /* JADX INFO: renamed from: com.mob.mgs.impl.c$6, reason: invalid class name */
    class AnonymousClass6 extends com.mob.tools.utils.e<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mob.tools.utils.e f13679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f13680c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        AnonymousClass6(String str, com.mob.tools.utils.e eVar, int i, String str2, String str3) {
            this.f13678a = str;
            this.f13679b = eVar;
            this.f13680c = i;
            this.d = str2;
            this.e = str3;
        }

        @Override // com.mob.tools.utils.e
        public void a(Boolean bool) {
            e.a().a("[GD]target: " + this.f13678a + ", isLv: " + bool);
            if (bool.booleanValue()) {
                com.mob.tools.utils.e eVar = this.f13679b;
                if (eVar != null) {
                    eVar.a(new HashMap());
                    return;
                }
                return;
            }
            if (c.this.l == null) {
                c.this.a(new com.mob.tools.utils.e<List<HashMap<String, String>>>() { // from class: com.mob.mgs.impl.c.6.1
                    @Override // com.mob.tools.utils.e
                    public void a(List<HashMap<String, String>> list) {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        if (anonymousClass6.f13679b != null) {
                            c.this.b(anonymousClass6.f13680c, anonymousClass6.f13678a, anonymousClass6.d, anonymousClass6.e, new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.mgs.impl.c.6.1.1
                                @Override // com.mob.tools.utils.e
                                public void a(HashMap<String, Object> map) {
                                    AnonymousClass6.this.f13679b.a(map);
                                }
                            });
                        }
                    }
                });
            } else if (this.f13679b != null) {
                c.this.b(this.f13680c, this.f13678a, this.d, this.e, new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.mgs.impl.c.6.2
                    @Override // com.mob.tools.utils.e
                    public void a(HashMap<String, Object> map) {
                        AnonymousClass6.this.f13679b.a(map);
                    }
                });
            }
        }
    }

    private c() {
        ActivityTracker.getInstance(MobSDK.getContext()).addTracker(com.mob.mcl.a.a(new a.C0504a() { // from class: com.mob.mgs.impl.c.1
            @Override // com.mob.mcl.a.C0504a
            public void a() {
                if (c.this.m) {
                    c.this.a((String) null, true);
                }
            }
        }));
    }

    private void f() {
        try {
            if (e.compareAndSet(false, true)) {
                MobSDK.init(MobSDK.getContext());
                com.mob.apc.b.a(MobSDK.getContext());
                String strF = f.a().f();
                try {
                    MobELP.init(strF);
                } catch (Throwable unused) {
                    e.a().a("No [MobELP] module.");
                }
                com.mob.apc.b.a(MobMGS.MGS_TAG, this);
                com.mob.apc.b.a((b.c) this);
                com.mob.apc.b.a((b.a) this);
                MobMCL.initMCLink(MobSDK.getContext(), u.a(), strF);
                MobMCL.getSuid();
                e.a().a("[Guard] init guardId:" + MobMCL.getSuid() + ", time: " + MobMCL.getCreateSuidTime());
            }
        } catch (Throwable th) {
            e.a().b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Bundle bundle;
        e.a().a("[Guard] syncId upPkgList: " + this.k);
        List<HashMap<String, Object>> list = this.k;
        if (list == null || list.size() == 0) {
            return;
        }
        String suid = MobMCL.getSuid();
        long createSuidTime = MobMCL.getCreateSuidTime();
        Iterator<HashMap<String, Object>> it = this.k.iterator();
        String str = suid;
        while (it.hasNext()) {
            com.mob.apc.a aVarA = null;
            String str2 = (String) ResHelper.forceCast(it.next().get("pkg"), null);
            com.mob.apc.a aVar = new com.mob.apc.a();
            aVar.f13199a = 1001;
            try {
                aVarA = com.mob.apc.b.a(1, str2, MobMGS.MGS_TAG, aVar, PushUIConfig.dismissTime);
            } catch (Throwable th) {
                e.a().b(th);
            }
            e.a().a("[Guard] syncId getClientIDs sendAPCMessage pkg: " + str2 + ", response:" + aVarA);
            if (aVarA != null && (bundle = aVarA.e) != null) {
                String string = bundle.getString("guardId");
                long j = bundle.getLong("timestamp");
                if (!TextUtils.isEmpty(string) && j > 0 && j < createSuidTime) {
                    str = string;
                    createSuidTime = j;
                }
            }
        }
        e.a().a("[Guard] syncId update guardId :" + str + ", oldId: " + suid);
        if (!str.equals(suid)) {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            MobMCL.syncSuid(str, createSuidTime, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.16
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    linkedBlockingQueue.offer(bool);
                }
            });
            try {
                ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
            } catch (Throwable th2) {
                MobLog.getInstance().d(th2);
            }
        }
        a(str, createSuidTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        try {
            String string = Settings.Secure.getString(MobSDK.getContext().getContentResolver(), "app_lock_list");
            if (!TextUtils.isEmpty(string)) {
                for (String str2 : string.split(";")) {
                    if (str2 != null && str2.equals(str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void d() {
        if (this.h) {
            g();
        }
    }

    public void b() throws Throwable {
        f();
        if (!MobMGS.getDS()) {
            e.a().a("DS off");
        } else {
            DH.requester(MobSDK.getContext()).getAInfoForPkg(MobSDK.getContext().getPackageName(), 128).request(new DH.DHResponder() { // from class: com.mob.mgs.impl.c.9
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    Bundle bundle;
                    Object obj;
                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                    String strValueOf = null;
                    if (aInfoForPkg != null && (bundle = aInfoForPkg.metaData) != null && !bundle.isEmpty() && (obj = bundle.get("disable_mob_a_guard")) != null) {
                        strValueOf = String.valueOf(obj);
                    }
                    e.a().a("[Guard] run disable_mob_a_guard:" + strValueOf);
                    if (RequestConstant.TRUE.equals(strValueOf)) {
                        return;
                    }
                    com.mob.commons.b.a("cd", "221111", 0L);
                    boolean zB = j.a().b();
                    e.a().a("[EC] isClear init: " + zB);
                    if (zB) {
                        boolean z = ((Integer) com.mob.commons.b.a("all", 1, 0L)).intValue() == 1;
                        e.a().a("als on: " + z);
                        if (z) {
                            c.this.b(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.9.1
                                @Override // com.mob.tools.utils.e
                                public void a(Boolean bool) {
                                    try {
                                        e.a().a("[GD] checkAndInitGuardParams:" + bool);
                                        if (bool.booleanValue()) {
                                            if (c.this.c()) {
                                                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                                                e.a().a("[GD] registerServerSocket");
                                                a.a().a(linkedBlockingQueue);
                                                boolean zBooleanValue = ((Boolean) linkedBlockingQueue.take()).booleanValue();
                                                e.a().a("[GD] registerServerSocket: " + zBooleanValue);
                                                if (zBooleanValue) {
                                                    c cVar = c.this;
                                                    cVar.a(cVar.h, (String) null);
                                                    if (c.this.h) {
                                                        Thread.sleep(500L);
                                                        c.this.g();
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            e.a().a("[Guard] registerClientSocket");
                                            a.a().b();
                                        }
                                    } catch (Throwable th) {
                                        MobLog.getInstance().d(th);
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    public boolean c() {
        return this.j == 1;
    }

    public static c a() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.mob.tools.utils.e<List<HashMap<String, String>>> eVar) {
        final ArrayList arrayList = new ArrayList();
        try {
            final String packageName = MobSDK.getContext().getPackageName();
            final HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            DH.RequestBuilder requestBuilderQueryIntentServices = null;
            int i = 0;
            while (true) {
                String[] strArr = f13647a;
                if (i >= strArr.length) {
                    break;
                }
                ReflectHelper.importClass("android.content.Intent");
                Intent intent = (Intent) ReflectHelper.newInstance("Intent", strArr[i]);
                if (requestBuilderQueryIntentServices == null) {
                    requestBuilderQueryIntentServices = DH.requester(MobSDK.getContext());
                }
                requestBuilderQueryIntentServices = requestBuilderQueryIntentServices.queryIntentServices(intent, 0);
                i++;
            }
            if (requestBuilderQueryIntentServices != null) {
                requestBuilderQueryIntentServices.request(new DH.DHResponder() { // from class: com.mob.mgs.impl.c.10
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        for (int i2 = 0; i2 < c.f13647a.length; i2++) {
                            try {
                                List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(i2);
                                if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                                    arrayList2.addAll(listQueryIntentServices);
                                }
                            } catch (Throwable th) {
                                MobLog.getInstance().d(th);
                                com.mob.tools.utils.e eVar2 = eVar;
                                if (eVar2 != null) {
                                    eVar2.a(arrayList);
                                    return;
                                }
                                return;
                            }
                        }
                        c.this.l = new HashMap();
                        if (arrayList2 == null || c.this.l == null) {
                            com.mob.tools.utils.e eVar3 = eVar;
                            if (eVar3 != null) {
                                eVar3.a(arrayList);
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList3 = new ArrayList();
                        DH.RequestBuilder mpfof = null;
                        for (ResolveInfo resolveInfo : arrayList2) {
                            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                            if (serviceInfo.exported && !packageName.equals(serviceInfo.packageName)) {
                                if (mpfof == null) {
                                    mpfof = DH.requester(MobSDK.getContext());
                                }
                                mpfof = mpfof.getMpfof(true, resolveInfo.serviceInfo.packageName, 128);
                                arrayList3.add(resolveInfo.serviceInfo.packageName);
                            }
                        }
                        if (mpfof != null) {
                            mpfof.request(new DH.DHResponder() { // from class: com.mob.mgs.impl.c.10.1
                                @Override // com.mob.tools.utils.DH.DHResponder
                                public void onResponse(DH.DHResponse dHResponse2) {
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        try {
                                            int i4 = 1;
                                            ApplicationInfo applicationInfoA = com.mob.tools.c.a(dHResponse2.getMpfof(i3), (String) arrayList3.get(i3));
                                            Bundle bundle = applicationInfoA != null ? applicationInfoA.metaData : null;
                                            if (bundle != null && !bundle.isEmpty()) {
                                                Object obj = bundle.get("mob_id_ver");
                                                if (obj == null) {
                                                    obj = bundle.get("mob_guard_version");
                                                    i4 = 0;
                                                }
                                                if (obj != null) {
                                                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                                    if (!hashSet.contains(((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName)) {
                                                        AnonymousClass10 anonymousClass102 = AnonymousClass10.this;
                                                        if (!c.this.c(((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName)) {
                                                            AnonymousClass10 anonymousClass103 = AnonymousClass10.this;
                                                            hashSet.add(((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName);
                                                            String strValueOf = String.valueOf(obj);
                                                            HashMap map = new HashMap();
                                                            map.put("appPackage", ((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName);
                                                            map.put("targetVer", strValueOf);
                                                            arrayList.add(map);
                                                            c.this.l.put(((ResolveInfo) arrayList2.get(i3)).serviceInfo.packageName, Integer.valueOf(i4));
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            MobLog.getInstance().d(th2);
                                            AnonymousClass10 anonymousClass104 = AnonymousClass10.this;
                                            com.mob.tools.utils.e eVar4 = eVar;
                                            if (eVar4 != null) {
                                                eVar4.a(arrayList);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    AnonymousClass10 anonymousClass105 = AnonymousClass10.this;
                                    com.mob.tools.utils.e eVar5 = eVar;
                                    if (eVar5 != null) {
                                        eVar5.a(arrayList);
                                    }
                                }
                            });
                        }
                    }
                });
            } else if (eVar != null) {
                eVar.a(arrayList);
            }
        } catch (Throwable th) {
            e.a().b(th);
            if (eVar != null) {
                eVar.a(arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final com.mob.tools.utils.e<Boolean> eVar) {
        a(new com.mob.tools.utils.e<List<HashMap<String, String>>>() { // from class: com.mob.mgs.impl.c.11
            @Override // com.mob.tools.utils.e
            public void a(List<HashMap<String, String>> list) {
                com.mob.tools.utils.e eVar2;
                Boolean boolValueOf;
                boolean z;
                try {
                    e.a().a("[GD] avlb uplv tg: " + list);
                    HashMap map = (HashMap) d.a(list, MobMCL.getSuid(), MobMGS.getDS());
                    e.a().a("[GD] gd resp:" + map);
                    z = false;
                    if (map != null && !map.isEmpty()) {
                        c.this.g = (String) ResHelper.forceCast(map.get("workId"), null);
                        c.this.h = ((Boolean) ResHelper.forceCast(map.get("syncIdState"), Boolean.FALSE)).booleanValue();
                        c.this.j = ((Integer) ResHelper.forceCast(map.get("asMaster"), 0)).intValue();
                        c.this.i = ((Integer) ResHelper.forceCast(map.get("pollTotal"), 0)).intValue();
                        c.this.k = (List) map.get("pkgList");
                        z = true;
                    }
                    eVar2 = eVar;
                } catch (Throwable th) {
                    try {
                        e.a().b(th);
                        eVar2 = eVar;
                        if (eVar2 == null) {
                            return;
                        } else {
                            boolValueOf = Boolean.FALSE;
                        }
                    } catch (Throwable th2) {
                        com.mob.tools.utils.e eVar3 = eVar;
                        if (eVar3 != null) {
                            eVar3.a(Boolean.FALSE);
                        }
                        throw th2;
                    }
                }
                if (eVar2 != null) {
                    boolValueOf = Boolean.valueOf(z);
                    eVar2.a(boolValueOf);
                }
            }
        });
    }

    public void b(String str) {
        e.a().a("[Guard] syncId newClientPkg : " + str + " syncIdFailed : " + this.n);
        if (this.n) {
            this.f.execute(new Runnable() { // from class: com.mob.mgs.impl.c.15
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.n) {
                        c.this.d();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, final String str, String str2, String str3, final com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        final HashMap<String, Object> map = new HashMap<>();
        try {
            ComponentName componentName = new ComponentName(str, f13649c[((Integer) ResHelper.forceCast(this.l.get(str), 0)).intValue()]);
            Intent intent = new Intent();
            intent.addFlags(411041792);
            intent.setComponent(componentName);
            intent.putExtra("workId", str2);
            intent.putExtra("duid", str3);
            intent.putExtra("appkey", u.a());
            intent.putExtra("pkg", MobSDK.getContext().getPackageName());
            intent.putExtra("guardId", MobMCL.getSuid());
            intent.putExtra("busType", i);
            long jCurrentTimeMillis = System.currentTimeMillis();
            map.put("startActivityTime", Long.valueOf(jCurrentTimeMillis));
            MobSDK.getContext().startActivity(intent);
            map.put("startActivityDuration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            Thread.sleep(320L);
            a(MobSDK.getContext(), str, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.7
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    e.a().a("[GD] stAct rst. pkg: " + str + ", lv: " + bool);
                    if (bool.booleanValue()) {
                        map.put("executeResult", com.taobao.agoo.a.a.b.JSON_SUCCESS);
                    } else {
                        map.put("executeResult", "uncertain");
                    }
                    com.mob.tools.utils.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(map);
                    }
                }
            });
        } catch (Throwable th) {
            e.a().a(th);
            e.a().a("[GD] stAct rst.  pkg: " + str + ", exception: " + th.getMessage());
            map.put("executeResult", "fail");
            if (eVar != null) {
                eVar.a(map);
            }
        }
    }

    public void a(final String str, final boolean z) {
        this.f.execute(new Runnable() { // from class: com.mob.mgs.impl.c.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(200L);
                    c.this.a(false, str);
                    if (z) {
                        Thread.sleep(500L);
                        c.this.d();
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0161 A[Catch: all -> 0x0209, TryCatch #0 {all -> 0x0209, blocks: (B:3:0x000a, B:6:0x002d, B:8:0x0034, B:9:0x003a, B:12:0x0065, B:13:0x0070, B:15:0x0076, B:18:0x009e, B:21:0x00aa, B:24:0x00b7, B:27:0x00ef, B:29:0x00f7, B:37:0x0131, B:39:0x0161, B:41:0x019c, B:43:0x01a5, B:45:0x01ad, B:46:0x01b0, B:48:0x01cc, B:47:0x01bd, B:33:0x011f, B:35:0x012b, B:49:0x01e0, B:51:0x01ff), top: B:56:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01bd A[Catch: all -> 0x0209, TryCatch #0 {all -> 0x0209, blocks: (B:3:0x000a, B:6:0x002d, B:8:0x0034, B:9:0x003a, B:12:0x0065, B:13:0x0070, B:15:0x0076, B:18:0x009e, B:21:0x00aa, B:24:0x00b7, B:27:0x00ef, B:29:0x00f7, B:37:0x0131, B:39:0x0161, B:41:0x019c, B:43:0x01a5, B:45:0x01ad, B:46:0x01b0, B:48:0x01cc, B:47:0x01bd, B:33:0x011f, B:35:0x012b, B:49:0x01e0, B:51:0x01ff), top: B:56:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(boolean z, String str) {
        ArrayList arrayList;
        boolean zBooleanValue;
        Boolean bool;
        int i;
        HashMap map;
        int i2;
        try {
            boolean zB = j.a().b();
            e.a().a("[EC] isClear upl: " + zB);
            if (zB) {
                int i3 = 0;
                this.m = false;
                int size = this.i;
                if (z) {
                    size = this.k.size();
                }
                e.a().a("[GD] uplvapp whole: " + z + ", alwup: " + size + ", frm: " + this.k);
                if (size == 0) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (HashMap<String, Object> map2 : this.k) {
                    String str2 = (String) ResHelper.forceCast(map2.get("pkg"), null);
                    int iIntValue = ((Integer) ResHelper.forceCast(map2.get("times"), Integer.valueOf(i3))).intValue();
                    if (str2 != null) {
                        HashMap map3 = new HashMap();
                        map3.put("pkg", str2);
                        if (iIntValue <= 0) {
                            map3.put("executeResult", "ooo");
                            arrayList2.add(map3);
                        } else {
                            if (size <= 0) {
                                break;
                            }
                            int i4 = size - 1;
                            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                            int iA = a.a().a(str2, linkedBlockingQueue);
                            e.a().a("[GD] sendAliveCheckMessage appStatus: " + iA + ", whole: " + z);
                            if (iA == 0 && !z) {
                                if (!str2.equals(str)) {
                                    final LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
                                    a(MobSDK.getContext(), str2, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.13
                                        @Override // com.mob.tools.utils.e
                                        public void a(Boolean bool2) {
                                            linkedBlockingQueue2.offer(bool2);
                                        }
                                    });
                                    arrayList = arrayList2;
                                    zBooleanValue = ((Boolean) linkedBlockingQueue2.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                                }
                                e.a().a("[GD] Proc gd. pkgName: " + str2 + ", islv: " + zBooleanValue + ", times: " + iIntValue + ", alwup: " + i4);
                                if (zBooleanValue) {
                                    final LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
                                    i = i4;
                                    map = map3;
                                    a(2000, str2, this.g, f.a().f(), new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.mgs.impl.c.14
                                        @Override // com.mob.tools.utils.e
                                        public void a(HashMap<String, Object> map4) {
                                            linkedBlockingQueue3.offer(map4);
                                        }
                                    });
                                    HashMap map4 = (HashMap) linkedBlockingQueue3.poll(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS);
                                    if ("uncertain".equals(map4.get("executeResult") != null ? (String) map4.get("executeResult") : null)) {
                                        this.m = true;
                                    }
                                    map.putAll(map4);
                                    i2 = iIntValue - 1;
                                    map2.put("times", Integer.valueOf(i2));
                                } else {
                                    i = i4;
                                    map = map3;
                                    map.put("executeResult", "alive");
                                    i2 = iIntValue;
                                }
                                map.put("remainCount", Integer.valueOf(i2));
                                ArrayList arrayList3 = arrayList;
                                arrayList3.add(map);
                                arrayList2 = arrayList3;
                                size = i;
                                i3 = 0;
                            }
                            arrayList = arrayList2;
                            zBooleanValue = (iA != 1 || (bool = (Boolean) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS)) == null) ? false : bool.booleanValue();
                            e.a().a("[GD] Proc gd. pkgName: " + str2 + ", islv: " + zBooleanValue + ", times: " + iIntValue + ", alwup: " + i4);
                            if (zBooleanValue) {
                            }
                            map.put("remainCount", Integer.valueOf(i2));
                            ArrayList arrayList32 = arrayList;
                            arrayList32.add(map);
                            arrayList2 = arrayList32;
                            size = i;
                            i3 = 0;
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                e.a().a("[GD] uplvapp result: " + arrayList4);
                if (arrayList4.size() > 0) {
                    d.a(arrayList4, MobMCL.getSuid(), this.g);
                }
            }
        } catch (Throwable th) {
            e.a().a("[GD] uplvapp exception: " + th.getMessage());
            e.a().a(th);
        }
    }

    private void a(String str, long j) {
        this.n = false;
        Iterator<HashMap<String, Object>> it = this.k.iterator();
        while (it.hasNext()) {
            String str2 = (String) ResHelper.forceCast(it.next().get("pkg"), null);
            try {
                com.mob.apc.a aVar = new com.mob.apc.a();
                aVar.f13199a = 1003;
                Bundle bundle = new Bundle();
                bundle.putString("guardId", str);
                bundle.putLong("timestamp", j);
                bundle.putString("workId", this.g);
                aVar.e = bundle;
                com.mob.apc.a aVarA = com.mob.apc.b.a(1, str2, MobMGS.MGS_TAG, aVar, PushUIConfig.dismissTime);
                e.a().a("[Guard] syncId updateClientIDs sendAPCMessage :" + str2 + ", response: " + aVarA);
            } catch (Throwable th) {
                e.a().a(th);
                this.n = true;
            }
        }
    }

    @Override // com.mob.apc.b.InterfaceC0497b
    public com.mob.apc.a a(String str, com.mob.apc.a aVar, long j) {
        Bundle bundle;
        e.a().a("[Guard] onAPCMessageReceive APCMessage:" + aVar + ", pkg:" + str);
        com.mob.apc.a aVar2 = new com.mob.apc.a();
        String suid = MobMCL.getSuid();
        long createSuidTime = MobMCL.getCreateSuidTime();
        int i = aVar.f13199a;
        if (i == 1001) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("guardId", suid);
            bundle2.putLong("timestamp", createSuidTime);
            bundle2.putString("pkg", MobSDK.getContext().getPackageName());
            aVar2.e = bundle2;
        } else if (i == 1003 && (bundle = aVar.e) != null) {
            final String string = bundle.getString("guardId");
            final long j2 = bundle.getLong("timestamp");
            bundle.getString("workId");
            if (string != null && j2 > 0 && !suid.equals(string) && j2 < createSuidTime) {
                new h() { // from class: com.mob.mgs.impl.c.2
                    @Override // com.mob.tools.utils.j
                    protected void a() throws Throwable {
                        MobMCL.syncSuid(string, j2, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.2.1
                            @Override // com.mob.tools.utils.e
                            public void a(Boolean bool) {
                            }
                        });
                    }
                }.start();
            }
        }
        return aVar2;
    }

    @Override // com.mob.apc.b.c
    public void a(Bundle bundle) {
        if (bundle != null) {
            Intent intent = new Intent();
            intent.putExtra("workId", bundle.getString("workId"));
            intent.putExtra("appkey", bundle.getString("appkey"));
            intent.putExtra("duid", bundle.getString("duid"));
            intent.putExtra("guardId", bundle.getString("guardId"));
            intent.putExtra("pkg", bundle.getString("pkg"));
            intent.putExtra("acServiceType", bundle.getInt("acsActType"));
        }
    }

    @Override // com.mob.apc.b.a
    public HashMap<String, Object> a(int i, String str) {
        int i2 = i == 1 ? 2001 : i == 2 ? 2002 : -1;
        e.a().a("[requestInvokeGd]finalBusType: " + i2);
        if (i2 != -1) {
            HashMap<String, Object> map = new HashMap<>();
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                a(i2, str, new com.mob.tools.utils.e<HashMap<String, Object>>() { // from class: com.mob.mgs.impl.c.3
                    @Override // com.mob.tools.utils.e
                    public void a(HashMap<String, Object> map2) {
                        linkedBlockingQueue.offer(map2);
                    }
                });
                return (HashMap) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                return map;
            }
        }
        return new HashMap<>();
    }

    @Override // com.mob.apc.b.a
    public boolean a(String str) {
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            a(str, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.4
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    linkedBlockingQueue.offer(bool);
                }
            });
            return ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void a(Context context, final String str, final com.mob.tools.utils.e<Boolean> eVar) {
        DH.requester(context).getMpfof(true, str, 0).request(new DH.DHResponder() { // from class: com.mob.mgs.impl.c.5
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    Object mpfof = dHResponse.getMpfof(new int[0]);
                    if (mpfof == null) {
                        com.mob.tools.utils.e eVar2 = eVar;
                        if (eVar2 != null) {
                            eVar2.a(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    int i = com.mob.tools.c.a(mpfof, str).flags;
                    boolean z = (i & 1) == 0 && (i & 128) == 0;
                    boolean z2 = (i & 2097152) == 0;
                    if (z && z2) {
                        com.mob.tools.utils.e eVar3 = eVar;
                        if (eVar3 != null) {
                            eVar3.a(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    com.mob.tools.utils.e eVar4 = eVar;
                    if (eVar4 != null) {
                        eVar4.a(Boolean.FALSE);
                    }
                } catch (Throwable th) {
                    e.a().b(th);
                    com.mob.tools.utils.e eVar5 = eVar;
                    if (eVar5 != null) {
                        eVar5.a(Boolean.FALSE);
                    }
                }
            }
        });
    }

    private void a(int i, String str, String str2, String str3, com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        e.a().a("[GD]busType: " + i + ", target: " + str + ", workId: " + str2 + ", duid: " + str3);
        a(MobSDK.getContext(), str, new AnonymousClass6(str, eVar, i, str2, str3));
    }

    public void a(int i, String str, com.mob.tools.utils.e<HashMap<String, Object>> eVar) {
        a(i, str, this.g, f.a().f(), eVar);
    }

    private void a(String str, final com.mob.tools.utils.e<Boolean> eVar) {
        e eVarA;
        StringBuilder sb;
        boolean z;
        final boolean[] zArr = {false};
        try {
            if (this.o.equals(str) && eVar != null) {
                zArr[0] = true;
                eVar.a(true);
            }
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            int iA = a.a().a(str, linkedBlockingQueue);
            if (iA == 0) {
                a(this.o, str, new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mgs.impl.c.8
                    @Override // com.mob.tools.utils.e
                    public void a(Boolean bool) {
                        if (eVar != null) {
                            zArr[0] = bool.booleanValue();
                            eVar.a(Boolean.valueOf(zArr[0]));
                        }
                    }
                });
            } else if (iA == 1) {
                Boolean bool = (Boolean) linkedBlockingQueue.poll(2000L, TimeUnit.MILLISECONDS);
                if (bool != null) {
                    zArr[0] = bool.booleanValue();
                }
                if (eVar != null) {
                    eVar.a(Boolean.valueOf(zArr[0]));
                }
            }
            eVarA = e.a();
            sb = new StringBuilder();
            sb.append("checkAppLive appStatus: ");
            sb.append(iA);
            sb.append(", isLive: ");
            z = zArr[0];
        } catch (Throwable th) {
            try {
                e.a().a(th);
                if (eVar != null) {
                    eVar.a(Boolean.valueOf(zArr[0]));
                }
                eVarA = e.a();
                sb = new StringBuilder();
                sb.append("checkAppLive appStatus: ");
                sb.append(-1);
                sb.append(", isLive: ");
                z = zArr[0];
            } catch (Throwable th2) {
                e.a().a("checkAppLive appStatus: -1, isLive: " + zArr[0]);
                throw th2;
            }
        }
        sb.append(z);
        eVarA.a(sb.toString());
    }
}
