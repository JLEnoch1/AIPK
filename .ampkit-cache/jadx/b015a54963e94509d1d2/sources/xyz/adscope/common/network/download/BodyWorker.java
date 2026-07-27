package xyz.adscope.common.network.download;

import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.connect.http.Call;

/* JADX INFO: loaded from: classes6.dex */
public class BodyWorker extends BasicWorker<BodyDownload> {
    private Call f;

    BodyWorker(BodyDownload bodyDownload) {
        super(bodyDownload);
    }

    @Override // xyz.adscope.common.network.download.BasicWorker
    public void cancel() {
        Call call = this.f;
        if (call == null || call.isCanceled()) {
            return;
        }
        this.f.asyncCancel();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.network.download.BasicWorker
    public Response a(BodyDownload bodyDownload) {
        Call call = new Call(bodyDownload);
        this.f = call;
        return call.execute();
    }
}
