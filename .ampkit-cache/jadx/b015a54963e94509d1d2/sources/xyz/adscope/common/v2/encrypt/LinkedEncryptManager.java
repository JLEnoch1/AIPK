package xyz.adscope.common.v2.encrypt;

import android.content.Context;
import xyz.adscope.common.v2.encrypt.impl.LinkedEncryptImpl;
import xyz.adscope.common.v2.singleton.IAbstractManager;

/* JADX INFO: loaded from: classes6.dex */
public class LinkedEncryptManager extends IAbstractManager<ILinkedEncrypt> {

    private static class InstanceHolder {
        private static LinkedEncryptManager instance = new LinkedEncryptManager();

        private InstanceHolder() {
        }
    }

    public static LinkedEncryptManager getInstance() {
        return InstanceHolder.instance;
    }

    private LinkedEncryptManager() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.v2.singleton.IAbstractManager
    public ILinkedEncrypt createNewImpl(Context context) {
        return new LinkedEncryptImpl();
    }
}
