package com.xiaomi.push;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class cv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19359a;

    public cv(int i) {
        this.f19359a = i;
    }

    public int a() {
        return this.f19359a;
    }

    public abstract String a(Context context, String str, List<bf> list);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m317a(Context context, String str, List<bf> list) {
        return true;
    }
}
