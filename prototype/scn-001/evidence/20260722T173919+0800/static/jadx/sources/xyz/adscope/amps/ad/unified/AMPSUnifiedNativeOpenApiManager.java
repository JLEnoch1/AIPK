package xyz.adscope.amps.ad.unified;

import android.content.Context;
import xyz.adscope.amps.ad.unified.adapter.AMPSUnifiedNativeAdAdapterListener;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.config.AMPSRequestParameters;
import xyz.adscope.amps.manager.AMPSBaseOpenApiManager;
import xyz.adscope.amps.manager.inter.AMPSLoadEventListener;
import xyz.adscope.amps.model.config.response.AdSourceModel;
import xyz.adscope.amps.report.AMPSEventReportCode;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSUnifiedNativeOpenApiManager extends AMPSBaseOpenApiManager implements AMPSUnifiedNativeAdAdapterListener {
    public AMPSUnifiedNativeOpenApiManager(Context context, AMPSRequestParameters aMPSRequestParameters, AMPSLoadEventListener aMPSLoadEventListener) {
        super(context, aMPSRequestParameters, aMPSLoadEventListener);
    }

    @Override // xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdAdapterListener
    public void onRender() {
        uploadLog(getWinAdSourceModel(), AMPSEventReportCode.EVENT_ADSOURCE_NATIVE_AD_RENDER, "", "", 0L);
    }

    @Override // xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdAdapterListener
    public void onRenderFail(AMPSError aMPSError) {
        AdSourceModel winAdSourceModel = getWinAdSourceModel();
        uploadLog(winAdSourceModel, AMPSEventReportCode.EVENT_ADSOURCE_NATIVE_AD_RENDER_FAIL, winAdSourceModel != null ? winAdSourceModel.getErrorCode() : "", winAdSourceModel != null ? winAdSourceModel.getErrorMsg() : "", 0L);
    }

    @Override // xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdAdapterListener
    public void onRenderSuccess() {
        uploadLog(getWinAdSourceModel(), AMPSEventReportCode.EVENT_ADSOURCE_NATIVE_AD_RENDER_SUCCESS, "", "", 0L);
    }
}
