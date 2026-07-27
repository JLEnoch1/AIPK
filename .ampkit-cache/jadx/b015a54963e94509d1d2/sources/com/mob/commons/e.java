package com.mob.commons;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetCommunicator;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile String f13422a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Boolean f13423b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile String f13424c = null;
    private static volatile boolean d = false;
    private static HashSet<String> e = new HashSet<>();
    private static final a f = new a();

    public static String b() {
        if (a()) {
            return null;
        }
        if (TextUtils.isEmpty(f13422a)) {
            String strA = d().a();
            if (!TextUtils.isEmpty(strA) && TextUtils.isEmpty(f13422a)) {
                f13422a = strA;
            }
        }
        return f13422a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a d() {
        return f;
    }

    public static boolean a() {
        return !b.a();
    }

    public static String a(Context context) {
        return com.mob.tools.b.c.a(context).d().ai();
    }

    public static synchronized String a(MobProduct mobProduct) {
        HashMap<String, Object> mapB = b(mobProduct);
        if (mapB == null) {
            return null;
        }
        return (String) mapB.get(NetCommunicator.KEY_DUID);
    }

    public static synchronized HashMap<String, Object> b(final MobProduct mobProduct) {
        boolean z;
        HashMap<String, Object> map;
        boolean z2 = true;
        if (mobProduct != null) {
            aa.a(mobProduct);
            z = !e.contains(mobProduct.getProductTag());
            if (z) {
                e.add(mobProduct.getProductTag());
            }
        } else {
            z = false;
        }
        if (TextUtils.isEmpty(f13422a)) {
            f13422a = d().b();
        } else {
            z2 = z;
        }
        MobLog.getInstance().d("aut pro: " + mobProduct + ", ndReg: " + z2 + ", hsReged: " + d, new Object[0]);
        if (z2 || !d) {
            z.f13535c.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.e.1
                @Override // com.mob.tools.utils.i
                protected void a() {
                    if (b.a(C0759r.b("0026cbch"))) {
                        boolean unused = e.d = true;
                        if (!b.d()) {
                            int i = 0;
                            while (i < 5) {
                                i++;
                                try {
                                    Thread.sleep(PushUIConfig.dismissTime);
                                    if (b.d()) {
                                        break;
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        if (b.d()) {
                            e.d().a(mobProduct, new com.mob.tools.utils.e<Void>() { // from class: com.mob.commons.e.1.1
                                @Override // com.mob.tools.utils.e
                                public void a(Void r1) {
                                }
                            });
                        }
                    }
                }
            });
        }
        if (f13423b == null) {
            String strB = ab.a().b("key_curr_passed_duid", (String) null);
            f13424c = strB;
            if (!TextUtils.isEmpty(strB) && !strB.equals(f13422a)) {
                f13423b = Boolean.TRUE;
            } else {
                f13423b = Boolean.FALSE;
            }
        }
        ab.a().a("key_curr_passed_duid", f13422a);
        map = new HashMap<>();
        map.put(NetCommunicator.KEY_DUID, f13422a);
        map.put(NetCommunicator.KEY_IS_MODIFIED, Boolean.valueOf(f13423b.booleanValue()));
        map.put(NetCommunicator.KEY_DUID_PREVIOUS, f13424c);
        return map;
    }
}
