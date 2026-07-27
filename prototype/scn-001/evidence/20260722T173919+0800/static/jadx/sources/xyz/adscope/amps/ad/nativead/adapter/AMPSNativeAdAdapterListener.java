package xyz.adscope.amps.ad.nativead.adapter;

import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.inner.AMPSBaseAdAdapterListener;

/* JADX INFO: loaded from: classes6.dex */
public interface AMPSNativeAdAdapterListener<T> extends AMPSBaseAdAdapterListener {
    void onRender();

    void onRenderFail(AMPSError aMPSError);

    void onRenderSuccess();
}
