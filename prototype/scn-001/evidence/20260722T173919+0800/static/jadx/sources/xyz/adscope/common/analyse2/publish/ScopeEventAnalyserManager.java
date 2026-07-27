package xyz.adscope.common.analyse2.publish;

import android.content.Context;
import xyz.adscope.common.j;
import xyz.adscope.common.v2.singleton.IAbstractManager;

/* JADX INFO: loaded from: classes6.dex */
public class ScopeEventAnalyserManager extends IAbstractManager<IScopeEventAnalyser> {

    private static class InstanceHolder {
        private static ScopeEventAnalyserManager instance = new ScopeEventAnalyserManager();

        private InstanceHolder() {
        }
    }

    public static ScopeEventAnalyserManager getInstance() {
        return InstanceHolder.instance;
    }

    private ScopeEventAnalyserManager() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.v2.singleton.IAbstractManager
    public IScopeEventAnalyser createNewImpl(Context context) {
        return new j().a(context);
    }
}
