package anet.channel.request;

import anet.channel.util.ALog;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySession;

/* JADX INFO: loaded from: classes.dex */
public class c implements Cancelable {
    public static final c NULL = new c(null, 0, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SpdySession f1633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1634c;

    public c(SpdySession spdySession, int i, String str) {
        this.f1633b = spdySession;
        this.f1632a = i;
        this.f1634c = str;
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        int i;
        try {
            if (this.f1633b == null || (i = this.f1632a) == 0) {
                return;
            }
            ALog.i("awcn.TnetCancelable", "cancel tnet request", this.f1634c, "streamId", Integer.valueOf(i));
            this.f1633b.streamReset(this.f1632a, 5);
        } catch (SpdyErrorException e) {
            ALog.e("awcn.TnetCancelable", "request cancel failed.", this.f1634c, e, "errorCode", Integer.valueOf(e.SpdyErrorGetCode()));
        }
    }
}
