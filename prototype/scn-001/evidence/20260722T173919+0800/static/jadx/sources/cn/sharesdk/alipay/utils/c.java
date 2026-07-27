package cn.sharesdk.alipay.utils;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2595c;

    public c(Bundle bundle) {
        this.f2593a = bundle.getInt("alipay_baseresp_errcode");
        this.f2594b = bundle.getString("alipay_baseresp_errstr");
        this.f2595c = bundle.getString("alipay_basereq_transaction");
    }
}
