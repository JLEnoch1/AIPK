package xyz.adscope.common.network.simple;

import java.lang.reflect.Type;
import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.connect.http.Call;

/* JADX INFO: loaded from: classes6.dex */
final class UrlWorker<S, F> extends BasicWorker<SimpleUrlRequest, S, F> {
    private Call g;

    UrlWorker(SimpleUrlRequest simpleUrlRequest, Type type, Type type2) {
        super(simpleUrlRequest, type, type2);
    }

    @Override // xyz.adscope.common.network.simple.BasicWorker
    public void cancel() {
        Call call = this.g;
        if (call == null || call.isCanceled()) {
            return;
        }
        this.g.asyncCancel();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.network.simple.BasicWorker
    public Response a(SimpleUrlRequest simpleUrlRequest) {
        Call call = new Call(simpleUrlRequest);
        this.g = call;
        return call.execute();
    }
}
