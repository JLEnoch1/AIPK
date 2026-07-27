package com.bytedance.sdk.component.cw.xt.j.j;

import com.bytedance.sdk.component.cw.j.ae;
import com.bytedance.sdk.component.cw.j.w;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class up extends ae {
    private boolean j;

    up(w wVar) {
        super(wVar);
    }

    @Override // com.bytedance.sdk.component.cw.j.ae, com.bytedance.sdk.component.cw.j.w
    public void a_(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
        if (this.j) {
            cwVar.tl(j);
            return;
        }
        try {
            super.a_(cwVar, j);
        } catch (IOException e) {
            this.j = true;
            j(e);
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.ae, com.bytedance.sdk.component.cw.j.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.j) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.j = true;
            j(e);
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.ae, com.bytedance.sdk.component.cw.j.w, java.io.Flushable
    public void flush() throws IOException {
        if (this.j) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.j = true;
            j(e);
        }
    }

    protected void j(IOException iOException) {
    }
}
