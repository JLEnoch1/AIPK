package xyz.adscope.common.v2.dev.oaid.cn.oa.helpers;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class VivoDeviceIDHelper {
    private static final String TAG = "VivoDeviceIDHelper";
    private Handler handler;
    private HandlerThread handlerThread;
    private Context mConetxt;
    private boolean isSupportIds = false;
    String oaid = null;

    public VivoDeviceIDHelper(Context context) {
        this.mConetxt = context;
    }

    private void f() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        this.handlerThread = handlerThread;
        handlerThread.start();
        this.handler = new Handler(this.handlerThread.getLooper()) { // from class: xyz.adscope.common.v2.dev.oaid.cn.oa.helpers.VivoDeviceIDHelper.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 11) {
                    VivoDeviceIDHelper.this.getContentResolver(message.getData().getInt("type"), message.getData().getString("appid"));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getContentResolver(int i, String str) {
        Cursor cursorQuery = this.mConetxt.getContentResolver().query(i != 0 ? null : Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
        if (cursorQuery != null) {
            string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : null;
            cursorQuery.close();
        }
        return string;
    }

    private boolean isSupportIds() {
        boolean zEquals = sysProperty("persist.sys.identifierid.supported", "0").equals("1");
        this.isSupportIds = zEquals;
        return zEquals;
    }

    private String sysProperty(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception e) {
            SDKLog.stack(e);
            return str2;
        }
    }

    private void timeCheck(int i, String str) {
        Message messageObtainMessage = this.handler.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", 0);
        if (i == 1 || i == 2) {
            bundle.putString("appid", str);
        }
        messageObtainMessage.setData(bundle);
        this.handler.sendMessage(messageObtainMessage);
    }

    public String getOaid() {
        Cursor cursorQuery = this.mConetxt.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
        if (cursorQuery != null) {
            string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : null;
            cursorQuery.close();
        }
        return string;
    }

    public String loge() {
        f();
        isSupportIds();
        if (!this.isSupportIds || this.oaid != null) {
            return null;
        }
        timeCheck(0, null);
        return null;
    }
}
