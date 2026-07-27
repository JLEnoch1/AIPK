package xyz.adscope.common.v2.beta;

import android.content.Context;
import xyz.adscope.common.v2.singleton.IAbstractManager;

/* JADX INFO: loaded from: classes6.dex */
public class BetaTestManager extends IAbstractManager<IBetaTest> {

    private static class InstanceHolder {
        private static BetaTestManager instance = new BetaTestManager();

        private InstanceHolder() {
        }
    }

    public static BetaTestManager getInstance() {
        return InstanceHolder.instance;
    }

    private BetaTestManager() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.v2.singleton.IAbstractManager
    public IBetaTest createNewImpl(Context context) {
        return new BetaTestImpl();
    }
}
