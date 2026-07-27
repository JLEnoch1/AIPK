package xyz.adscope.amps.init.inter;

import xyz.adscope.amps.common.AMPSError;

/* JADX INFO: loaded from: classes6.dex */
public interface IAMPSChannelInitCallBack {
    void failCallBack(AMPSError aMPSError);

    void successCallBack();
}
