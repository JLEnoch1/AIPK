package org.android.agoo.control;

import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import org.android.agoo.common.MsgDO;

/* JADX INFO: loaded from: classes5.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f24944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f24945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AgooFactory f24946c;

    g(AgooFactory agooFactory, String str, String str2) {
        this.f24946c = agooFactory;
        this.f24944a = str;
        this.f24945b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MsgDO msgDO = null;
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.i("AgooFactory", "dismissMessage", "msgid", this.f24944a, "extData", this.f24945b);
            }
            if (TextUtils.isEmpty(this.f24944a)) {
                ALog.d("AgooFactory", "messageId == null", new Object[0]);
                return;
            }
            MsgDO msgDO2 = new MsgDO();
            try {
                String str = this.f24944a;
                msgDO2.msgIds = str;
                msgDO2.extData = this.f24945b;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "9";
                this.f24946c.updateMsgStatus(str, "9");
                this.f24946c.notifyManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th) {
                th = th;
                msgDO = msgDO2;
                try {
                    ALog.e("AgooFactory", "clickMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        this.f24946c.notifyManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
