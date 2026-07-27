package com.mob.commons.cc;

import com.mob.MobSDK;
import com.mob.tools.utils.SharePrefrenceHelper;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharePrefrenceHelper f13385a;

    public g(String str, int i) {
        SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(MobSDK.getContext());
        this.f13385a = sharePrefrenceHelper;
        sharePrefrenceHelper.open(str, i);
    }

    public void a(String str, long j) {
        this.f13385a.putLong(str, Long.valueOf(j));
    }

    public long b(String str, long j) {
        return this.f13385a.getLong(str, j);
    }

    public void a(String str, int i) {
        this.f13385a.putInt(str, Integer.valueOf(i));
    }

    public int b(String str, int i) {
        return this.f13385a.getInt(str, i);
    }

    public void a(String str, boolean z) {
        this.f13385a.putBoolean(str, Boolean.valueOf(z));
    }

    public boolean b(String str, boolean z) {
        return this.f13385a.getBoolean(str, z);
    }

    public void a(String str, String str2) {
        if (str2 == null) {
            this.f13385a.remove(str);
        } else {
            this.f13385a.putString(str, str2);
        }
    }

    public String b(String str, String str2) {
        return this.f13385a.getString(str, str2);
    }

    public void a(String str, Object obj) {
        this.f13385a.put(str, obj);
    }

    public Object a(String str) {
        return this.f13385a.get(str);
    }
}
