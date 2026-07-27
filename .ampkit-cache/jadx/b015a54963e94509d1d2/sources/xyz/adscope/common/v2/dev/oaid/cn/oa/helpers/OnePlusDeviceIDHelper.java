package xyz.adscope.common.v2.dev.oaid.cn.oa.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import com.netease.nimlib.sdk.SDKOptions;
import java.security.MessageDigest;
import xyz.adscope.common.v2.dev.oaid.cn.oa.helpers.DevicesIDsHelper;
import xyz.adscope.common.v2.dev.oaid.cn.oa.interfaces.OnePlusIDInterface;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class OnePlusDeviceIDHelper {
    private static final String TAG = "OnePlusDeviceIDHelper";
    private Context mContext;
    OnePlusIDInterface onePlusIDInterface;

    /* JADX INFO: renamed from: sign, reason: collision with root package name */
    private String f28229sign;
    public String oaid = "OUID";
    ServiceConnection serviceConnection = new ServiceConnection() { // from class: xyz.adscope.common.v2.dev.oaid.cn.oa.helpers.OnePlusDeviceIDHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            OnePlusDeviceIDHelper.this.onePlusIDInterface = OnePlusIDInterface.up.genInterface(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            OnePlusDeviceIDHelper.this.onePlusIDInterface = null;
        }
    };

    public OnePlusDeviceIDHelper(Context context) {
        this.mContext = context;
    }

    private boolean isSupportOppo() {
        try {
            PackageInfo packageInfo = this.mContext.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            if (packageInfo == null) {
                return false;
            }
            return (Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : (long) packageInfo.versionCode) >= 1;
        } catch (Exception e) {
            SDKLog.stack(e);
            return true;
        }
    }

    private String realoGetIds(String str) {
        Signature[] signatureArr;
        String packageName = this.mContext.getPackageName();
        if (this.f28229sign == null) {
            String string = null;
            try {
                signatureArr = this.mContext.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Exception e) {
                SDKLog.stack(e);
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : bArrDigest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        string = sb.toString();
                    }
                } catch (Exception e2) {
                    SDKLog.stack(e2);
                }
            }
            this.f28229sign = string;
        }
        return ((OnePlusIDInterface.up.down) this.onePlusIDInterface).getSerID(packageName, this.f28229sign, str);
    }

    public String getID(DevicesIDsHelper.AppIdsUpdater appIdsUpdater) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot run on MainThread");
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        if (this.mContext.bindService(intent, this.serviceConnection, 1)) {
            try {
                SystemClock.sleep(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
            } catch (Exception e) {
                SDKLog.stack(e);
            }
            if (this.onePlusIDInterface != null) {
                String strRealoGetIds = realoGetIds("OUID");
                if (appIdsUpdater == null) {
                    return strRealoGetIds;
                }
                appIdsUpdater.OnIdsValid(strRealoGetIds);
                return strRealoGetIds;
            }
        }
        return null;
    }
}
