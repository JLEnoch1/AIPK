package xyz.adscope.amps.config.inter;

import android.content.Context;
import xyz.adscope.amps.model.AMPSGlobalModel;

/* JADX INFO: loaded from: classes6.dex */
public interface IConfigInterface {
    boolean checkConfig();

    void initConfigureFile(AMPSGlobalModel aMPSGlobalModel, IConfigInfoCallback iConfigInfoCallback);

    void requestConfigureFile(AMPSGlobalModel aMPSGlobalModel, IConfigInfoCallback iConfigInfoCallback);

    void schedulerUpdateConfigureFile();

    void setContext(Context context);

    void updateConfigureFile(AMPSGlobalModel aMPSGlobalModel, String str);
}
