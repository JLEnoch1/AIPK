package com.baidu.liantian.l;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.baidu.liantian.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f3999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f4000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f4001c;
    private a d;

    @Override // com.baidu.liantian.j.b
    public final void a(Context context, com.baidu.liantian.j.c cVar) {
        this.f3999a = new b(context);
        this.f4001c = context;
        if ("1".equals(com.baidu.liantian.n.a.a("persist.sys.identifierid.supported", "0"))) {
            this.d = new a(this);
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, this.d);
        }
    }

    @Override // com.baidu.liantian.j.b
    public final String b() {
        if (TextUtils.isEmpty(this.f4000b)) {
            this.f4000b = this.f3999a.a();
        }
        return this.f4000b;
    }
}
