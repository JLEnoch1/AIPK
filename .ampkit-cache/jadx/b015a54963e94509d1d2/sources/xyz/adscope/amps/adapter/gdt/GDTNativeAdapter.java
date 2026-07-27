package xyz.adscope.amps.adapter.gdt;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.nativ.ADSize;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.comm.constants.LoadAdParams;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdAdapterListener;
import xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdExpressListener;
import xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdapter;
import xyz.adscope.amps.ad.nativead.inter.AMPSNativeAdExpressInfo;
import xyz.adscope.amps.adapter.gdt.data.GDTNativeAd;
import xyz.adscope.amps.adapter.gdt.inner.BiddingRequestCallback;
import xyz.adscope.amps.adapter.gdt.model.BidResponseModel;
import xyz.adscope.amps.adapter.gdt.util.GDTBiddingRequestUtil;
import xyz.adscope.amps.base.AMPSBidResult;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.amps.common.AMPSEnum;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.common.AMPSErrorCode;
import xyz.adscope.amps.inner.AMPSAdBiddingListener;
import xyz.adscope.amps.model.AMPSAdapterModel;
import xyz.adscope.amps.tool.AMPSLogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class GDTNativeAdapter extends AMPSNativeAdapter {
    private List<NativeExpressADView> iNativeAdViews;
    private BidResponseModel mBidResponseModel;
    private String mToken;
    private NativeExpressAD nativeExpressAD;
    public Map<View, AMPSNativeAdExpressListener> ampsNativeAdExpressListenerMap = new HashMap();
    public NativeExpressAD.NativeExpressADListener nativeExpressADListener = new NativeExpressAD.NativeExpressADListener() { // from class: xyz.adscope.amps.adapter.gdt.GDTNativeAdapter.1
        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADClicked(NativeExpressADView nativeExpressADView) {
            AMPSNativeAdExpressListener aMPSNativeAdExpressListener;
            AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK loadNativeAd onADClicked");
            GDTNativeAdapter.this.onAdClicked();
            Map<View, AMPSNativeAdExpressListener> map = GDTNativeAdapter.this.ampsNativeAdExpressListenerMap;
            if (map == null || (aMPSNativeAdExpressListener = map.get(nativeExpressADView)) == null) {
                return;
            }
            aMPSNativeAdExpressListener.onAdClicked();
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADClosed(NativeExpressADView nativeExpressADView) {
            AMPSNativeAdExpressListener aMPSNativeAdExpressListener;
            AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK loadNativeAd onADClosed");
            GDTNativeAdapter.this.onAdDismiss();
            Map<View, AMPSNativeAdExpressListener> map = GDTNativeAdapter.this.ampsNativeAdExpressListenerMap;
            if (map == null || (aMPSNativeAdExpressListener = map.get(nativeExpressADView)) == null) {
                return;
            }
            aMPSNativeAdExpressListener.onAdClosed(nativeExpressADView);
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADExposure(NativeExpressADView nativeExpressADView) {
            AMPSNativeAdExpressListener aMPSNativeAdExpressListener;
            AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK loadNativeAd onADExposure");
            GDTNativeAdapter.this.onAdShow();
            Map<View, AMPSNativeAdExpressListener> map = GDTNativeAdapter.this.ampsNativeAdExpressListenerMap;
            if (map == null || (aMPSNativeAdExpressListener = map.get(nativeExpressADView)) == null) {
                return;
            }
            aMPSNativeAdExpressListener.onAdShow();
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
            AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK loadNativeAd onADLeftApplication");
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADLoaded(List<NativeExpressADView> list) {
            AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK loadNativeAd onADLoaded");
            if (list == null || list.size() < 1) {
                GDTNativeAdapter gDTNativeAdapter = GDTNativeAdapter.this;
                AMPSErrorCode.ChannelErrorEnum channelErrorEnum = AMPSErrorCode.ChannelErrorEnum.CHANNEL_ERROR_AD_IS_NULL;
                gDTNativeAdapter.onAdFailed(channelErrorEnum.getErrorCode(), channelErrorEnum.getErrorMsg());
                return;
            }
            GDTNativeAdapter.this.iNativeAdViews = list;
            NativeExpressADView nativeExpressADView = (NativeExpressADView) GDTNativeAdapter.this.iNativeAdViews.get(0);
            int ecpm = nativeExpressADView != null ? nativeExpressADView.getECPM() : 0;
            if (GDTNativeAdapter.this.isC2SAdSource()) {
                GDTNativeAdapter.this.onC2SBiddingSuccess(ecpm);
            } else {
                GDTNativeAdapter.this.onAdLoad();
            }
        }

        @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
        public void onNoAD(AdError adError) {
            String errorMsg;
            String str = "";
            if (adError != null) {
                str = adError.getErrorCode() + "";
                errorMsg = adError.getErrorMsg();
            } else {
                errorMsg = "";
            }
            AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK loadNativeAd onNoAD code:" + str + ";msg:" + errorMsg);
            GDTNativeAdapter.this.onAdFailed(str, errorMsg);
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onRenderFail(NativeExpressADView nativeExpressADView) {
            AMPSNativeAdExpressListener aMPSNativeAdExpressListener;
            AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK loadNativeAd onRenderFail");
            GDTNativeAdapter gDTNativeAdapter = GDTNativeAdapter.this;
            AMPSErrorCode.ChannelErrorEnum channelErrorEnum = AMPSErrorCode.ChannelErrorEnum.CHANNEL_ERROR_AD_RENDER_FAIL;
            gDTNativeAdapter.onAdShowFailed(channelErrorEnum.getErrorCode(), channelErrorEnum.getErrorMsg());
            GDTNativeAdapter.this.onRenderFail(new AMPSError(channelErrorEnum.getErrorCode(), channelErrorEnum.getErrorMsg()));
            Map<View, AMPSNativeAdExpressListener> map = GDTNativeAdapter.this.ampsNativeAdExpressListenerMap;
            if (map == null || (aMPSNativeAdExpressListener = map.get(nativeExpressADView)) == null) {
                return;
            }
            aMPSNativeAdExpressListener.onRenderFail(nativeExpressADView, channelErrorEnum.getErrorMsg(), Integer.parseInt(channelErrorEnum.getErrorCode()));
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
            AMPSNativeAdExpressListener aMPSNativeAdExpressListener;
            AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK loadNativeAd onRenderSuccess");
            GDTNativeAdapter.this.onRenderSuccess();
            Map<View, AMPSNativeAdExpressListener> map = GDTNativeAdapter.this.ampsNativeAdExpressListenerMap;
            if (map == null || (aMPSNativeAdExpressListener = map.get(nativeExpressADView)) == null) {
                return;
            }
            aMPSNativeAdExpressListener.onRenderSuccess(nativeExpressADView, 0.0f, 0.0f);
        }
    };

    @NonNull
    public static LoadAdParams getLoadAdParams(String str) {
        HashMap map = new HashMap();
        map.put("custom_key", str);
        map.put("staIn", "com.qq.e.demo");
        map.put("thrmei", "29232329");
        LoadAdParams loadAdParams = new LoadAdParams();
        loadAdParams.setDevExtra(map);
        return loadAdParams;
    }

    private ADSize getMyADSize() {
        int i = this.expressViewWidthDp;
        if (i <= 0) {
            i = -1;
        }
        int i2 = this.expressViewHeightDp;
        if (i2 <= 0) {
            i2 = -2;
        }
        return new ADSize(i, i2);
    }

    private void initSDK() {
        GDTInitMediation.getInstance().initSDK(this.mInitAdapterConfig, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void loadNativeAd() {
        int i;
        int i2;
        AMPSLogUtil.d(AMPSConstants.AMPS_LOG_TAG, "GDTSDK start loadNativeAd spaceId:" + this.mSpaceId);
        this.nativeExpressAD = TextUtils.isEmpty(this.mToken) ? new NativeExpressAD(this.mContext, getMyADSize(), this.mSpaceId, this.nativeExpressADListener) : new NativeExpressAD(this.mContext, getMyADSize(), this.mSpaceId, this.nativeExpressADListener, this.mToken);
        VideoOption.Builder builder = new VideoOption.Builder();
        if (this.autoPlayPolicy == AMPSEnum.AutoPlayEnum.NO_AUTO_PLAY.getAutoPlayValue()) {
            i = 2;
        } else {
            if (this.autoPlayPolicy != AMPSEnum.AutoPlayEnum.WIFI_AUTO_PLAY.getAutoPlayValue()) {
                if (this.autoPlayPolicy == AMPSEnum.AutoPlayEnum.HAS_NET_AUTO_PLAY.getAutoPlayValue()) {
                    builder.setAutoPlayPolicy(1);
                }
                builder.setAutoPlayMuted(!this.isVolumeOn);
                builder.setDetailPageMuted(!this.isVolumeOn);
                this.nativeExpressAD.setVideoOption(builder.build());
                i2 = this.videoMaxTime;
                if (i2 > 0) {
                    this.nativeExpressAD.setMaxVideoDuration(i2);
                }
                this.nativeExpressAD.loadAD(this.adCount, null);
            }
            i = 0;
        }
        builder.setAutoPlayPolicy(i);
        builder.setAutoPlayMuted(!this.isVolumeOn);
        builder.setDetailPageMuted(!this.isVolumeOn);
        this.nativeExpressAD.setVideoOption(builder.build());
        i2 = this.videoMaxTime;
        if (i2 > 0) {
        }
        this.nativeExpressAD.loadAD(this.adCount, null);
    }

    private void startS2SBidding() {
        GDTBiddingRequestUtil.getBidResponse(this.mContext, this.mServerUrl, this.mAppId, this.mSpaceId, this.mFloorEcpm, new BiddingRequestCallback() { // from class: xyz.adscope.amps.adapter.gdt.GDTNativeAdapter.2
            @Override // xyz.adscope.amps.adapter.gdt.inner.BiddingRequestCallback
            public void fail(int i, String str) {
                GDTNativeAdapter.this.onS2SBiddingFail(i + "", str);
            }

            @Override // xyz.adscope.amps.adapter.gdt.inner.BiddingRequestCallback
            public void success(String str, int i, BidResponseModel bidResponseModel) {
                if (bidResponseModel == null) {
                    return;
                }
                GDTNativeAdapter.this.mToken = str;
                GDTNativeAdapter.this.mBidResponseModel = bidResponseModel;
                GDTNativeAdapter.this.onS2SBiddingSuccess(i);
            }
        });
    }

    @Override // xyz.adscope.amps.base.AMPSBaseAdapter
    public void destroy() {
        super.destroy();
        try {
            if (this.nativeExpressAD != null) {
                this.nativeExpressAD = null;
            }
            List<NativeExpressADView> list = this.iNativeAdViews;
            if (list != null) {
                list.clear();
                this.iNativeAdViews = null;
            }
            Map<View, AMPSNativeAdExpressListener> map = this.ampsNativeAdExpressListenerMap;
            if (map != null) {
                map.clear();
                this.ampsNativeAdExpressListenerMap = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // xyz.adscope.amps.base.AMPSBaseAdapter
    public Map<String, Object> getMediaExtraInfo() {
        NativeExpressADView nativeExpressADView;
        List<NativeExpressADView> list = this.iNativeAdViews;
        if (list == null || list.size() < 1 || (nativeExpressADView = this.iNativeAdViews.get(0)) == null) {
            return null;
        }
        return nativeExpressADView.getExtraInfo();
    }

    @Override // xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdapter
    public List<AMPSNativeAdExpressInfo> getNativeListInfo() {
        ArrayList arrayList = new ArrayList();
        List<NativeExpressADView> list = this.iNativeAdViews;
        if (list != null && list.size() > 0) {
            for (NativeExpressADView nativeExpressADView : this.iNativeAdViews) {
                int ecpm = this.mAdEcpm;
                if (this.isBidding && nativeExpressADView != null) {
                    ecpm = nativeExpressADView.getECPM();
                }
                arrayList.add(new GDTNativeAd(nativeExpressADView, this, ecpm));
            }
        }
        return arrayList;
    }

    @Override // xyz.adscope.amps.base.AMPSBaseAdapter
    public boolean isValid() {
        if (this.nativeExpressAD == null) {
            return false;
        }
        List<NativeExpressADView> list = this.iNativeAdViews;
        NativeExpressADView nativeExpressADView = (list == null || list.size() <= 0) ? null : this.iNativeAdViews.get(0);
        if (nativeExpressADView == null) {
            return false;
        }
        return nativeExpressADView.isValid();
    }

    @Override // xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdapter, xyz.adscope.amps.base.AMPSBaseAdapter
    public void loadNetworkAd(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSNativeAdAdapterListener aMPSNativeAdAdapterListener) {
        super.loadNetworkAd(context, aMPSAdapterModel, aMPSNativeAdAdapterListener);
        if (isC2SAdSource() && this.nativeExpressAD != null) {
            onAdLoad();
        } else {
            initSDK();
            loadNativeAd();
        }
    }

    @Override // xyz.adscope.amps.base.AMPSBaseAdapter
    public void sendLossNotice(AMPSBidResult aMPSBidResult) {
        NativeExpressADView nativeExpressADView;
        if (aMPSBidResult == null) {
            return;
        }
        try {
            if (!isC2SAdSource()) {
                if (isS2SAdSource()) {
                    GDTBiddingRequestUtil.sendLossNotice(this.mBidResponseModel, aMPSBidResult.getEcpm(), aMPSBidResult.getReason(), this.mPublicKey);
                }
            } else {
                List<NativeExpressADView> list = this.iNativeAdViews;
                if (list == null || list.size() == 0 || (nativeExpressADView = this.iNativeAdViews.get(0)) == null) {
                    return;
                }
                GDTAdManagerHolder.sendLossNotification(nativeExpressADView, aMPSBidResult.getReason());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // xyz.adscope.amps.base.AMPSBaseAdapter
    public void sendWinNotice(AMPSBidResult aMPSBidResult) {
        NativeExpressADView nativeExpressADView;
        try {
            List<NativeExpressADView> list = this.iNativeAdViews;
            if (list == null || list.size() == 0 || (nativeExpressADView = this.iNativeAdViews.get(0)) == null) {
                return;
            }
            int ecpm = nativeExpressADView.getECPM();
            if (isC2SAdSource()) {
                GDTAdManagerHolder.sendWinNotification(nativeExpressADView, ecpm);
            } else if (isS2SAdSource()) {
                GDTBiddingRequestUtil.sendWinNotice(this.mBidResponseModel, this.mPublicKey);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setAMPSNativeAdExpressListener(View view, AMPSNativeAdExpressListener aMPSNativeAdExpressListener) {
        if (view == null || aMPSNativeAdExpressListener == null) {
            return;
        }
        try {
            Map<View, AMPSNativeAdExpressListener> map = this.ampsNativeAdExpressListenerMap;
            if (map == null) {
                return;
            }
            map.put(view, aMPSNativeAdExpressListener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // xyz.adscope.amps.ad.nativead.adapter.AMPSNativeAdapter, xyz.adscope.amps.base.AMPSBaseAdapter
    public void startBid(Context context, AMPSAdapterModel aMPSAdapterModel, AMPSAdBiddingListener aMPSAdBiddingListener) {
        super.startBid(context, aMPSAdapterModel, aMPSAdBiddingListener);
        initSDK();
        if (isC2SAdSource()) {
            loadNativeAd();
        } else if (isS2SAdSource()) {
            startS2SBidding();
        }
    }
}
