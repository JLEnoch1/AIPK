package xyz.adscope.common.network.download;

import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.connect.http.Call;

/* JADX INFO: loaded from: classes6.dex */
public class UrlWorker extends BasicWorker<UrlDownload> {
    private Call f;

    UrlWorker(UrlDownload urlDownload) {
        super(urlDownload);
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
    public Response a(UrlDownload urlDownload) {
        Call call = new Call(urlDownload);
        this.f = call;
        return call.execute();
    }
}
