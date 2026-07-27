package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.ss.android.socialbase.downloader.jy.j;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class za5 extends ea5 {
    public za5(Context context, j jVar, String str) {
        super(context, jVar, str);
    }

    public static String b(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            stringBuffer.append(entry.getKey());
            stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
            stringBuffer.append(URLEncoder.encode(entry.getValue()));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        return string.endsWith("&") ? string.substring(0, string.length() - 1) : string;
    }

    @Override // defpackage.ni5
    public Intent xt() {
        String strCw = this.f20429b.cw("s");
        String strB = iz4.b(this.f20429b.cw("bb"), strCw);
        if (!TextUtils.isEmpty(strB) && strB.split(Constants.ACCEPT_TIME_SEPARATOR_SP).length == 2) {
            String strB2 = iz4.b(this.f20429b.cw("bc"), strCw);
            if (!TextUtils.isEmpty(strB2) && strB2.split(Constants.ACCEPT_TIME_SEPARATOR_SP).length == 2) {
                String[] strArrSplit = strB.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String[] strArrSplit2 = strB2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String strB3 = iz4.b(this.f20429b.cw("bd"), strCw);
                String strB4 = iz4.b(this.f20429b.cw("be"), strCw);
                String strB5 = iz4.b(this.f20429b.cw("bf"), strCw);
                HashMap map = new HashMap();
                map.put(strArrSplit[0], strArrSplit[1]);
                map.put(strArrSplit2[0], strArrSplit2[1]);
                map.put(strB3, this.f20430c);
                Intent intent = new Intent();
                intent.setAction(strB5);
                intent.setData(Uri.parse(strB4 + b(map)));
                intent.addFlags(268468224);
                return intent;
            }
        }
        return null;
    }
}
