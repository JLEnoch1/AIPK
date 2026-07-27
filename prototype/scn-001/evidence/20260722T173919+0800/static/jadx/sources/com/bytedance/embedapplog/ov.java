package com.bytedance.embedapplog;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import com.bytedance.embedapplog.av;
import com.bytedance.embedapplog.oq;
import com.bytedance.embedapplog.tk;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
final class ov implements tk {
    private final tk j;
    private wf<Boolean> xt;

    ov() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String cw(Context context) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
        } catch (Exception e) {
            uc.j(e);
        }
        Signature[] signatureArr = packageInfo != null ? packageInfo.signatures : null;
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
                    return sb.toString();
                }
            } catch (Exception e2) {
                uc.j(e2);
            }
        }
        return null;
    }

    @Override // com.bytedance.embedapplog.tk
    public tk.j xt(final Context context) {
        if (this.j != null && !this.xt.xt(new Object[0]).booleanValue()) {
            return this.j.xt(context);
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        String str = (String) new oq(context, intent, new oq.xt<av, String>() { // from class: com.bytedance.embedapplog.ov.2
            @Override // com.bytedance.embedapplog.oq.xt
            /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
            public av j(IBinder iBinder) {
                return av.j.j(iBinder);
            }

            @Override // com.bytedance.embedapplog.oq.xt
            public String j(av avVar) {
                if (avVar == null) {
                    return null;
                }
                String strCw = ov.this.cw(context);
                if (TextUtils.isEmpty(strCw)) {
                    return null;
                }
                return avVar.j(context.getPackageName(), strCw, "OUID");
            }
        }).j();
        tk.j jVar = new tk.j();
        jVar.xt = str;
        return jVar;
    }

    ov(tk tkVar) {
        this.xt = new wf<Boolean>() { // from class: com.bytedance.embedapplog.ov.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.embedapplog.wf
            /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
            public Boolean j(Object... objArr) {
                try {
                    PackageInfo packageInfo = ((Context) objArr[0]).getPackageManager().getPackageInfo("com.heytap.openid", 0);
                    if (packageInfo == null) {
                        return Boolean.FALSE;
                    }
                    return Boolean.valueOf((Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : (long) packageInfo.versionCode) >= 1);
                } catch (PackageManager.NameNotFoundException unused) {
                    return Boolean.FALSE;
                } catch (Throwable th) {
                    uc.j(th);
                    return Boolean.FALSE;
                }
            }
        };
        this.j = tkVar;
    }

    @Override // com.bytedance.embedapplog.tk
    public boolean j(Context context) {
        if (context == null) {
            return false;
        }
        Boolean boolXt = this.xt.xt(context);
        return (this.j == null || boolXt.booleanValue()) ? boolXt.booleanValue() : this.j.j(context);
    }
}
