package xyz.adscope.amps.ad.draw;

import java.util.List;
import xyz.adscope.amps.ad.draw.inter.AMPSDrawAdExpressInfo;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.manager.inter.AMPSLoadEventListener;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AMPSDrawLoadEventListener implements AMPSLoadEventListener {
    public abstract void onAmpsAdFailed(AMPSError aMPSError);

    public abstract void onAmpsAdLoad(List<AMPSDrawAdExpressInfo> list);
}
