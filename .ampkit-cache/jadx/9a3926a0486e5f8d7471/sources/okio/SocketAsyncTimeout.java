package okio;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class SocketAsyncTimeout extends AsyncTimeout {
    private final Socket socket;

    public SocketAsyncTimeout(Socket socket) {
        kotlin.jvm.internal.l.d(socket, "socket");
        this.socket = socket;
    }

    @Override // okio.AsyncTimeout
    protected IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.AsyncTimeout
    protected void timedOut() {
        Level level;
        StringBuilder sb;
        Logger logger;
        Throwable th;
        try {
            this.socket.close();
        } catch (AssertionError e6) {
            if (!Okio.isAndroidGetsocknameError(e6)) {
                throw e6;
            }
            Logger logger2 = Okio__JvmOkioKt.logger;
            level = Level.WARNING;
            sb = new StringBuilder();
            th = e6;
            logger = logger2;
            sb.append("Failed to close timed out socket ");
            sb.append(this.socket);
            logger.log(level, sb.toString(), th);
        } catch (Exception e7) {
            Logger logger3 = Okio__JvmOkioKt.logger;
            level = Level.WARNING;
            sb = new StringBuilder();
            th = e7;
            logger = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.socket);
            logger.log(level, sb.toString(), th);
        }
    }
}
