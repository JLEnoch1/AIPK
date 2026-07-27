package okhttp3.internal.cache;

import defpackage.f21;
import defpackage.im3;
import defpackage.xp;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class FaultHidingSink extends f21 {
    private boolean hasErrors;

    FaultHidingSink(im3 im3Var) {
        super(im3Var);
    }

    @Override // defpackage.f21, defpackage.im3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }

    @Override // defpackage.f21, defpackage.im3, java.io.Flushable
    public void flush() throws IOException {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }

    protected void onException(IOException iOException) {
    }

    @Override // defpackage.f21, defpackage.im3
    public void write(xp xpVar, long j) throws IOException {
        if (this.hasErrors) {
            xpVar.skip(j);
            return;
        }
        try {
            super.write(xpVar, j);
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }
}
