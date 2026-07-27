package com.mob.mgs.impl;

import com.mob.MobSDK;
import com.mob.tools.utils.SharePrefrenceHelper;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharePrefrenceHelper f13714a;

    public static synchronized void a(boolean z) {
        e();
        f13714a.putInt("device_switch_local_cache", Integer.valueOf(z ? 1 : 0));
    }

    public static synchronized void b(boolean z) {
        e();
        f13714a.putInt("device_switch_remote_cache", Integer.valueOf(z ? 1 : 0));
    }

    public static synchronized String c() {
        e();
        return f13714a.getString("duid_remote_cache", "");
    }

    public static synchronized String d() {
        e();
        return f13714a.getString("guard_id_remote_cache", "");
    }

    private static void e() {
        if (f13714a == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(MobSDK.getContext());
            f13714a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("gu", 0);
        }
    }

    public static synchronized Boolean a() {
        Boolean bool;
        e();
        int i = f13714a.getInt("device_switch_local_cache", -1);
        if (i == 1) {
            bool = Boolean.TRUE;
        } else {
            bool = i == 0 ? Boolean.FALSE : null;
        }
        return bool;
    }

    public static synchronized Boolean b() {
        Boolean bool;
        e();
        int i = f13714a.getInt("device_switch_remote_cache", -1);
        if (i == 1) {
            bool = Boolean.TRUE;
        } else {
            bool = i == 0 ? Boolean.FALSE : null;
        }
        return bool;
    }

    public static synchronized void a(String str) {
        e();
        f13714a.putString("duid_remote_cache", str);
    }

    public static synchronized void b(String str) {
        e();
        f13714a.putString("guard_id_remote_cache", str);
    }
}
