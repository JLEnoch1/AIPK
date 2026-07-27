package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class cy {
    public static int a(Context context, int i) {
        int iA = gq.a(context);
        if (-1 == iA) {
            return -1;
        }
        return (i * (iA == 0 ? 13 : 11)) / 10;
    }

    public static int a(hf hfVar) {
        return ek.a(hfVar.a());
    }

    public static int a(iq iqVar, hf hfVar) {
        int iA;
        switch (cz.f19361a[hfVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return ek.a(hfVar.a());
            case 11:
                iA = ek.a(hfVar.a());
                if (iqVar != null) {
                    try {
                        if (iqVar instanceof hw) {
                            String str = ((hw) iqVar).f737d;
                            if (!TextUtils.isEmpty(str) && ek.a(ek.m414a(str)) != -1) {
                                iA = ek.a(ek.m414a(str));
                            }
                        } else if (iqVar instanceof ie) {
                            String str2 = ((ie) iqVar).f798d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (ek.a(ek.m414a(str2)) != -1) {
                                    iA = ek.a(ek.m414a(str2));
                                }
                                if (hp.UploadTinyData.equals(ek.m414a(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Notification type error");
                        return iA;
                    }
                }
                break;
            case 12:
                iA = ek.a(hfVar.a());
                if (iqVar != null) {
                    try {
                        if (iqVar instanceof ia) {
                            String strB = ((ia) iqVar).b();
                            if (!TextUtils.isEmpty(strB) && ev.a(strB) != -1) {
                                iA = ev.a(strB);
                            }
                        } else if (iqVar instanceof hz) {
                            String strA = ((hz) iqVar).a();
                            if (!TextUtils.isEmpty(strA) && ev.a(strA) != -1) {
                                return ev.a(strA);
                            }
                        }
                    } catch (Exception unused2) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Command type error");
                    }
                }
                break;
            default:
                return -1;
        }
        return iA;
    }

    public static void a(String str, Context context, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int iA = a(context, i2);
        if (i != ek.a(hp.UploadTinyData)) {
            el.a(context.getApplicationContext()).a(str, i, 1L, iA);
        }
    }

    public static void a(String str, Context context, ib ibVar, int i) {
        hf hfVarA;
        if (context == null || ibVar == null || (hfVarA = ibVar.a()) == null) {
            return;
        }
        int iA = a(hfVarA);
        if (i <= 0) {
            byte[] bArrA = ip.a(ibVar);
            i = bArrA != null ? bArrA.length : 0;
        }
        a(str, context, iA, i);
    }

    public static void a(String str, Context context, iq iqVar, hf hfVar, int i) {
        a(str, context, a(iqVar, hfVar), i);
    }

    public static void a(String str, Context context, byte[] bArr) {
        if (context == null || bArr == null || bArr.length <= 0) {
            return;
        }
        ib ibVar = new ib();
        try {
            ip.a(ibVar, bArr);
            a(str, context, ibVar, bArr.length);
        } catch (iv unused) {
            com.xiaomi.channel.commonutils.logger.b.m148a("fail to convert bytes to container");
        }
    }
}
