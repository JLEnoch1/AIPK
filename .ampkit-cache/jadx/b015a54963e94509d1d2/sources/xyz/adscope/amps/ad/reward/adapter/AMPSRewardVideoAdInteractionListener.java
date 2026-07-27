package xyz.adscope.amps.ad.reward.adapter;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface AMPSRewardVideoAdInteractionListener {
    void onRewardArrived(boolean z, int i, Map<String, Object> map);

    void onVideoComplete();

    void onVideoError();
}
