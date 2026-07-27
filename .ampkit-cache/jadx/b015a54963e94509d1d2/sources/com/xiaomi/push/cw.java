package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class cw {

    public static class a extends cv {
        public a() {
            super(1);
        }

        @Override // com.xiaomi.push.cv
        public String a(Context context, String str, List<bf> list) {
            URL url;
            if (list == null) {
                url = new URL(str);
            } else {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (bf bfVar : list) {
                    builderBuildUpon.appendQueryParameter(bfVar.a(), bfVar.b());
                }
                url = new URL(builderBuildUpon.toString());
            }
            return bg.a(context, url);
        }
    }

    static int a(int i, int i2) {
        return (((i2 + MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE) / 1448) * MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA) + 1080 + i + i2;
    }

    static int a(int i, int i2, int i3) {
        return (((i2 + 200) / 1448) * MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA) + 1011 + i2 + i + i3;
    }

    private static int a(cv cvVar, String str, List<bf> list, String str2) {
        if (cvVar.a() == 1) {
            return a(str.length(), a(str2));
        }
        if (cvVar.a() != 2) {
            return -1;
        }
        return a(str.length(), a(list), a(str2));
    }

    static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    static int a(List<bf> list) {
        int length = 0;
        for (bf bfVar : list) {
            if (!TextUtils.isEmpty(bfVar.a())) {
                length += bfVar.a().length();
            }
            if (!TextUtils.isEmpty(bfVar.b())) {
                length += bfVar.b().length();
            }
        }
        return length * 2;
    }

    public static String a(Context context, String str, List<bf> list) {
        return a(context, str, list, new a(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00aa A[Catch: MalformedURLException -> 0x00c3, TRY_ENTER, TryCatch #4 {MalformedURLException -> 0x00c3, blocks: (B:4:0x000f, B:6:0x0016, B:8:0x0020, B:11:0x0027, B:13:0x002d, B:14:0x0030, B:15:0x0035, B:17:0x003b, B:19:0x0044, B:21:0x004c, B:49:0x00aa, B:50:0x00bc), top: B:64:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context, String str, List<bf> list, cv cvVar, boolean z) {
        co coVar;
        IOException iOException;
        String str2;
        String str3;
        if (bg.b(context)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                if (z) {
                    co coVarM308a = cs.a().m308a(str);
                    if (coVarM308a != null) {
                        arrayList = coVarM308a.a(str);
                    }
                    coVar = coVarM308a;
                } else {
                    coVar = null;
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                String str4 = null;
                for (String str5 : arrayList) {
                    ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                    } catch (IOException e) {
                        iOException = e;
                        str2 = str4;
                    }
                    if (!cvVar.m317a(context, str5, (List<bf>) arrayList2)) {
                        return str4;
                    }
                    String strA = cvVar.a(context, str5, (List<bf>) arrayList2);
                    try {
                    } catch (IOException e2) {
                        e = e2;
                        str3 = strA;
                    }
                    if (!TextUtils.isEmpty(strA)) {
                        if (coVar != null) {
                            try {
                                coVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(cvVar, str5, arrayList2, strA));
                            } catch (IOException e3) {
                                iOException = e3;
                                str2 = strA;
                                if (coVar != null) {
                                    coVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(cvVar, str5, arrayList2, str2), iOException);
                                }
                                iOException.printStackTrace();
                                str4 = str2;
                            }
                        }
                        return strA;
                    }
                    if (coVar != null) {
                        str3 = strA;
                        try {
                            coVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(cvVar, str5, arrayList2, strA), null);
                        } catch (IOException e4) {
                            e = e4;
                            String str6 = str3;
                            iOException = e;
                            str2 = str6;
                            if (coVar != null) {
                            }
                            iOException.printStackTrace();
                            str4 = str2;
                        }
                    } else {
                        str3 = strA;
                    }
                    str4 = str3;
                }
                return str4;
            } catch (MalformedURLException e5) {
                e5.printStackTrace();
            }
        }
        return null;
    }
}
