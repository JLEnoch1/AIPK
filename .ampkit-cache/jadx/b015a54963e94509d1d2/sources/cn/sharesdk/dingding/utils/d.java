package cn.sharesdk.dingding.utils;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2630a;

    public abstract int a();

    public void a(Bundle bundle) {
        bundle.putInt("android.intent.ding.EXTRA_COMMAND_TYPE", a());
        bundle.putString("android.intent.ding.EXTRA_BASEREQ_TRANSACTION", this.f2630a);
    }

    public void b(Bundle bundle) {
        this.f2630a = bundle.getString("android.intent.ding.EXTRA_BASEREQ_TRANSACTION");
    }

    public abstract boolean b();
}
