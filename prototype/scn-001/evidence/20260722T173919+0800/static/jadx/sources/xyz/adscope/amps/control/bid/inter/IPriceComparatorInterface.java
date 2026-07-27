package xyz.adscope.amps.control.bid.inter;

import xyz.adscope.amps.model.config.response.AdSourceModel;

/* JADX INFO: loaded from: classes6.dex */
public interface IPriceComparatorInterface {
    void comparePriceTimeout();

    int getComparePriceResult(AdSourceModel adSourceModel);

    AdSourceModel getWinAdSourceModel();
}
