package defpackage;

import android.util.Log;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.ShareSDK;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class pi3 extends k0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(ni3 ni3Var) {
        super(ni3Var);
        pn1.f(ni3Var, "shareCompleteHandler");
    }

    private final void b(Platform platform, String str, String str2, String str3, String str4, String str5) {
        Platform.ShareParams shareParams = new Platform.ShareParams();
        shareParams.setUrl(str3);
        shareParams.setText(str2);
        shareParams.setTitle(str);
        shareParams.setImageUrl(str4);
        shareParams.setImagePath(str5);
        platform.setPlatformActionListener(this);
        shareParams.setShareType(2);
        platform.share(shareParams);
    }

    private final void c(Platform platform, String str, String str2) {
        Platform.ShareParams shareParams = new Platform.ShareParams();
        shareParams.setText(str2);
        shareParams.setTitle(str);
        platform.setPlatformActionListener(this);
        shareParams.setShareType(1);
        platform.share(shareParams);
    }

    private final void d(Platform platform, String str, String str2, String str3, String str4, String str5) {
        Platform.ShareParams shareParams = new Platform.ShareParams();
        shareParams.setUrl(str3);
        shareParams.setText(str2);
        shareParams.setTitle(str);
        shareParams.setImageUrl(str4);
        platform.setPlatformActionListener(this);
        shareParams.setShareType(4);
        platform.share(shareParams);
    }

    public void a(JSONObject jSONObject) {
        pn1.f(jSONObject, "params");
        String strOptString = jSONObject.optString("channel");
        String strOptString2 = jSONObject.optString("url");
        String strOptString3 = jSONObject.optString("type");
        String strOptString4 = jSONObject.optString("text");
        String strOptString5 = jSONObject.optString("title");
        String strOptString6 = jSONObject.optString("imageUrl");
        String strOptString7 = jSONObject.optString("imagePath");
        Platform platform = ShareSDK.getPlatform(strOptString);
        Log.i(">>>>>>share", "channel:" + strOptString + "; type:" + strOptString3 + "; url:" + strOptString2 + "; text:" + strOptString4 + ", title:" + strOptString5 + ", imageUrl:" + strOptString6 + ", imagePath:" + strOptString7);
        if (platform != null) {
            pn1.e(strOptString3, "type");
            Locale locale = Locale.getDefault();
            pn1.e(locale, "getDefault()");
            String upperCase = strOptString3.toUpperCase(locale);
            pn1.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
            int iHashCode = upperCase.hashCode();
            if (iHashCode == 2448015) {
                if (upperCase.equals("PAGE")) {
                    d(platform, strOptString5, strOptString4, strOptString2, strOptString6, strOptString7);
                }
            } else if (iHashCode == 2571565) {
                if (upperCase.equals("TEXT")) {
                    c(platform, strOptString5, strOptString4);
                }
            } else if (iHashCode == 69775675 && upperCase.equals("IMAGE")) {
                b(platform, strOptString5, strOptString4, strOptString2, strOptString6, strOptString7);
            }
        }
    }
}
