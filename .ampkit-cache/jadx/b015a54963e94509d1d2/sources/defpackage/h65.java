package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.ss.android.socialbase.downloader.jy.j;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class h65 extends ea5 {
    private String d;
    private String e;

    public h65(Context context, j jVar, String str, String str2, String str3) {
        super(context, jVar, str);
        this.d = str2;
        this.e = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    @Override // defpackage.ni5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent xt() {
        String str;
        String strCw = this.f20429b.cw("s");
        String strB = iz4.b(this.f20429b.cw("ak"), strCw);
        String strB2 = iz4.b(this.f20429b.cw("am"), strCw);
        String strB3 = iz4.b(this.f20429b.cw("an"), strCw);
        String strSubstring = null;
        if (!TextUtils.isEmpty(strB3) && strB3.split(Constants.ACCEPT_TIME_SEPARATOR_SP).length == 2) {
            String[] strArrSplit = strB3.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            String strB4 = iz4.b(this.f20429b.cw("al"), strCw);
            String strB5 = iz4.b(this.f20429b.cw(LiveConfigKey.AUDIO), strCw);
            if (!TextUtils.isEmpty(strB5) && strB5.split(Constants.ACCEPT_TIME_SEPARATOR_SP).length == 2) {
                String[] strArrSplit2 = strB5.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                JSONObject jSONObjectR = this.f20429b.r("download_dir");
                if (jSONObjectR != null) {
                    String strOptString = jSONObjectR.optString("dir_name");
                    if (TextUtils.isEmpty(strOptString) || !strOptString.contains("%s")) {
                        str = this.e;
                        strSubstring = str;
                        if (strSubstring.length() > 255) {
                            strSubstring = strB4.substring(strSubstring.length() - 255);
                        }
                    } else {
                        try {
                            str = String.format(strOptString, this.e);
                        } catch (Throwable unused) {
                            str = this.e;
                        }
                        strSubstring = str;
                        if (strSubstring.length() > 255) {
                        }
                    }
                }
                Intent intent = new Intent(strB);
                intent.putExtra(strArrSplit2[0], strArrSplit2[1]);
                intent.putExtra(strB2, this.d);
                intent.putExtra(strB4, strSubstring);
                intent.putExtra(strArrSplit[0], Integer.parseInt(strArrSplit[1]));
                intent.addFlags(268468224);
                return intent;
            }
        }
        return null;
    }
}
