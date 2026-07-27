package com.bytedance.embedapplog;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.embedapplog.oq;
import com.bytedance.embedapplog.t;
import com.bytedance.embedapplog.tk;

/* JADX INFO: loaded from: classes2.dex */
public class qe extends uq<t> {
    final oy j;
    final yl xt;

    qe() {
        super("com.hihonor.id");
        this.j = new oy();
        this.xt = new yl();
    }

    @Override // com.bytedance.embedapplog.uq
    protected Intent cw(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        return intent;
    }

    @Override // com.bytedance.embedapplog.uq, com.bytedance.embedapplog.tk
    public /* bridge */ /* synthetic */ boolean j(Context context) {
        return super.j(context);
    }

    @Override // com.bytedance.embedapplog.uq, com.bytedance.embedapplog.tk
    public tk.j xt(Context context) {
        new oq(context, cw(context), j()).j();
        tk.j jVar = new tk.j();
        jVar.xt = this.j.xt();
        jVar.cw = this.xt.xt();
        return jVar;
    }

    @Override // com.bytedance.embedapplog.uq
    protected oq.xt<t, String> j() {
        return new oq.xt<t, String>() { // from class: com.bytedance.embedapplog.qe.1
            @Override // com.bytedance.embedapplog.oq.xt
            /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
            public t j(IBinder iBinder) {
                return t.j.j(iBinder);
            }

            @Override // com.bytedance.embedapplog.oq.xt
            public String j(t tVar) {
                if (tVar == null) {
                    com.bytedance.sdk.component.utils.vl.r("honor# ", "service is null");
                    return null;
                }
                tVar.j(qe.this.j);
                tVar.xt(qe.this.xt);
                return "";
            }
        };
    }
}
