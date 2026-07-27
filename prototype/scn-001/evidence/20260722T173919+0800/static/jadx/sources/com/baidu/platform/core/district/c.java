package com.baidu.platform.core.district;

import com.taobao.accs.common.Constants;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.baidu.platform.base.c {
    public c(String str) {
        b(str);
    }

    private void b(String str) {
        this.f5728c.a("qt", "ext");
        this.f5728c.a("num", "1000");
        this.f5728c.a("l", AgooConstants.ACK_REMOVE_PACKAGE);
        this.f5728c.a("ie", "utf-8");
        this.f5728c.a("oue", "1");
        this.f5728c.a(Constants.SEND_TYPE_RES, "api");
        this.f5728c.a("fromproduct", "android_map_sdk");
        this.f5728c.a("uid", str);
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.p();
    }
}
