package com.netease.nimlib.qchat.e;

import androidx.annotation.Nullable;
import com.netease.nimlib.i.k;
import com.netease.nimlib.i.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class a extends k {
    protected void a(com.netease.nimlib.biz.d.a aVar) {
        aVar.a(b());
        com.netease.nimlib.qchat.e.j().b(aVar);
    }

    protected void a(long j, com.netease.nimlib.biz.d.a aVar) {
        aVar.a(b());
        com.netease.nimlib.qchat.e.j().a(j, aVar);
    }

    protected void a(l lVar, int i) {
        if (lVar != null) {
            lVar.a(i).o();
        }
    }

    protected void a(l lVar, int i, @Nullable Serializable serializable) {
        if (lVar != null) {
            lVar.a(i).a(serializable).o();
        }
    }
}
