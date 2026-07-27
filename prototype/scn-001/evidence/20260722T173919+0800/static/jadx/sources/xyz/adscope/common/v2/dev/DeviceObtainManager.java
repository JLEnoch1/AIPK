package xyz.adscope.common.v2.dev;

import android.content.Context;
import xyz.adscope.common.v2.singleton.IAbstractManager;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceObtainManager extends IAbstractManager<IDeviceInterface> {

    private static class InstanceHolder {
        private static DeviceObtainManager instance = new DeviceObtainManager();

        private InstanceHolder() {
        }
    }

    public static DeviceObtainManager getInstance() {
        return InstanceHolder.instance;
    }

    private DeviceObtainManager() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xyz.adscope.common.v2.singleton.IAbstractManager
    public IDeviceInterface createNewImpl(Context context) {
        return new DeviceObtain(context);
    }
}
