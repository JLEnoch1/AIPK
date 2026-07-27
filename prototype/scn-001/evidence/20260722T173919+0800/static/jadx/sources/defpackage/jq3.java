package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.widget.TextView;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.R;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class jq3 {
    public static String a(String str, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(HXBridgeUtil.UNDERLINE_STR);
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        return h64.e(Integer.valueOf(Math.abs(c(Integer.valueOf(sb.hashCode())))));
    }

    @SuppressLint({"StringFormatMatches"})
    public static String b(Context context, String str, int i) {
        return jv2.j(str) ? context.getString(R.string.picture_message_video_max_num, Integer.valueOf(i)) : jv2.g(str) ? context.getString(R.string.picture_message_audio_max_num, Integer.valueOf(i)) : context.getString(R.string.picture_message_max_num, Integer.valueOf(i));
    }

    public static final int c(Object obj) {
        if (obj == null) {
            return 0;
        }
        int iHashCode = obj.hashCode();
        return iHashCode ^ (iHashCode >>> 16);
    }

    public static String d(String str) {
        return str.substring(0, str.lastIndexOf(".")) + HXBridgeUtil.UNDERLINE_STR + c90.c() + str.substring(str.lastIndexOf("."));
    }

    public static String e(String str, String str2) {
        return str.substring(0, str.lastIndexOf(".")) + str2;
    }

    public static int f(String str) {
        if (Pattern.compile("^[-\\+]?[\\d]+$").matcher(str).matches()) {
            return Integer.valueOf(str).intValue();
        }
        return 0;
    }

    public static void g(TextView textView, int i) {
        String strTrim = textView.getText().toString().trim();
        String string = i == jv2.o() ? textView.getContext().getString(R.string.picture_empty_audio_title) : textView.getContext().getString(R.string.picture_empty_title);
        String str = string + strTrim;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new RelativeSizeSpan(0.8f), string.length(), str.length(), 33);
        textView.setText(spannableString);
    }
}
