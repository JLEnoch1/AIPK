package xyz.adscope.common.v2.thread.pool;

import android.content.Context;
import xyz.adscope.common.v2.singleton.IAbstractManager;

/* JADX INFO: loaded from: classes6.dex */
public class ScopeThreadPoolManager extends IAbstractManager<IBaseThreadPool> {

    private static class InstanceHolder {
        private static ScopeThreadPoolManager instance = new ScopeThreadPoolManager();

        private InstanceHolder() {
        }
    }

    public static ScopeThreadPoolManager getInstance() {
        return InstanceHolder.instance;
    }

    private ScopeThreadPoolManager() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.v2.singleton.IAbstractManager
    public IBaseThreadPool createNewImpl(Context context) {
        return new ScopeThreadPool();
    }
}
