package org.android.agoo.control;

import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import org.android.agoo.common.MsgDO;

/* JADX INFO: loaded from: classes5.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f24941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f24942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AgooFactory f24943c;

    f(AgooFactory agooFactory, String str, String str2) {
        this.f24943c = agooFactory;
        this.f24941a = str;
        this.f24942b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MsgDO msgDO = null;
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.i("AgooFactory", "clickMessage", "msgid", this.f24941a, "extData", this.f24942b);
            }
            if (TextUtils.isEmpty(this.f24941a)) {
                ALog.d("AgooFactory", "messageId == null", new Object[0]);
                return;
            }
            MsgDO msgDO2 = new MsgDO();
            try {
                String str = this.f24941a;
                msgDO2.msgIds = str;
                msgDO2.extData = this.f24942b;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "8";
                this.f24943c.updateMsgStatus(str, "8");
                this.f24943c.notifyManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th) {
                th = th;
                msgDO = msgDO2;
                try {
                    ALog.e("AgooFactory", "clickMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        this.f24943c.notifyManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
