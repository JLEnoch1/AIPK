package com.huawei.hms.update.ui;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateBean implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12555c;
    public String d;
    public String e;
    public ArrayList f;
    public boolean g = true;

    public static <T> T a(T t) {
        return t;
    }

    public String a() {
        return (String) a(this.d);
    }

    public String b() {
        return (String) a(this.f12554b);
    }

    public int c() {
        return ((Integer) a(Integer.valueOf(this.f12555c))).intValue();
    }

    public boolean d() {
        return ((Boolean) a(Boolean.valueOf(this.f12553a))).booleanValue();
    }

    public String getClientAppName() {
        return (String) a(this.e);
    }

    public ArrayList getTypeList() {
        return (ArrayList) a(this.f);
    }

    public boolean isNeedConfirm() {
        return ((Boolean) a(Boolean.valueOf(this.g))).booleanValue();
    }

    public void setClientAppId(String str) {
        this.d = str;
    }

    public void setClientAppName(String str) {
        this.e = str;
    }

    public void setClientPackageName(String str) {
        this.f12554b = str;
    }

    public void setClientVersionCode(int i) {
        this.f12555c = i;
    }

    public void setHmsOrApkUpgrade(boolean z) {
        this.f12553a = z;
    }

    public void setNeedConfirm(boolean z) {
        this.g = z;
    }

    public void setTypeList(ArrayList arrayList) {
        this.f = arrayList;
    }
}
