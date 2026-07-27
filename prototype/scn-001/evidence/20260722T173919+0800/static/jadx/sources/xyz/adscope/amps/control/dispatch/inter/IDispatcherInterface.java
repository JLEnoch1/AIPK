package xyz.adscope.amps.control.dispatch.inter;

import java.util.List;
import xyz.adscope.amps.model.config.response.AdSourceModel;

/* JADX INFO: loaded from: classes6.dex */
public interface IDispatcherInterface {
    List<AdSourceModel> biddingTimeOut();

    List<AdSourceModel> dispatch(AdSourceModel adSourceModel);

    void updateAdSourceAdStatus(List<AdSourceModel> list, int i);
}
