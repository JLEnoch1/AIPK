package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.hi;
import com.xiaomi.push.hj;
import com.xiaomi.push.hp;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f19791a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static SimpleDateFormat f1083a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static AtomicLong f1084a = new AtomicLong(0);

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f1083a = simpleDateFormat;
        f19791a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    private static ie a(String str, String str2, hi hiVar) {
        return new ie("-1", false).d(str).b(str2).a(com.xiaomi.push.y.a(ip.a(hiVar))).c(hp.UploadTinyData.f652a);
    }

    public static synchronized String a() {
        String str;
        str = f1083a.format(Long.valueOf(System.currentTimeMillis()));
        if (!TextUtils.equals(f19791a, str)) {
            f1084a.set(0L);
            f19791a = str;
        }
        return str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f1084a.incrementAndGet();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<ie> a(List<hj> list, String str, String str2, int i) {
        int length;
        String str3;
        if (list == null) {
            str3 = "requests can not be null in TinyDataHelper.transToThriftObj().";
        } else {
            if (list.size() != 0) {
                ArrayList<ie> arrayList = new ArrayList<>();
                hi hiVar = new hi();
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    hj hjVar = list.get(i3);
                    if (hjVar != null) {
                        if (hjVar.m514a() == null || !hjVar.m514a().containsKey("item_size")) {
                            length = 0;
                        } else {
                            String str4 = hjVar.m514a().get("item_size");
                            if (TextUtils.isEmpty(str4)) {
                                length = 0;
                                if (hjVar.m514a().size() != 1) {
                                }
                            } else {
                                try {
                                    length = Integer.parseInt(str4);
                                } catch (Exception unused) {
                                    length = 0;
                                }
                                if (hjVar.m514a().size() != 1) {
                                    hjVar.a((Map<String, String>) null);
                                } else {
                                    hjVar.m514a().remove("item_size");
                                }
                            }
                        }
                        if (length <= 0) {
                            length = ip.a(hjVar).length;
                        }
                        if (length > i) {
                            com.xiaomi.channel.commonutils.logger.b.d("TinyData is too big, ignore upload request item:" + hjVar.d());
                        } else {
                            if (i2 + length > i) {
                                arrayList.add(a(str, str2, hiVar));
                                hiVar = new hi();
                                i2 = 0;
                            }
                            hiVar.a(hjVar);
                            i2 += length;
                        }
                    }
                }
                if (hiVar.a() != 0) {
                    arrayList.add(a(str, str2, hiVar));
                }
                return arrayList;
            }
            str3 = "requests.length is 0 in TinyDataHelper.transToThriftObj().";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str3);
        return null;
    }

    public static void a(Context context, String str, String str2, long j, String str3) {
        hj hjVar = new hj();
        hjVar.d(str);
        hjVar.c(str2);
        hjVar.a(j);
        hjVar.b(str3);
        hjVar.a("push_sdk_channel");
        hjVar.g(context.getPackageName());
        hjVar.e(context.getPackageName());
        hjVar.a(true);
        hjVar.b(System.currentTimeMillis());
        hjVar.f(a());
        bn.a(context, hjVar);
    }

    public static boolean a(hj hjVar, boolean z) {
        String str;
        if (hjVar == null) {
            str = "item is null, verfiy ClientUploadDataItem failed.";
        } else if (!z && TextUtils.isEmpty(hjVar.f624a)) {
            str = "item.channel is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(hjVar.f631d)) {
            str = "item.category is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(hjVar.f630c)) {
            str = "item.name is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (!com.xiaomi.push.bm.m260a(hjVar.f631d)) {
            str = "item.category can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (com.xiaomi.push.bm.m260a(hjVar.f630c)) {
            String str2 = hjVar.f629b;
            if (str2 == null || str2.length() <= 10240) {
                return false;
            }
            str = "item.data is too large(" + hjVar.f629b.length() + "), max size for data is " + BmLocated.HALF_RIGHT_BOTTOM + " , verfiy ClientUploadDataItem failed.";
        } else {
            str = "item.name can only contain ascii char, verfiy ClientUploadDataItem failed.";
        }
        com.xiaomi.channel.commonutils.logger.b.m148a(str);
        return true;
    }

    public static boolean a(String str) {
        return !com.xiaomi.push.t.m779b() || Constants.HYBRID_PACKAGE_NAME.equals(str);
    }
}
