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
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<com.xiaomi.push.ie> a(java.util.List<com.xiaomi.push.hj> r11, java.lang.String r12, java.lang.String r13, int r14) {
        /*
            r0 = 0
            if (r11 != 0) goto L9
            java.lang.String r11 = "requests can not be null in TinyDataHelper.transToThriftObj()."
        L5:
            com.xiaomi.channel.commonutils.logger.b.d(r11)
            return r0
        L9:
            int r1 = r11.size()
            if (r1 != 0) goto L12
            java.lang.String r11 = "requests.length is 0 in TinyDataHelper.transToThriftObj()."
            goto L5
        L12:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.xiaomi.push.hi r2 = new com.xiaomi.push.hi
            r2.<init>()
            r3 = 0
            r4 = 0
            r5 = 0
        L1f:
            int r6 = r11.size()
            if (r4 >= r6) goto Lab
            java.lang.Object r6 = r11.get(r4)
            com.xiaomi.push.hj r6 = (com.xiaomi.push.hj) r6
            if (r6 != 0) goto L2f
            goto La7
        L2f:
            java.util.Map r7 = r6.m514a()
            if (r7 == 0) goto L6f
            java.util.Map r7 = r6.m514a()
            java.lang.String r8 = "item_size"
            boolean r7 = r7.containsKey(r8)
            if (r7 == 0) goto L6f
            java.util.Map r7 = r6.m514a()
            java.lang.Object r7 = r7.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 != 0) goto L57
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.Exception -> L56
            goto L58
        L56:
        L57:
            r7 = 0
        L58:
            java.util.Map r9 = r6.m514a()
            int r9 = r9.size()
            r10 = 1
            if (r9 != r10) goto L67
            r6.a(r0)
            goto L70
        L67:
            java.util.Map r9 = r6.m514a()
            r9.remove(r8)
            goto L70
        L6f:
            r7 = 0
        L70:
            if (r7 > 0) goto L77
            byte[] r7 = com.xiaomi.push.ip.a(r6)
            int r7 = r7.length
        L77:
            if (r7 <= r14) goto L92
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "TinyData is too big, ignore upload request item:"
            r7.append(r8)
            java.lang.String r6 = r6.d()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.xiaomi.channel.commonutils.logger.b.d(r6)
            goto La7
        L92:
            int r8 = r5 + r7
            if (r8 <= r14) goto La3
            com.xiaomi.push.ie r2 = a(r12, r13, r2)
            r1.add(r2)
            com.xiaomi.push.hi r2 = new com.xiaomi.push.hi
            r2.<init>()
            r5 = 0
        La3:
            r2.a(r6)
            int r5 = r5 + r7
        La7:
            int r4 = r4 + 1
            goto L1f
        Lab:
            int r11 = r2.a()
            if (r11 == 0) goto Lb8
            com.xiaomi.push.ie r11 = a(r12, r13, r2)
            r1.add(r11)
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.bm.a(java.util.List, java.lang.String, java.lang.String, int):java.util.ArrayList");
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
