package cn.sharesdk.dingding.utils;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class DingdingResp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2622c;

    public interface ErrCode {
        public static final int ERR_AUTH_DENIED = -4;
        public static final int ERR_COMM = -1;
        public static final int ERR_OK = 0;
        public static final int ERR_SENT_FAILED = -3;
        public static final int ERR_UNSUPPORT = -5;
        public static final int ERR_USER_CANCEL = -2;
    }

    public void a(Bundle bundle) {
        this.f2620a = bundle.getInt("android.intent.ding.EXTRA_BASEREQ_ERROR_CODE");
        this.f2621b = bundle.getString("android.intent.ding.EXTRA_BASEREQ_ERROR_STRING");
        this.f2622c = bundle.getString("android.intent.ding.EXTRA_BASEREQ_TRANSACTION");
    }
}
