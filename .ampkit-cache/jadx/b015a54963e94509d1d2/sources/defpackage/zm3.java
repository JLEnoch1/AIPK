package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import okio.a;

/* JADX INFO: loaded from: classes5.dex */
final class zm3 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Socket f28737a;

    public zm3(Socket socket) {
        pn1.f(socket, "socket");
        this.f28737a = socket;
    }

    @Override // okio.a
    protected IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.a
    protected void timedOut() {
        try {
            this.f28737a.close();
        } catch (AssertionError e) {
            if (!am2.e(e)) {
                throw e;
            }
            bm2.f2184a.log(Level.WARNING, "Failed to close timed out socket " + this.f28737a, (Throwable) e);
        } catch (Exception e2) {
            bm2.f2184a.log(Level.WARNING, "Failed to close timed out socket " + this.f28737a, (Throwable) e2);
        }
    }
}
