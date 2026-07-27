package cn.sharesdk.wechat.utils;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public String e;
    public String f;

    public abstract int a();

    public void a(Bundle bundle) {
        bundle.putInt("_wxapi_command_type", a());
        bundle.putString("_wxapi_basereq_transaction", this.e);
        bundle.putString("_wxapi_basereq_openid", this.f);
    }

    public abstract boolean a(boolean z);
}
