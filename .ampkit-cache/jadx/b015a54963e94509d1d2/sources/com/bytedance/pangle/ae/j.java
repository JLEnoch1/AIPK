package com.bytedance.pangle.ae;

import android.os.RemoteException;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.cw;
import com.bytedance.pangle.log.IZeusReporter;
import com.bytedance.pangle.oq;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.r;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j extends cw.j {
    private static volatile j j;

    public static j xt() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.pangle.cw
    public boolean j(String str) {
        return PluginManager.getInstance().checkPluginInstalled(str);
    }

    @Override // com.bytedance.pangle.cw
    public boolean j(String str, String str2) {
        GlobalParam.getInstance().getReporter().saveRecord(IZeusReporter.ZEUS_STAGE_PLUGIN_INSTALL, "start install pkg:" + str + ", path:" + str2);
        return PluginManager.getInstance().syncInstall(str, new File(str2));
    }

    @Override // com.bytedance.pangle.cw
    public void j(int i, r rVar) throws RemoteException {
        Zeus.registerPluginStateListener(new cw(rVar, i));
    }

    @Override // com.bytedance.pangle.cw
    public void j(int i) throws RemoteException {
        ZeusPluginStateListener next;
        List<ZeusPluginStateListener> listCw = oq.j().cw();
        Iterator<ZeusPluginStateListener> it = listCw.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if ((next instanceof cw) && ((cw) next).j() == i) {
                break;
            }
        }
        if (next != null) {
            listCw.remove(next);
        }
    }

    @Override // com.bytedance.pangle.cw
    public int xt(String str) {
        return PluginManager.getInstance().getPlugin(str).getVersion();
    }
}
