package xyz.adscope.common.analyse.publish;

import android.content.Context;
import xyz.adscope.common.k;
import xyz.adscope.common.v2.singleton.IAbstractManager;

/* JADX INFO: loaded from: classes6.dex */
public class CommonAnalyserManager extends IAbstractManager<IEventAnalyser> {

    private static class InstanceHolder {
        private static CommonAnalyserManager instance = new CommonAnalyserManager();

        private InstanceHolder() {
        }
    }

    public static CommonAnalyserManager getInstance() {
        return InstanceHolder.instance;
    }

    private CommonAnalyserManager() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.v2.singleton.IAbstractManager
    public IEventAnalyser createNewImpl(Context context) {
        return new k().a(context);
    }
}
