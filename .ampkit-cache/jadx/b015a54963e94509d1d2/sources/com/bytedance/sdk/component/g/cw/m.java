package com.bytedance.sdk.component.g.cw;

import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.g;
import com.bytedance.sdk.component.xt.j.ws;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class m implements g {
    private int j;

    public void j(int i) {
        this.j = i;
    }

    @Override // com.bytedance.sdk.component.xt.j.g
    public av j(g.j jVar) throws IOException {
        IOException iOException;
        ws wsVarJ = jVar.j();
        if (ae.j().j(this.j).xt() != null) {
            ae.j().j(this.j).xt().up();
        }
        String string = wsVarJ.xt().toString();
        String strJ = ae.j().j(this.j).j(string);
        if (!string.equals(strJ)) {
            wsVarJ = wsVarJ.ae().j(strJ).xt();
        }
        av avVarJ = null;
        try {
            iOException = null;
            avVarJ = jVar.j(wsVarJ);
        } catch (Exception e) {
            iOException = new IOException(e.getMessage());
            ae.j().j(this.j).j(wsVarJ, e);
        }
        ae.j().j(this.j).j(wsVarJ, avVarJ);
        if (iOException == null) {
            return avVarJ == null ? jVar.j(wsVarJ) : avVarJ;
        }
        throw iOException;
    }
}
