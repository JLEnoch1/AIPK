package xyz.adscope.amps.tool.request;

import android.telephony.mbms.FileInfo;
import java.io.File;
import xyz.adscope.amps.manager.AMPSSDKManager;
import xyz.adscope.amps.model.AMPSGlobalModel;
import xyz.adscope.amps.tool.AMPSSecurityUtil;
import xyz.adscope.amps.tool.request.inter.BaseHttpRequest;
import xyz.adscope.amps.tool.request.inter.IHttpResponseCallback;
import xyz.adscope.common.network.FileBody;
import xyz.adscope.common.network.FormBody;
import xyz.adscope.common.network.JsonBody;
import xyz.adscope.common.network.Kalle;
import xyz.adscope.common.network.ProgressBar;
import xyz.adscope.common.network.simple.SimpleBodyRequest;
import xyz.adscope.common.network.simple.SimpleCallback;
import xyz.adscope.common.network.simple.SimpleResponse;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSHttpRequest extends BaseHttpRequest {
    @Override // xyz.adscope.amps.tool.request.inter.IHttpRequest
    public void doRequestWithJson(String str, String str2, IHttpResponseCallback iHttpResponseCallback) {
        requestWithPostMethod(str, str2, iHttpResponseCallback);
    }

    @Override // xyz.adscope.amps.tool.request.inter.IHttpRequest
    public void requestWithGetMethod(String str, IHttpResponseCallback iHttpResponseCallback) {
        try {
            Kalle.get(str).perform(iHttpResponseCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // xyz.adscope.amps.tool.request.inter.IHttpRequest
    public void requestWithPostMethod(String str, String str2, IHttpResponseCallback iHttpResponseCallback) {
        try {
            AMPSGlobalModel globalModel = AMPSSDKManager.getInstance().getIAMPSInitInterface().getGlobalModel();
            Kalle.post(str).body(new JsonBody(AMPSSecurityUtil.processCompressEncrypt(str2, globalModel != null ? globalModel.getAcceptEncrypt() : "101,1001"))).perform(iHttpResponseCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void uploadFile(String str, String str2, IHttpResponseCallback iHttpResponseCallback) {
        ((SimpleBodyRequest.Api) Kalle.post(str).body(new FileBody(new File(str2))).tag(this)).perform(iHttpResponseCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void uploadFile(String str, String str2, String str3, IHttpResponseCallback iHttpResponseCallback) {
        FormBody formBodyBuild = FormBody.newBuilder().file(str2, new File(str3)).build();
        formBodyBuild.onProgress(new ProgressBar<FormBody>() { // from class: xyz.adscope.amps.tool.request.AMPSHttpRequest.1
            @Override // xyz.adscope.common.network.ProgressBar
            public void progress(FormBody formBody, int i) {
            }
        });
        ((SimpleBodyRequest.Api) Kalle.post(str).body(formBodyBuild).tag(this)).perform(new SimpleCallback<FileInfo>() { // from class: xyz.adscope.amps.tool.request.AMPSHttpRequest.2
            @Override // xyz.adscope.common.network.simple.Callback
            public void onResponse(SimpleResponse<FileInfo, String> simpleResponse) {
                simpleResponse.isSucceed();
            }
        });
    }
}
