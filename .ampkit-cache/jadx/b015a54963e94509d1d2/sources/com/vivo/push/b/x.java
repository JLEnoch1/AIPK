package com.vivo.push.b;

import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends com.vivo.push.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, String> f19028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f19029b;

    public x() {
        super(UIMsg.MsgDefine.MSG_ONLINE_UPDATA);
    }

    public final void a(HashMap<String, String> map) {
        this.f19028a = map;
    }

    @Override // com.vivo.push.o
    public final void c(com.vivo.push.a aVar) {
        aVar.a("ReporterCommand.EXTRA_PARAMS", this.f19028a);
        aVar.a("ReporterCommand.EXTRA_REPORTER_TYPE", this.f19029b);
    }

    @Override // com.vivo.push.o
    public final void d(com.vivo.push.a aVar) {
        this.f19028a = (HashMap) aVar.d("ReporterCommand.EXTRA_PARAMS");
        this.f19029b = aVar.b("ReporterCommand.EXTRA_REPORTER_TYPE", this.f19029b);
    }

    @Override // com.vivo.push.o
    public final String toString() {
        return "ReporterCommand（" + this.f19029b + ")";
    }

    public x(long j) {
        this();
        this.f19029b = j;
    }

    public final void d() {
        if (this.f19028a == null) {
            com.vivo.push.util.p.d("ReporterCommand", "reportParams is empty");
            return;
        }
        StringBuilder sb = new StringBuilder("report message reportType:");
        sb.append(this.f19029b);
        sb.append(",msgId:");
        String str = this.f19028a.get("messageID");
        if (TextUtils.isEmpty(str)) {
            str = this.f19028a.get("message_id");
        }
        sb.append(str);
        com.vivo.push.util.p.d("ReporterCommand", sb.toString());
    }
}
