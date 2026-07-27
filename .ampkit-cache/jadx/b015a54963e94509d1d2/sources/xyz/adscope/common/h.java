package xyz.adscope.common;

import android.content.Context;
import xyz.adscope.common.v2.conn.IBaseEncryptRequest;
import xyz.adscope.common.v2.conn.IBaseHttpResponseCallback;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f27965a;

    private static class a extends IBaseEncryptRequest {
        public a(Context context, boolean z) {
            super(context, z);
        }
    }

    h(Context context) {
        this.f27965a = new a(context.getApplicationContext(), true);
    }

    void a(String str, String str2, byte[] bArr, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        this.f27965a.setEncryptPatten(str2);
        this.f27965a.requestWithStreamMethod(str, bArr, iBaseHttpResponseCallback);
    }
}
