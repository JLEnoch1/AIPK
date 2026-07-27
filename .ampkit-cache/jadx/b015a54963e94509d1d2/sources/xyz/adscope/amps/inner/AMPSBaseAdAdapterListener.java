package xyz.adscope.amps.inner;

import xyz.adscope.amps.base.AMPSBaseAdapter;
import xyz.adscope.amps.common.AMPSError;

/* JADX INFO: loaded from: classes6.dex */
public interface AMPSBaseAdAdapterListener<T> {
    void onAdClicked(AMPSBaseAdapter aMPSBaseAdapter);

    void onAdDismiss(AMPSBaseAdapter aMPSBaseAdapter);

    void onAdFailed(AMPSBaseAdapter aMPSBaseAdapter, AMPSError aMPSError);

    void onAdLoaded(AMPSBaseAdapter aMPSBaseAdapter);

    void onAdShow(AMPSBaseAdapter aMPSBaseAdapter);

    void onAdShowFailed(AMPSBaseAdapter aMPSBaseAdapter, AMPSError aMPSError);
}
