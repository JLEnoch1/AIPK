package xyz.adscope.amps.ad.draw;

import android.content.Context;
import xyz.adscope.amps.ad.draw.adapter.AMPSDrawAdAdapterListener;
import xyz.adscope.amps.ad.draw.inter.AMPSDrawAdExpressInfo;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.config.AMPSRequestParameters;
import xyz.adscope.amps.manager.AMPSBaseOpenApiManager;
import xyz.adscope.amps.model.config.response.AdSourceModel;
import xyz.adscope.amps.report.AMPSEventReportCode;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSDrawOpenApiManager extends AMPSBaseOpenApiManager implements AMPSDrawAdAdapterListener<AMPSDrawAdExpressInfo> {
    private AMPSDrawLoadEventListener ampsDrawLoadEventListener;

    public AMPSDrawOpenApiManager(Context context, AMPSRequestParameters aMPSRequestParameters, AMPSDrawLoadEventListener aMPSDrawLoadEventListener) {
        super(context, aMPSRequestParameters, aMPSDrawLoadEventListener);
        this.ampsDrawLoadEventListener = aMPSDrawLoadEventListener;
    }

    @Override // xyz.adscope.amps.ad.draw.adapter.AMPSDrawAdAdapterListener
    public void onRender() {
        uploadLog(getWinAdSourceModel(), AMPSEventReportCode.EVENT_ADSOURCE_NATIVE_AD_RENDER, "", "", 0L);
    }

    @Override // xyz.adscope.amps.ad.draw.adapter.AMPSDrawAdAdapterListener
    public void onRenderFail(AMPSError aMPSError) {
        AdSourceModel winAdSourceModel = getWinAdSourceModel();
        uploadLog(winAdSourceModel, AMPSEventReportCode.EVENT_ADSOURCE_NATIVE_AD_RENDER_FAIL, winAdSourceModel != null ? winAdSourceModel.getErrorCode() : "", winAdSourceModel != null ? winAdSourceModel.getErrorMsg() : "", 0L);
    }

    @Override // xyz.adscope.amps.ad.draw.adapter.AMPSDrawAdAdapterListener
    public void onRenderSuccess() {
        uploadLog(getWinAdSourceModel(), AMPSEventReportCode.EVENT_ADSOURCE_NATIVE_AD_RENDER_SUCCESS, "", "", 0L);
    }
}
