package xyz.adscope.common.v2.crash;

import android.content.Context;
import xyz.adscope.common.v2.singleton.IAbstractManager;

/* JADX INFO: loaded from: classes6.dex */
public class ScopeCrashHandlerManager extends IAbstractManager<IScopeCrashHandler> {

    private static class InstanceHolder {
        private static ScopeCrashHandlerManager instance = new ScopeCrashHandlerManager();

        private InstanceHolder() {
        }
    }

    public static ScopeCrashHandlerManager getInstance() {
        return InstanceHolder.instance;
    }

    private ScopeCrashHandlerManager() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.v2.singleton.IAbstractManager
    public IScopeCrashHandler createNewImpl(Context context) {
        return new ScopeCrashHandler(context);
    }
}
