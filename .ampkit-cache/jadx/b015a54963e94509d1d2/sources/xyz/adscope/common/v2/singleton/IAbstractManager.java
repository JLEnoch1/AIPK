package xyz.adscope.common.v2.singleton;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IAbstractManager<T> implements IBaseManagerSingleton<T> {
    private volatile T impl;

    protected abstract T createNewImpl(Context context);

    @Override // xyz.adscope.common.v2.singleton.IBaseManagerSingleton
    public T getOrCreateImplement(Context context) {
        if (this.impl == null) {
            synchronized (this) {
                if (this.impl == null) {
                    this.impl = createNewImpl(context);
                }
            }
        }
        return this.impl;
    }
}
