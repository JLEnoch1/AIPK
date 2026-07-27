package xyz.adscope.common.v2.conn;

import android.content.Context;
import xyz.adscope.common.v2.conn.http.CommonRequestBuilder;
import xyz.adscope.common.v2.conn.http.RequestMethod;

/* JADX INFO: loaded from: classes6.dex */
public class IBaseSimpleRequest implements IBaseHttpRequest {
    private final boolean mAutoRedirect;
    protected final Context mContext;

    public IBaseSimpleRequest(Context context, boolean z) {
        this.mContext = context;
        this.mAutoRedirect = z;
    }

    protected CommonRequestBuilder createNewRequest(RequestMethod requestMethod, String str, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        CommonRequestBuilder commonRequestBuilderConcern = new CommonRequestBuilder().autoRedirected(this.mAutoRedirect).concern(iBaseHttpResponseCallback);
        if (RequestMethod.POST == requestMethod) {
            commonRequestBuilderConcern.post(str);
        }
        if (RequestMethod.GET == requestMethod) {
            commonRequestBuilderConcern.get(str);
        }
        if (RequestMethod.STREAM == requestMethod) {
            commonRequestBuilderConcern.postStream(str);
            commonRequestBuilderConcern.appendHeader("Content-Type", "application/octet-stream");
        }
        return commonRequestBuilderConcern;
    }

    @Override // xyz.adscope.common.v2.conn.IBaseHttpRequest
    public void requestWithGetMethod(String str, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        CommonRequestBuilder commonRequestBuilderCreateNewRequest = createNewRequest(RequestMethod.GET, str, iBaseHttpResponseCallback);
        if (commonRequestBuilderCreateNewRequest != null) {
            commonRequestBuilderCreateNewRequest.perform(this.mContext);
        }
    }

    @Override // xyz.adscope.common.v2.conn.IBaseHttpRequest
    public void requestWithPostMethod(String str, String str2, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        CommonRequestBuilder commonRequestBuilderCreateNewRequest = createNewRequest(RequestMethod.POST, str, iBaseHttpResponseCallback);
        if (commonRequestBuilderCreateNewRequest != null) {
            commonRequestBuilderCreateNewRequest.body(str2.getBytes()).perform(this.mContext);
        }
    }

    @Override // xyz.adscope.common.v2.conn.IBaseHttpRequest
    public void requestWithStreamMethod(String str, byte[] bArr, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        CommonRequestBuilder commonRequestBuilderCreateNewRequest = createNewRequest(RequestMethod.STREAM, str, iBaseHttpResponseCallback);
        if (commonRequestBuilderCreateNewRequest != null) {
            commonRequestBuilderCreateNewRequest.body(bArr).perform(this.mContext);
        }
    }
}
