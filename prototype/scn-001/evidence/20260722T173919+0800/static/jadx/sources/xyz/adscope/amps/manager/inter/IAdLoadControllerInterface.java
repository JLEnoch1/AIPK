package xyz.adscope.amps.manager.inter;

import xyz.adscope.amps.model.config.response.AdSourceModel;
import xyz.adscope.amps.model.config.response.SpaceModel;

/* JADX INFO: loaded from: classes6.dex */
public interface IAdLoadControllerInterface {
    void bidPrice();

    void cacheAdSource();

    void configManager();

    void dispatcher(AdSourceModel adSourceModel);

    void filter();

    SpaceModel getSpaceModel();

    void loadAd();

    void preLoad();

    void setHasLoadingSuccessAdResource();
}
