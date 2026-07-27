package com.mob;

import com.mob.tools.proguard.PublicMemberKeeper;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class RHolder implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static RHolder f13196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13198c;
    private int d;

    private RHolder() {
    }

    public static RHolder getInstance() {
        if (f13196a == null) {
            synchronized (RHolder.class) {
                if (f13196a == null) {
                    f13196a = new RHolder();
                }
            }
        }
        return f13196a;
    }

    public int getActivityThemeId() {
        return this.f13197b;
    }

    public int getDialogLayoutId() {
        return this.f13198c;
    }

    public int getDialogThemeId() {
        return this.d;
    }

    public RHolder setActivityThemeId(int i) {
        this.f13197b = i;
        return f13196a;
    }

    public RHolder setDialogLayoutId(int i) {
        this.f13198c = i;
        return f13196a;
    }

    public RHolder setDialogThemeId(int i) {
        this.d = i;
        return f13196a;
    }
}
