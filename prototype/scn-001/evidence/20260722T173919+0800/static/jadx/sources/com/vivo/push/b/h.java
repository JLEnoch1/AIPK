package com.vivo.push.b;

import com.baidu.platform.comapi.UIMsg;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends com.vivo.push.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19001a;

    public h() {
        super(UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD);
    }

    @Override // com.vivo.push.o
    protected final void c(com.vivo.push.a aVar) {
        aVar.a("MsgArriveCommand.MSG_TAG", this.f19001a);
    }

    @Override // com.vivo.push.o
    protected final void d(com.vivo.push.a aVar) {
        this.f19001a = aVar.a("MsgArriveCommand.MSG_TAG");
    }

    public h(String str) {
        this();
        this.f19001a = str;
    }
}
