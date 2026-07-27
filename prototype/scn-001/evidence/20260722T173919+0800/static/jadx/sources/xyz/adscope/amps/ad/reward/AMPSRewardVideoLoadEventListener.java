package xyz.adscope.amps.ad.reward;

import java.util.Map;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.manager.inter.AMPSLoadEventListener;

/* JADX INFO: loaded from: classes6.dex */
public interface AMPSRewardVideoLoadEventListener extends AMPSLoadEventListener {
    void onAmpsAdCached();

    void onAmpsAdDismiss();

    void onAmpsAdFailed(AMPSError aMPSError);

    void onAmpsAdLoad();

    void onAmpsAdRewardArrived(boolean z, int i, Map<String, Object> map);

    void onAmpsAdShow();

    void onAmpsAdVideoClick();

    void onAmpsAdVideoComplete();

    void onAmpsAdVideoError();
}
