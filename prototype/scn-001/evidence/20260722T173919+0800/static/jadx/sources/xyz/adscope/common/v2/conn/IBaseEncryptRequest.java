package xyz.adscope.common.v2.conn;

import android.content.Context;
import xyz.adscope.common.v2.conn.http.CommonRequestBuilder;
import xyz.adscope.common.v2.conn.http.RequestMethod;

/* JADX INFO: loaded from: classes6.dex */
public class IBaseEncryptRequest extends IBaseSimpleRequest {
    private String mEncryptPatten;

    public IBaseEncryptRequest(Context context, boolean z) {
        super(context, z);
        this.mEncryptPatten = "101,1001";
    }

    @Override // xyz.adscope.common.v2.conn.IBaseSimpleRequest
    protected CommonRequestBuilder createNewRequest(RequestMethod requestMethod, String str, IBaseHttpResponseCallback iBaseHttpResponseCallback) {
        CommonRequestBuilder commonRequestBuilderCreateNewRequest = super.createNewRequest(requestMethod, str, iBaseHttpResponseCallback);
        if (commonRequestBuilderCreateNewRequest == null) {
            return super.createNewRequest(requestMethod, str, iBaseHttpResponseCallback);
        }
        commonRequestBuilderCreateNewRequest.appendHeader("Accept-Encrypt", this.mEncryptPatten);
        return commonRequestBuilderCreateNewRequest;
    }

    public void setEncryptPatten(String str) {
        this.mEncryptPatten = str;
    }
}
