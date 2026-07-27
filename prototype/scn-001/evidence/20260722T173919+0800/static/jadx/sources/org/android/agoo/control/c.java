package org.android.agoo.control;

import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import org.android.agoo.common.MsgDO;

/* JADX INFO: loaded from: classes5.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AgooFactory f24934a;

    c(AgooFactory agooFactory) {
        this.f24934a = agooFactory;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<MsgDO> arrayListA = this.f24934a.messageService.a();
        if (arrayListA == null || arrayListA.size() <= 0) {
            return;
        }
        ALog.e("AgooFactory", "reportCacheMsg", "size", Integer.valueOf(arrayListA.size()));
        for (MsgDO msgDO : arrayListA) {
            if (msgDO != null) {
                msgDO.isFromCache = true;
                this.f24934a.notifyManager.report(msgDO, null);
            }
        }
    }
}
