package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.mf;
import defpackage.p54;
import defpackage.q44;

/* JADX INFO: loaded from: classes3.dex */
final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f9884c;

    private c0(long j, int i, Uri uri) {
        this.f9882a = j;
        this.f9883b = i;
        this.f9884c = uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableList<c0> a(String str, Uri uri) throws ParserException {
        byte b2;
        ImmutableList.a aVar = new ImmutableList.a();
        String[] strArrW0 = p54.W0(str, Constants.ACCEPT_TIME_SEPARATOR_SP);
        int length = strArrW0.length;
        char c2 = 0;
        int i = 0;
        while (i < length) {
            String str2 = strArrW0[i];
            String[] strArrW02 = p54.W0(str2, ";");
            int length2 = strArrW02.length;
            int i2 = 0;
            Uri uriB = null;
            int i3 = -1;
            long j = -9223372036854775807L;
            while (i2 < length2) {
                String str3 = strArrW02[i2];
                try {
                    String[] strArrX0 = p54.X0(str3, ContainerUtils.KEY_VALUE_DELIMITER);
                    String str4 = strArrX0[c2];
                    String str5 = strArrX0[1];
                    int iHashCode = str4.hashCode();
                    String[] strArr = strArrW0;
                    if (iHashCode != 113759) {
                        if (iHashCode != 116079) {
                            b2 = (iHashCode == 1524180539 && str4.equals("rtptime")) ? (byte) 2 : (byte) -1;
                        } else if (str4.equals("url")) {
                            b2 = 0;
                        }
                    } else if (str4.equals("seq")) {
                        b2 = 1;
                    }
                    if (b2 == 0) {
                        uriB = b(str5, uri);
                    } else if (b2 == 1) {
                        i3 = Integer.parseInt(str5);
                    } else {
                        if (b2 != 2) {
                            throw ParserException.createForMalformedManifest(str4, null);
                        }
                        j = Long.parseLong(str5);
                    }
                    i2++;
                    strArrW0 = strArr;
                    c2 = 0;
                } catch (Exception e) {
                    throw ParserException.createForMalformedManifest(str3, e);
                }
            }
            String[] strArr2 = strArrW0;
            if (uriB != null && uriB.getScheme() != null) {
                long j2 = j;
                if (i3 != -1 || j2 != -9223372036854775807L) {
                    aVar.a(new c0(j2, i3, uriB));
                    i++;
                    strArrW0 = strArr2;
                    c2 = 0;
                }
            }
            throw ParserException.createForMalformedManifest(str2, null);
        }
        return aVar.l();
    }

    @VisibleForTesting
    static Uri b(String str, Uri uri) {
        mf.a(((String) mf.e(uri.getScheme())).equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        String strValueOf = String.valueOf(str);
        Uri uri3 = Uri.parse(strValueOf.length() != 0 ? "rtsp://".concat(strValueOf) : new String("rtsp://"));
        String string = uri.toString();
        return ((String) mf.e(uri3.getHost())).equals(uri.getHost()) ? uri3 : string.endsWith(HXBridgeUtil.SPLIT_MARK) ? q44.e(string, str) : q44.e(string.concat(HXBridgeUtil.SPLIT_MARK), str);
    }
}
