package xyz.adscope.amps.ad.unified;

import android.content.Context;
import xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdapter;
import xyz.adscope.amps.base.AMPSBaseAd;
import xyz.adscope.amps.base.AMPSBaseAdapter;
import xyz.adscope.amps.config.AMPSRequestParameters;
import xyz.adscope.amps.manager.AMPSBaseOpenApiManager;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSUnifiedNativeAd extends AMPSBaseAd<AMPSUnifiedNativeLoadEventListener> {
    private final AMPSUnifiedNativeLoadEventListener mListener;

    public AMPSUnifiedNativeAd(Context context, AMPSRequestParameters aMPSRequestParameters, AMPSUnifiedNativeLoadEventListener aMPSUnifiedNativeLoadEventListener) {
        super(context, aMPSRequestParameters, aMPSUnifiedNativeLoadEventListener);
        this.mListener = aMPSUnifiedNativeLoadEventListener;
    }

    @Override // xyz.adscope.amps.base.AMPSBaseAd
    public AMPSBaseOpenApiManager getAMPSOpenApiManager() {
        return new AMPSUnifiedNativeOpenApiManager(this.mContext, this.parameters, this.mListener);
    }

    public void pause() {
        AMPSBaseAdapter winAdSourceAdapter;
        AMPSBaseOpenApiManager aMPSBaseOpenApiManager = this.mAdLoadManager;
        if (aMPSBaseOpenApiManager == null || (winAdSourceAdapter = aMPSBaseOpenApiManager.getWinAdSourceAdapter()) == null || !(winAdSourceAdapter instanceof AMPSNativeAdapter)) {
            return;
        }
        ((AMPSNativeAdapter) winAdSourceAdapter).pause();
    }

    public void resume() {
        AMPSBaseAdapter winAdSourceAdapter;
        AMPSBaseOpenApiManager aMPSBaseOpenApiManager = this.mAdLoadManager;
        if (aMPSBaseOpenApiManager == null || (winAdSourceAdapter = aMPSBaseOpenApiManager.getWinAdSourceAdapter()) == null || !(winAdSourceAdapter instanceof AMPSNativeAdapter)) {
            return;
        }
        ((AMPSNativeAdapter) winAdSourceAdapter).resume();
    }
}
