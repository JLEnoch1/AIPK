package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ml1 implements ol1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f24264a;

    public abstract InputStream b() throws IOException;

    @Override // defpackage.ol1
    public void close() {
        InputStream inputStream = this.f24264a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.f24264a = null;
                throw th;
            }
            this.f24264a = null;
        }
    }

    @Override // defpackage.ol1
    public InputStream open() throws IOException {
        close();
        InputStream inputStreamB = b();
        this.f24264a = inputStreamB;
        return inputStreamB;
    }
}
