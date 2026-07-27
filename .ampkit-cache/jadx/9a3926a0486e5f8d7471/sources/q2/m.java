package q2;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class m extends IOException {
    public static final int POSITION_OUT_OF_RANGE = 0;
    public final int reason;

    public m(int i6) {
        this.reason = i6;
    }

    public static boolean isCausedByPositionOutOfRange(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof m) && ((m) cause).reason == 0) {
                return true;
            }
        }
        return false;
    }
}
