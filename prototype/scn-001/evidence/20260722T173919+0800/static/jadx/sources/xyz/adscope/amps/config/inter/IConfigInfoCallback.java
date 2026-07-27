package xyz.adscope.amps.config.inter;

import xyz.adscope.amps.common.AMPSError;

/* JADX INFO: loaded from: classes6.dex */
public interface IConfigInfoCallback {
    void failCallBack(AMPSError aMPSError);

    void successCallBack();
}
