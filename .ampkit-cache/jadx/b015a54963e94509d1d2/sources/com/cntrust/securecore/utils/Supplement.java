package com.cntrust.securecore.utils;

import com.bouncycastle.util.a;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.uo4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Supplement {
    public static String getPubXY(String str) {
        return str.replace("00 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 ", "").replace("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 ", "");
    }

    public static String getSignRS(String str) {
        return str.replace("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 ", "");
    }

    public static String getSignRS1(String str) {
        return str.replace("0000000000000000000000000000000000000000000000000000000000000000", "");
    }

    public static String getparePub(String str) {
        return str.replace("00 01 00 00 ", "");
    }

    public static String supplePub(String str) {
        String[] strArrSplit = str.replaceAll(" +", " ").replaceAll(" ", Constants.ACCEPT_TIME_SEPARATOR_SP).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < strArrSplit.length; i++) {
            arrayList2.add(strArrSplit[i]);
            if (i % 32 == 31) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
            }
        }
        String strA = "";
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            String string = "";
            for (int i3 = 0; i3 < ((List) arrayList.get(i2)).size(); i3++) {
                if (string == "") {
                    string = ((List) arrayList.get(i2)).get(i3).toString();
                } else {
                    StringBuilder sbA = uo4.a(string, Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sbA.append(((List) arrayList.get(i2)).get(i3).toString());
                    string = sbA.toString();
                }
            }
            strA = strA == "" ? a.a("00,01,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,", string) : strA + Constants.ACCEPT_TIME_SEPARATOR_SP + "00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00," + string;
        }
        return strA.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SP, " ");
    }

    public static String supplePubASN(String str) {
        return a.a("00 01 00 00 ", str);
    }

    public static String suppleSign(String str) {
        String[] strArrSplit = str.replaceAll(" +", " ").replaceAll(" ", Constants.ACCEPT_TIME_SEPARATOR_SP).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < strArrSplit.length; i++) {
            arrayList2.add(strArrSplit[i]);
            if (i % 32 == 31) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
            }
        }
        String strA = "";
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            String string = "";
            for (int i3 = 0; i3 < ((List) arrayList.get(i2)).size(); i3++) {
                if (string == "") {
                    string = ((List) arrayList.get(i2)).get(i3).toString();
                } else {
                    StringBuilder sbA = uo4.a(string, Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sbA.append(((List) arrayList.get(i2)).get(i3).toString());
                    string = sbA.toString();
                }
            }
            strA = strA == "" ? a.a("00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,", string) : strA + Constants.ACCEPT_TIME_SEPARATOR_SP + "00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00,00," + string;
        }
        return strA.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SP, " ");
    }
}
