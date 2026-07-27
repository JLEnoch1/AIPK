package xyz.adscope.common.v2.location;

import android.content.Context;
import xyz.adscope.common.v2.singleton.IAbstractManager;

/* JADX INFO: loaded from: classes6.dex */
public class LocationManager extends IAbstractManager<ILocationHolder> {

    private static class InstanceHolder {
        private static LocationManager instance = new LocationManager();

        private InstanceHolder() {
        }
    }

    public static LocationManager getInstance() {
        return InstanceHolder.instance;
    }

    private LocationManager() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.v2.singleton.IAbstractManager
    public ILocationHolder createNewImpl(Context context) {
        return new LocationUpdater(context);
    }
}
