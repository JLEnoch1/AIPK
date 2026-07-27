package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: loaded from: classes5.dex */
public class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18766a = "idfa";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f18767b;

    public d(Context context) {
        super(f18766a);
        this.f18767b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        return DeviceConfig.getIdfa(this.f18767b);
    }
}
