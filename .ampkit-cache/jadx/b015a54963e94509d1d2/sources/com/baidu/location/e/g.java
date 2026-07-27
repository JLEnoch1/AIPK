package com.baidu.location.e;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.media2.session.SessionCommand;
import com.baidu.location.Poi;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double[] f4265b = {45.0d, 135.0d, 225.0d, 315.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f4266a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4267c;
    private final SQLiteDatabase d;
    private int e = -1;
    private int f = -1;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f4268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f4269b;

        private a(double d, double d2) {
            this.f4268a = d;
            this.f4269b = d2;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f4271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f4272c;
        public static final b d;
        private static final /* synthetic */ b[] j;
        private final int e;
        private final String f;
        private final String g;
        private final String h;
        private final int i;

        static {
            b bVar = new b("AREA", 0, "RGCAREA", "area", "addrv", 0, 1000) { // from class: com.baidu.location.e.g.b.1
                /* JADX WARN: Removed duplicated region for block: B:46:0x00f6  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0182  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x01ab  */
                @Override // com.baidu.location.e.g.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                List<String> a(JSONObject jSONObject, String str, int i) throws JSONException {
                    int i2;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    String string;
                    String string2;
                    String string3;
                    String string4;
                    String string5;
                    String str8 = "dist";
                    String str9 = "ct";
                    String str10 = "ctc";
                    String str11 = "prov";
                    String str12 = "cyc";
                    String str13 = "cy";
                    Iterator<String> itKeys = jSONObject.keys();
                    StringBuffer stringBuffer = new StringBuffer();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Iterator<String> it = itKeys;
                        try {
                            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                            String string6 = null;
                            if (jSONObject2.has(str13)) {
                                try {
                                    str7 = str13;
                                    string = jSONObject2.getString(str13);
                                } catch (JSONException unused) {
                                    str2 = str8;
                                    str3 = str9;
                                    str4 = str10;
                                    str5 = str11;
                                    str6 = str12;
                                    str7 = str13;
                                    if (i3 % 50 != 49) {
                                    }
                                    i3++;
                                    itKeys = it;
                                    str13 = str7;
                                    str8 = str2;
                                    str12 = str6;
                                    str11 = str5;
                                    str10 = str4;
                                    str9 = str3;
                                }
                            } else {
                                str7 = str13;
                                string = null;
                            }
                            try {
                                if (jSONObject2.has(str12)) {
                                    try {
                                        str6 = str12;
                                        string2 = jSONObject2.getString(str12);
                                    } catch (JSONException unused2) {
                                        str2 = str8;
                                        str3 = str9;
                                        str4 = str10;
                                        str5 = str11;
                                        str6 = str12;
                                        if (i3 % 50 != 49) {
                                        }
                                        i3++;
                                        itKeys = it;
                                        str13 = str7;
                                        str8 = str2;
                                        str12 = str6;
                                        str11 = str5;
                                        str10 = str4;
                                        str9 = str3;
                                    }
                                } else {
                                    str6 = str12;
                                    string2 = null;
                                }
                                try {
                                    if (jSONObject2.has(str11)) {
                                        try {
                                            str5 = str11;
                                            string3 = jSONObject2.getString(str11);
                                        } catch (JSONException unused3) {
                                            str2 = str8;
                                            str3 = str9;
                                            str4 = str10;
                                            str5 = str11;
                                            if (i3 % 50 != 49) {
                                            }
                                            i3++;
                                            itKeys = it;
                                            str13 = str7;
                                            str8 = str2;
                                            str12 = str6;
                                            str11 = str5;
                                            str10 = str4;
                                            str9 = str3;
                                        }
                                    } else {
                                        str5 = str11;
                                        string3 = null;
                                    }
                                    try {
                                        if (jSONObject2.has(str10)) {
                                            try {
                                                str4 = str10;
                                                string4 = jSONObject2.getString(str10);
                                            } catch (JSONException unused4) {
                                                str2 = str8;
                                                str3 = str9;
                                                str4 = str10;
                                                if (i3 % 50 != 49) {
                                                }
                                                i3++;
                                                itKeys = it;
                                                str13 = str7;
                                                str8 = str2;
                                                str12 = str6;
                                                str11 = str5;
                                                str10 = str4;
                                                str9 = str3;
                                            }
                                        } else {
                                            str4 = str10;
                                            string4 = null;
                                        }
                                        try {
                                            if (jSONObject2.has(str9)) {
                                                try {
                                                    str3 = str9;
                                                    string5 = jSONObject2.getString(str9);
                                                } catch (JSONException unused5) {
                                                    str2 = str8;
                                                    str3 = str9;
                                                    if (i3 % 50 != 49) {
                                                    }
                                                    i3++;
                                                    itKeys = it;
                                                    str13 = str7;
                                                    str8 = str2;
                                                    str12 = str6;
                                                    str11 = str5;
                                                    str10 = str4;
                                                    str9 = str3;
                                                }
                                            } else {
                                                str3 = str9;
                                                string5 = null;
                                            }
                                            try {
                                                if (jSONObject2.has(str8)) {
                                                    try {
                                                        string6 = jSONObject2.getString(str8);
                                                        String str14 = string6;
                                                        if (stringBuffer.length() <= 0) {
                                                            str2 = str8;
                                                            try {
                                                                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                            } catch (JSONException unused6) {
                                                            }
                                                        } else {
                                                            str2 = str8;
                                                        }
                                                        try {
                                                            stringBuffer.append("(\"");
                                                            stringBuffer.append(next);
                                                            stringBuffer.append("\",\"");
                                                            stringBuffer.append(string);
                                                            stringBuffer.append("\",\"");
                                                            stringBuffer.append(string2);
                                                            stringBuffer.append("\",\"");
                                                            stringBuffer.append(string3);
                                                            stringBuffer.append("\",\"");
                                                            stringBuffer.append(string5);
                                                            stringBuffer.append("\",\"");
                                                            stringBuffer.append(string4);
                                                            stringBuffer.append("\",\"");
                                                            stringBuffer.append(str14);
                                                            stringBuffer.append("\",");
                                                            stringBuffer.append(System.currentTimeMillis() / 1000);
                                                            stringBuffer.append(",\"\")");
                                                        } catch (JSONException unused7) {
                                                            if (i3 % 50 != 49) {
                                                            }
                                                            i3++;
                                                            itKeys = it;
                                                            str13 = str7;
                                                            str8 = str2;
                                                            str12 = str6;
                                                            str11 = str5;
                                                            str10 = str4;
                                                            str9 = str3;
                                                        }
                                                        try {
                                                            b.b(stringBuffer2, next, str, 0);
                                                        } catch (JSONException unused8) {
                                                        }
                                                    } catch (JSONException unused9) {
                                                        str2 = str8;
                                                        if (i3 % 50 != 49) {
                                                        }
                                                        i3++;
                                                        itKeys = it;
                                                        str13 = str7;
                                                        str8 = str2;
                                                        str12 = str6;
                                                        str11 = str5;
                                                        str10 = str4;
                                                        str9 = str3;
                                                    }
                                                } else {
                                                    String str142 = string6;
                                                    if (stringBuffer.length() <= 0) {
                                                    }
                                                    stringBuffer.append("(\"");
                                                    stringBuffer.append(next);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string2);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string3);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string5);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string4);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(str142);
                                                    stringBuffer.append("\",");
                                                    stringBuffer.append(System.currentTimeMillis() / 1000);
                                                    stringBuffer.append(",\"\")");
                                                    b.b(stringBuffer2, next, str, 0);
                                                }
                                            } catch (JSONException unused10) {
                                                str2 = str8;
                                            }
                                        } catch (JSONException unused11) {
                                            str2 = str8;
                                            str3 = str9;
                                        }
                                    } catch (JSONException unused12) {
                                        str2 = str8;
                                        str3 = str9;
                                        str4 = str10;
                                    }
                                } catch (JSONException unused13) {
                                    str2 = str8;
                                    str3 = str9;
                                    str4 = str10;
                                    str5 = str11;
                                }
                            } catch (JSONException unused14) {
                                str2 = str8;
                                str3 = str9;
                                str4 = str10;
                                str5 = str11;
                                str6 = str12;
                            }
                        } catch (JSONException unused15) {
                            str2 = str8;
                            str3 = str9;
                            str4 = str10;
                            str5 = str11;
                            str6 = str12;
                            str7 = str13;
                        }
                        if (i3 % 50 != 49 && stringBuffer.length() > 0) {
                            Locale locale = Locale.US;
                            arrayList.add(String.format(locale, "INSERT OR REPLACE INTO %s VALUES %s", "RGCAREA", stringBuffer));
                            arrayList.add(String.format(locale, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer2));
                            stringBuffer.setLength(0);
                        }
                        i3++;
                        itKeys = it;
                        str13 = str7;
                        str8 = str2;
                        str12 = str6;
                        str11 = str5;
                        str10 = str4;
                        str9 = str3;
                    }
                    if (stringBuffer.length() > 0) {
                        Locale locale2 = Locale.US;
                        i2 = 1;
                        arrayList.add(String.format(locale2, "INSERT OR REPLACE INTO %s VALUES %s", "RGCAREA", stringBuffer));
                        arrayList.add(String.format(locale2, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer2));
                        stringBuffer.setLength(0);
                    } else {
                        i2 = 1;
                    }
                    Locale locale3 = Locale.US;
                    Object[] objArr = new Object[i2];
                    objArr[0] = Integer.valueOf(i);
                    arrayList.add(String.format(locale3, "DELETE FROM RGCAREA WHERE gridkey NOT IN (SELECT gridkey FROM RGCAREA LIMIT %d);", objArr));
                    return arrayList;
                }
            };
            f4270a = bVar;
            int i = 1000;
            b bVar2 = new b("ROAD", 1, "RGCROAD", "road", "addrv", i, 10000) { // from class: com.baidu.location.e.g.b.2
                /* JADX WARN: Removed duplicated region for block: B:67:0x015f  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
                @Override // com.baidu.location.e.g.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                List<String> a(JSONObject jSONObject, String str, int i2) throws JSONException {
                    int i3;
                    char c2;
                    JSONArray jSONArray;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    Iterator<String> it;
                    String str7;
                    String str8;
                    String str9;
                    String str10;
                    String str11;
                    Iterator<String> it2;
                    String string;
                    Double dValueOf;
                    Double dValueOf2;
                    Double dValueOf3;
                    Double dValueOf4;
                    String str12 = "y2";
                    String str13 = "x2";
                    String str14 = "y1";
                    String str15 = "x1";
                    String str16 = "st";
                    Iterator<String> itKeys = jSONObject.keys();
                    ArrayList arrayList = new ArrayList();
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        int i4 = 0;
                        if (!itKeys.hasNext()) {
                            break;
                        }
                        StringBuffer stringBuffer2 = new StringBuffer();
                        String next = itKeys.next();
                        b.b(stringBuffer, next, str, 0);
                        try {
                            jSONArray = jSONObject.getJSONArray(next);
                        } catch (JSONException unused) {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            while (i4 < jSONArray.length()) {
                                try {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                                    if (jSONObject2.has(str16)) {
                                        try {
                                            str11 = str16;
                                            string = jSONObject2.getString(str16);
                                        } catch (JSONException unused2) {
                                            str7 = str12;
                                            str8 = str13;
                                            str9 = str14;
                                            str10 = str15;
                                            str11 = str16;
                                        }
                                    } else {
                                        str11 = str16;
                                        string = null;
                                    }
                                    try {
                                        if (jSONObject2.has(str15)) {
                                            try {
                                                str10 = str15;
                                                dValueOf = Double.valueOf(jSONObject2.getDouble(str15));
                                            } catch (JSONException unused3) {
                                                str7 = str12;
                                                str8 = str13;
                                                str9 = str14;
                                                str10 = str15;
                                            }
                                        } else {
                                            str10 = str15;
                                            dValueOf = null;
                                        }
                                        try {
                                            if (jSONObject2.has(str14)) {
                                                try {
                                                    str9 = str14;
                                                    dValueOf2 = Double.valueOf(jSONObject2.getDouble(str14));
                                                } catch (JSONException unused4) {
                                                    str7 = str12;
                                                    str8 = str13;
                                                    str9 = str14;
                                                }
                                            } else {
                                                str9 = str14;
                                                dValueOf2 = null;
                                            }
                                            try {
                                                if (jSONObject2.has(str13)) {
                                                    try {
                                                        str8 = str13;
                                                        dValueOf3 = Double.valueOf(jSONObject2.getDouble(str13));
                                                    } catch (JSONException unused5) {
                                                        str7 = str12;
                                                        str8 = str13;
                                                    }
                                                } else {
                                                    str8 = str13;
                                                    dValueOf3 = null;
                                                }
                                                try {
                                                    if (jSONObject2.has(str12)) {
                                                        try {
                                                            dValueOf4 = Double.valueOf(jSONObject2.getDouble(str12));
                                                        } catch (JSONException unused6) {
                                                        }
                                                    } else {
                                                        dValueOf4 = null;
                                                    }
                                                } catch (JSONException unused7) {
                                                    str7 = str12;
                                                    it2 = itKeys;
                                                    if (i4 % 50 == 49) {
                                                    }
                                                    i4++;
                                                    str16 = str11;
                                                    str15 = str10;
                                                    str14 = str9;
                                                    str13 = str8;
                                                    itKeys = it2;
                                                    str12 = str7;
                                                }
                                            } catch (JSONException unused8) {
                                                str7 = str12;
                                                str8 = str13;
                                            }
                                        } catch (JSONException unused9) {
                                            str7 = str12;
                                            str8 = str13;
                                            str9 = str14;
                                        }
                                    } catch (JSONException unused10) {
                                        str7 = str12;
                                        str8 = str13;
                                        str9 = str14;
                                        str10 = str15;
                                    }
                                } catch (JSONException unused11) {
                                    str7 = str12;
                                    str8 = str13;
                                    str9 = str14;
                                    str10 = str15;
                                    str11 = str16;
                                }
                                if (string == null || dValueOf == null || dValueOf2 == null || dValueOf3 == null || dValueOf4 == null) {
                                    str7 = str12;
                                } else {
                                    str7 = str12;
                                    if (stringBuffer2.length() > 0) {
                                        try {
                                            stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        } catch (JSONException unused12) {
                                            it2 = itKeys;
                                        }
                                    }
                                    it2 = itKeys;
                                    try {
                                        stringBuffer2.append("(NULL,\"");
                                        stringBuffer2.append(next);
                                        stringBuffer2.append("\",\"");
                                        stringBuffer2.append(string);
                                        stringBuffer2.append("\",");
                                        stringBuffer2.append(dValueOf);
                                        stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        stringBuffer2.append(dValueOf2);
                                        stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        stringBuffer2.append(dValueOf3);
                                        stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        stringBuffer2.append(dValueOf4);
                                        stringBuffer2.append(")");
                                    } catch (JSONException unused13) {
                                    }
                                    if (i4 % 50 == 49 && stringBuffer2.length() > 0) {
                                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCROAD", stringBuffer2.toString()));
                                        stringBuffer2.setLength(0);
                                    }
                                    i4++;
                                    str16 = str11;
                                    str15 = str10;
                                    str14 = str9;
                                    str13 = str8;
                                    itKeys = it2;
                                    str12 = str7;
                                }
                                it2 = itKeys;
                                if (i4 % 50 == 49) {
                                }
                                i4++;
                                str16 = str11;
                                str15 = str10;
                                str14 = str9;
                                str13 = str8;
                                itKeys = it2;
                                str12 = str7;
                            }
                            str2 = str12;
                            str3 = str13;
                            str4 = str14;
                            str5 = str15;
                            str6 = str16;
                            it = itKeys;
                            if (stringBuffer2.length() > 0) {
                                arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCROAD", stringBuffer2.toString()));
                            }
                        } else {
                            str2 = str12;
                            str3 = str13;
                            str4 = str14;
                            str5 = str15;
                            str6 = str16;
                            it = itKeys;
                        }
                        str16 = str6;
                        str15 = str5;
                        str14 = str4;
                        str13 = str3;
                        itKeys = it;
                        str12 = str2;
                    }
                    if (stringBuffer.length() > 0) {
                        c2 = 0;
                        i3 = 1;
                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer));
                    } else {
                        i3 = 1;
                        c2 = 0;
                    }
                    Locale locale = Locale.US;
                    Object[] objArr = new Object[i3];
                    objArr[c2] = Integer.valueOf(i2);
                    arrayList.add(String.format(locale, "DELETE FROM RGCROAD WHERE _id NOT IN (SELECT _id FROM RGCROAD LIMIT %d);", objArr));
                    return arrayList;
                }
            };
            f4271b = bVar2;
            b bVar3 = new b("SITE", 2, "RGCSITE", "site", "addrv", 100, SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT) { // from class: com.baidu.location.e.g.b.3
                /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0135  */
                @Override // com.baidu.location.e.g.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                List<String> a(JSONObject jSONObject, String str, int i2) throws JSONException {
                    int i3;
                    char c2;
                    JSONArray jSONArray;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    Iterator<String> it;
                    String str6;
                    String str7;
                    String str8;
                    String str9;
                    Iterator<String> it2;
                    String string;
                    String string2;
                    Double dValueOf;
                    Double dValueOf2;
                    String str10 = "y";
                    String str11 = "x";
                    String str12 = "stn";
                    String str13 = "st";
                    Iterator<String> itKeys = jSONObject.keys();
                    ArrayList arrayList = new ArrayList();
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        int i4 = 0;
                        if (!itKeys.hasNext()) {
                            break;
                        }
                        StringBuffer stringBuffer2 = new StringBuffer();
                        String next = itKeys.next();
                        b.b(stringBuffer, next, str, 0);
                        try {
                            jSONArray = jSONObject.getJSONArray(next);
                        } catch (JSONException unused) {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            while (i4 < jSONArray.length()) {
                                try {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                                    if (jSONObject2.has(str13)) {
                                        try {
                                            str9 = str13;
                                            string = jSONObject2.getString(str13);
                                        } catch (JSONException unused2) {
                                            str6 = str10;
                                            str7 = str11;
                                            str8 = str12;
                                            str9 = str13;
                                            it2 = itKeys;
                                            if (i4 % 50 != 49) {
                                            }
                                            i4++;
                                            str13 = str9;
                                            str12 = str8;
                                            str11 = str7;
                                            itKeys = it2;
                                            str10 = str6;
                                        }
                                    } else {
                                        str9 = str13;
                                        string = null;
                                    }
                                    try {
                                        if (jSONObject2.has(str12)) {
                                            try {
                                                str8 = str12;
                                                string2 = jSONObject2.getString(str12);
                                            } catch (JSONException unused3) {
                                                str6 = str10;
                                                str7 = str11;
                                                str8 = str12;
                                                it2 = itKeys;
                                                if (i4 % 50 != 49) {
                                                }
                                                i4++;
                                                str13 = str9;
                                                str12 = str8;
                                                str11 = str7;
                                                itKeys = it2;
                                                str10 = str6;
                                            }
                                        } else {
                                            str8 = str12;
                                            string2 = null;
                                        }
                                        try {
                                            if (jSONObject2.has(str11)) {
                                                try {
                                                    str7 = str11;
                                                    dValueOf = Double.valueOf(jSONObject2.getDouble(str11));
                                                } catch (JSONException unused4) {
                                                    str6 = str10;
                                                    str7 = str11;
                                                    it2 = itKeys;
                                                    if (i4 % 50 != 49) {
                                                    }
                                                    i4++;
                                                    str13 = str9;
                                                    str12 = str8;
                                                    str11 = str7;
                                                    itKeys = it2;
                                                    str10 = str6;
                                                }
                                            } else {
                                                str7 = str11;
                                                dValueOf = null;
                                            }
                                            try {
                                                if (jSONObject2.has(str10)) {
                                                    try {
                                                        dValueOf2 = Double.valueOf(jSONObject2.getDouble(str10));
                                                    } catch (JSONException unused5) {
                                                        str6 = str10;
                                                        it2 = itKeys;
                                                        if (i4 % 50 != 49) {
                                                        }
                                                        i4++;
                                                        str13 = str9;
                                                        str12 = str8;
                                                        str11 = str7;
                                                        itKeys = it2;
                                                        str10 = str6;
                                                    }
                                                } else {
                                                    dValueOf2 = null;
                                                }
                                                str6 = str10;
                                                if (stringBuffer2.length() > 0) {
                                                    try {
                                                        stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                    } catch (JSONException unused6) {
                                                        it2 = itKeys;
                                                    }
                                                }
                                                it2 = itKeys;
                                            } catch (JSONException unused7) {
                                                str6 = str10;
                                                it2 = itKeys;
                                                if (i4 % 50 != 49) {
                                                }
                                                i4++;
                                                str13 = str9;
                                                str12 = str8;
                                                str11 = str7;
                                                itKeys = it2;
                                                str10 = str6;
                                            }
                                        } catch (JSONException unused8) {
                                            str6 = str10;
                                            str7 = str11;
                                        }
                                    } catch (JSONException unused9) {
                                        str6 = str10;
                                        str7 = str11;
                                        str8 = str12;
                                    }
                                } catch (JSONException unused10) {
                                    str6 = str10;
                                    str7 = str11;
                                    str8 = str12;
                                    str9 = str13;
                                }
                                try {
                                    stringBuffer2.append("(NULL,\"");
                                    stringBuffer2.append(next);
                                    stringBuffer2.append("\",\"");
                                    stringBuffer2.append(string);
                                    stringBuffer2.append("\",\"");
                                    stringBuffer2.append(string2);
                                    stringBuffer2.append("\",");
                                    stringBuffer2.append(dValueOf);
                                    stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    stringBuffer2.append(dValueOf2);
                                    stringBuffer2.append(")");
                                } catch (JSONException unused11) {
                                }
                                if (i4 % 50 != 49 && stringBuffer2.length() > 0) {
                                    arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCSITE", stringBuffer2.toString()));
                                    stringBuffer2.setLength(0);
                                }
                                i4++;
                                str13 = str9;
                                str12 = str8;
                                str11 = str7;
                                itKeys = it2;
                                str10 = str6;
                            }
                            str2 = str10;
                            str3 = str11;
                            str4 = str12;
                            str5 = str13;
                            it = itKeys;
                            if (stringBuffer2.length() > 0) {
                                arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCSITE", stringBuffer2.toString()));
                            }
                        } else {
                            str2 = str10;
                            str3 = str11;
                            str4 = str12;
                            str5 = str13;
                            it = itKeys;
                        }
                        str13 = str5;
                        str12 = str4;
                        str11 = str3;
                        itKeys = it;
                        str10 = str2;
                    }
                    if (stringBuffer.length() > 0) {
                        c2 = 0;
                        i3 = 1;
                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer));
                    } else {
                        i3 = 1;
                        c2 = 0;
                    }
                    Locale locale = Locale.US;
                    Object[] objArr = new Object[i3];
                    objArr[c2] = Integer.valueOf(i2);
                    arrayList.add(String.format(locale, "DELETE FROM RGCSITE WHERE _id NOT IN (SELECT _id FROM RGCSITE LIMIT %d);", objArr));
                    return arrayList;
                }
            };
            f4272c = bVar3;
            b bVar4 = new b("POI", 3, "RGCPOI", "poi", "poiv", i, 5000) { // from class: com.baidu.location.e.g.b.4
                /* JADX WARN: Removed duplicated region for block: B:69:0x0192  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x01ac  */
                @Override // com.baidu.location.e.g.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                List<String> a(JSONObject jSONObject, String str, int i2) throws JSONException {
                    int i3;
                    char c2;
                    JSONArray jSONArray;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    Iterator<String> it;
                    String str8;
                    String str9;
                    String str10;
                    String str11;
                    String str12;
                    String str13;
                    JSONArray jSONArray2;
                    String string;
                    String string2;
                    String string3;
                    Integer numValueOf;
                    Double dValueOf;
                    Double dValueOf2;
                    String str14 = "y";
                    String str15 = "x";
                    String str16 = "rk";
                    String str17 = "tp";
                    String str18 = "ne";
                    String str19 = MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID;
                    Iterator<String> itKeys = jSONObject.keys();
                    ArrayList arrayList = new ArrayList();
                    StringBuffer stringBuffer = new StringBuffer();
                    while (itKeys.hasNext()) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        String next = itKeys.next();
                        b.b(stringBuffer, next, str, 1);
                        try {
                            jSONArray = jSONObject.getJSONArray(next);
                        } catch (JSONException unused) {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            it = itKeys;
                            int i4 = 0;
                            while (i4 < jSONArray.length()) {
                                try {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                                    if (jSONObject2.has(str19)) {
                                        try {
                                            str13 = str19;
                                            string = jSONObject2.getString(str19);
                                        } catch (JSONException unused2) {
                                            str8 = str14;
                                            str9 = str15;
                                            str10 = str16;
                                            str11 = str17;
                                            str12 = str18;
                                            str13 = str19;
                                            jSONArray2 = jSONArray;
                                            if (i4 % 50 != 49) {
                                            }
                                            i4++;
                                            str19 = str13;
                                            str18 = str12;
                                            str17 = str11;
                                            str16 = str10;
                                            str15 = str9;
                                            jSONArray = jSONArray2;
                                            str14 = str8;
                                        }
                                    } else {
                                        str13 = str19;
                                        string = null;
                                    }
                                    try {
                                        if (jSONObject2.has(str18)) {
                                            try {
                                                str12 = str18;
                                                string2 = jSONObject2.getString(str18);
                                            } catch (JSONException unused3) {
                                                str8 = str14;
                                                str9 = str15;
                                                str10 = str16;
                                                str11 = str17;
                                                str12 = str18;
                                                jSONArray2 = jSONArray;
                                                if (i4 % 50 != 49) {
                                                }
                                                i4++;
                                                str19 = str13;
                                                str18 = str12;
                                                str17 = str11;
                                                str16 = str10;
                                                str15 = str9;
                                                jSONArray = jSONArray2;
                                                str14 = str8;
                                            }
                                        } else {
                                            str12 = str18;
                                            string2 = null;
                                        }
                                        try {
                                            if (jSONObject2.has(str17)) {
                                                try {
                                                    str11 = str17;
                                                    string3 = jSONObject2.getString(str17);
                                                } catch (JSONException unused4) {
                                                    str8 = str14;
                                                    str9 = str15;
                                                    str10 = str16;
                                                    str11 = str17;
                                                    jSONArray2 = jSONArray;
                                                    if (i4 % 50 != 49) {
                                                    }
                                                    i4++;
                                                    str19 = str13;
                                                    str18 = str12;
                                                    str17 = str11;
                                                    str16 = str10;
                                                    str15 = str9;
                                                    jSONArray = jSONArray2;
                                                    str14 = str8;
                                                }
                                            } else {
                                                str11 = str17;
                                                string3 = null;
                                            }
                                            try {
                                                if (jSONObject2.has(str16)) {
                                                    try {
                                                        str10 = str16;
                                                        numValueOf = Integer.valueOf(jSONObject2.getInt(str16));
                                                    } catch (JSONException unused5) {
                                                        str8 = str14;
                                                        str9 = str15;
                                                        str10 = str16;
                                                        jSONArray2 = jSONArray;
                                                        if (i4 % 50 != 49) {
                                                        }
                                                        i4++;
                                                        str19 = str13;
                                                        str18 = str12;
                                                        str17 = str11;
                                                        str16 = str10;
                                                        str15 = str9;
                                                        jSONArray = jSONArray2;
                                                        str14 = str8;
                                                    }
                                                } else {
                                                    str10 = str16;
                                                    numValueOf = null;
                                                }
                                                try {
                                                    if (jSONObject2.has(str15)) {
                                                        try {
                                                            str9 = str15;
                                                            dValueOf = Double.valueOf(jSONObject2.getDouble(str15));
                                                        } catch (JSONException unused6) {
                                                            str8 = str14;
                                                            str9 = str15;
                                                            jSONArray2 = jSONArray;
                                                            if (i4 % 50 != 49) {
                                                            }
                                                            i4++;
                                                            str19 = str13;
                                                            str18 = str12;
                                                            str17 = str11;
                                                            str16 = str10;
                                                            str15 = str9;
                                                            jSONArray = jSONArray2;
                                                            str14 = str8;
                                                        }
                                                    } else {
                                                        str9 = str15;
                                                        dValueOf = null;
                                                    }
                                                    try {
                                                        if (jSONObject2.has(str14)) {
                                                            try {
                                                                dValueOf2 = Double.valueOf(jSONObject2.getDouble(str14));
                                                            } catch (JSONException unused7) {
                                                                str8 = str14;
                                                                jSONArray2 = jSONArray;
                                                                if (i4 % 50 != 49) {
                                                                }
                                                                i4++;
                                                                str19 = str13;
                                                                str18 = str12;
                                                                str17 = str11;
                                                                str16 = str10;
                                                                str15 = str9;
                                                                jSONArray = jSONArray2;
                                                                str14 = str8;
                                                            }
                                                        } else {
                                                            dValueOf2 = null;
                                                        }
                                                        str8 = str14;
                                                        if (stringBuffer2.length() > 0) {
                                                            try {
                                                                stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                            } catch (JSONException unused8) {
                                                                jSONArray2 = jSONArray;
                                                            }
                                                        }
                                                        jSONArray2 = jSONArray;
                                                    } catch (JSONException unused9) {
                                                        str8 = str14;
                                                        jSONArray2 = jSONArray;
                                                        if (i4 % 50 != 49) {
                                                        }
                                                        i4++;
                                                        str19 = str13;
                                                        str18 = str12;
                                                        str17 = str11;
                                                        str16 = str10;
                                                        str15 = str9;
                                                        jSONArray = jSONArray2;
                                                        str14 = str8;
                                                    }
                                                } catch (JSONException unused10) {
                                                    str8 = str14;
                                                    str9 = str15;
                                                }
                                            } catch (JSONException unused11) {
                                                str8 = str14;
                                                str9 = str15;
                                                str10 = str16;
                                            }
                                        } catch (JSONException unused12) {
                                            str8 = str14;
                                            str9 = str15;
                                            str10 = str16;
                                            str11 = str17;
                                        }
                                    } catch (JSONException unused13) {
                                        str8 = str14;
                                        str9 = str15;
                                        str10 = str16;
                                        str11 = str17;
                                        str12 = str18;
                                    }
                                } catch (JSONException unused14) {
                                    str8 = str14;
                                    str9 = str15;
                                    str10 = str16;
                                    str11 = str17;
                                    str12 = str18;
                                    str13 = str19;
                                }
                                try {
                                    stringBuffer2.append("(\"");
                                    stringBuffer2.append(string);
                                    stringBuffer2.append("\",\"");
                                    stringBuffer2.append(next);
                                    stringBuffer2.append("\",\"");
                                    stringBuffer2.append(string2);
                                    stringBuffer2.append("\",\"");
                                    stringBuffer2.append(string3);
                                    stringBuffer2.append("\",");
                                    stringBuffer2.append(dValueOf);
                                    stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    stringBuffer2.append(dValueOf2);
                                    stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    stringBuffer2.append(numValueOf);
                                    stringBuffer2.append(")");
                                } catch (JSONException unused15) {
                                }
                                if (i4 % 50 != 49) {
                                    arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCPOI", stringBuffer2.toString()));
                                    stringBuffer2.setLength(0);
                                }
                                i4++;
                                str19 = str13;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                str15 = str9;
                                jSONArray = jSONArray2;
                                str14 = str8;
                            }
                            str2 = str14;
                            str3 = str15;
                            str4 = str16;
                            str5 = str17;
                            str6 = str18;
                            str7 = str19;
                            if (stringBuffer2.length() > 0) {
                                arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCPOI", stringBuffer2.toString()));
                            }
                        } else {
                            str2 = str14;
                            str3 = str15;
                            str4 = str16;
                            str5 = str17;
                            str6 = str18;
                            str7 = str19;
                            it = itKeys;
                        }
                        itKeys = it;
                        str19 = str7;
                        str18 = str6;
                        str17 = str5;
                        str16 = str4;
                        str15 = str3;
                        str14 = str2;
                    }
                    if (stringBuffer.length() > 0) {
                        c2 = 0;
                        i3 = 1;
                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer));
                    } else {
                        i3 = 1;
                        c2 = 0;
                    }
                    Locale locale = Locale.US;
                    Object[] objArr = new Object[i3];
                    objArr[c2] = Integer.valueOf(i2);
                    arrayList.add(String.format(locale, "DELETE FROM RGCPOI WHERE pid NOT IN (SELECT pid FROM RGCPOI LIMIT %d);", objArr));
                    return arrayList;
                }
            };
            d = bVar4;
            j = new b[]{bVar, bVar2, bVar3, bVar4};
        }

        private b(String str, int i, String str2, String str3, String str4, int i2, int i3) {
            this.f = str2;
            this.g = str3;
            this.h = str4;
            this.e = i2;
            this.i = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String a(int i, double d2, double d3) {
            HashSet<String> hashSet = new HashSet();
            hashSet.add(g.b(i, d2, d3));
            int i2 = this.e;
            double d4 = ((double) i2) * 1.414d;
            if (i2 > 0) {
                for (int i3 = 0; i3 < g.f4265b.length; i3++) {
                    double[] dArrB = g.b(d3, d2, d4, g.f4265b[i3]);
                    hashSet.add(g.b(i, dArrB[1], dArrB[0]));
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            boolean z = true;
            for (String str : hashSet) {
                if (z) {
                    z = false;
                } else {
                    stringBuffer.append(',');
                }
                stringBuffer.append("\"");
                stringBuffer.append(str);
                stringBuffer.append("\"");
            }
            return String.format("SELECT * FROM %s WHERE gridkey IN (%s);", this.f, stringBuffer.toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String a(JSONObject jSONObject) {
            Iterator<String> itKeys = jSONObject.keys();
            StringBuffer stringBuffer = new StringBuffer();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (stringBuffer.length() != 0) {
                    stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                stringBuffer.append("\"");
                stringBuffer.append(next);
                stringBuffer.append("\"");
            }
            return String.format(Locale.US, "DELETE FROM %s WHERE gridkey IN (%s)", this.f, stringBuffer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(StringBuffer stringBuffer, String str, String str2, int i) {
            if (stringBuffer.length() > 0) {
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            stringBuffer.append("(\"");
            stringBuffer.append(str);
            stringBuffer.append("\",\"");
            stringBuffer.append(str2);
            stringBuffer.append("\",");
            stringBuffer.append(i);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(System.currentTimeMillis() / 86400000);
            stringBuffer.append(")");
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) j.clone();
        }

        abstract List<String> a(JSONObject jSONObject, String str, int i);
    }

    g(d dVar, SQLiteDatabase sQLiteDatabase, int i) {
        this.f4266a = dVar;
        this.d = sQLiteDatabase;
        this.f4267c = i;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCAREA(gridkey VARCHAR(10) PRIMARY KEY, country VARCHAR(100),countrycode VARCHAR(100), province VARCHAR(100), city VARCHAR(100), citycode VARCHAR(100), district VARCHAR(100), timestamp INTEGER, version VARCHAR(50))");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCROAD(_id INTEGER PRIMARY KEY AUTOINCREMENT, gridkey VARCHAR(10), street VARCHAR(100), x1 DOUBLE, y1 DOUBLE, x2 DOUBLE, y2 DOUBLE)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCSITE(_id INTEGER PRIMARY KEY AUTOINCREMENT, gridkey VARCHAR(10), street VARCHAR(100), streetnumber VARCHAR(100), x DOUBLE, y DOUBLE)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCPOI(pid VARCHAR(50) PRIMARY KEY , gridkey VARCHAR(10), name VARCHAR(100), type VARCHAR(50), x DOUBLE, y DOUBLE, rank INTEGER)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCUPDATE(gridkey VARCHAR(10), version VARCHAR(50), type INTEGER, timestamp INTEGER, PRIMARY KEY(gridkey, type))");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private double a(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d5 - d3;
        double d8 = d - d3;
        double d9 = d6 - d4;
        double d10 = d2 - d4;
        double d11 = (d7 * d8) + (d9 * d10);
        if (d11 <= 0.0d) {
            return Math.sqrt((d8 * d8) + (d10 * d10));
        }
        double d12 = (d7 * d7) + (d9 * d9);
        if (d11 >= d12) {
            double d13 = d - d5;
            double d14 = d2 - d6;
            return Math.sqrt((d13 * d13) + (d14 * d14));
        }
        double d15 = d11 / d12;
        double d16 = d - (d3 + (d7 * d15));
        double d17 = (d4 + (d9 * d15)) - d2;
        return Math.sqrt((d16 * d16) + (d17 * d17));
    }

    private static int a(int i, int i2) {
        double d;
        int i3;
        if (100 > i2) {
            d = -0.1d;
            i3 = 60000;
        } else if (500 > i2) {
            d = -0.75d;
            i3 = 55500;
        } else {
            d = -0.5d;
            i3 = 0;
        }
        return ((int) ((d * ((double) i2)) + ((double) i3))) + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i, double d, double d2) {
        double d3;
        a aVar;
        int i2 = i * 5;
        char[] cArr = new char[i + 1];
        a aVar2 = new a(90.0d, -90.0d);
        a aVar3 = new a(180.0d, -180.0d);
        int i3 = 1;
        boolean z = true;
        int i4 = 0;
        for (int i5 = 1; i5 <= i2; i5++) {
            if (z) {
                d3 = d;
                aVar = aVar3;
            } else {
                d3 = d2;
                aVar = aVar2;
            }
            double d4 = (aVar.f4269b + aVar.f4268a) / 2.0d;
            i4 <<= i3;
            if (((int) (d3 * 1000000.0d)) > ((int) (d4 * 1000000.0d))) {
                aVar.f4269b = d4;
                i4 |= 1;
            } else {
                aVar.f4268a = d4;
            }
            if (i5 % 5 == 0) {
                i3 = 1;
                cArr[(i5 / 5) - 1] = "0123456789bcdefghjkmnpqrstuvwxyz".charAt(i4);
                i4 = 0;
            } else {
                i3 = 1;
            }
            z = !z;
        }
        cArr[i] = 0;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i6 = 0; i6 < i; i6++) {
            stringBuffer.append(cArr[i6]);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double[] b(double d, double d2, double d3, double d4) {
        double radians = Math.toRadians(d);
        double radians2 = Math.toRadians(d2);
        double radians3 = Math.toRadians(d4);
        double d5 = d3 / 6378137.0d;
        double dAsin = Math.asin((Math.sin(radians) * Math.cos(d5)) + (Math.cos(radians) * Math.sin(d5) * Math.cos(radians3)));
        return new double[]{Math.toDegrees(dAsin), Math.toDegrees(radians2 + Math.atan2(Math.sin(radians3) * Math.sin(d5) * Math.cos(radians), Math.cos(d5) - (Math.sin(radians) * Math.sin(dAsin))))};
    }

    private double c(double d, double d2, double d3, double d4) {
        double d5 = d4 - d2;
        double d6 = d3 - d;
        double radians = Math.toRadians(d);
        Math.toRadians(d2);
        double radians2 = Math.toRadians(d3);
        Math.toRadians(d4);
        double radians3 = Math.toRadians(d5);
        double radians4 = Math.toRadians(d6) / 2.0d;
        double d7 = radians3 / 2.0d;
        double dSin = (Math.sin(radians4) * Math.sin(radians4)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(d7) * Math.sin(d7));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * 6378137.0d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0177 A[Catch: all -> 0x01d5, Exception -> 0x01d7, TryCatch #14 {Exception -> 0x01d7, blocks: (B:80:0x0171, B:82:0x0177, B:84:0x017d), top: B:159:0x0171 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c9  */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.baidu.location.Address$Builder] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:26:0x0083
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    com.baidu.location.Address a(double r35, double r37) {
        /*
            Method dump skipped, instruction units count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.g.a(double, double):com.baidu.location.Address");
    }

    void a(JSONObject jSONObject) {
        SQLiteDatabase sQLiteDatabase = this.d;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            this.d.beginTransaction();
            for (b bVar : b.values()) {
                if (jSONObject.has(bVar.g)) {
                    String string = jSONObject.has(bVar.h) ? jSONObject.getString(bVar.h) : "";
                    ArrayList arrayList = new ArrayList();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(bVar.g);
                    arrayList.add(bVar.a(jSONObject2));
                    arrayList.addAll(bVar.a(jSONObject2, string, bVar.i));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        this.d.execSQL((String) it.next());
                    }
                }
            }
            this.d.setTransactionSuccessful();
            this.e = -1;
            this.f = -1;
        } catch (Exception unused) {
        } catch (Throwable th) {
            try {
                this.d.endTransaction();
            } catch (Exception unused2) {
            }
            throw th;
        }
        try {
            this.d.endTransaction();
        } catch (Exception unused3) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:18:0x004a
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    boolean a() {
        /*
            r6 = this;
            com.baidu.location.e.d r0 = r6.f4266a
            com.baidu.location.e.c r0 = r0.l()
            boolean r0 = r0.l()
            r1 = 0
            if (r0 == 0) goto L75
            int r0 = r6.f
            r2 = -1
            if (r0 != r2) goto L75
            int r0 = r6.e
            if (r0 != r2) goto L75
            android.database.sqlite.SQLiteDatabase r0 = r6.d
            if (r0 == 0) goto L75
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L75
            r0 = 0
            android.database.sqlite.SQLiteDatabase r2 = r6.d     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L67
            java.lang.String r3 = "SELECT COUNT(*) FROM RGCSITE;"
            android.database.Cursor r2 = r2.rawQuery(r3, r0)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L67
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            int r3 = r2.getInt(r1)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            r6.f = r3     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            android.database.sqlite.SQLiteDatabase r3 = r6.d     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            java.lang.String r4 = "SELECT COUNT(*) FROM RGCAREA;"
            android.database.Cursor r0 = r3.rawQuery(r4, r0)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            int r3 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            r6.e = r3     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L52
            r2.close()     // Catch: java.lang.Exception -> L46
        L46:
            r0.close()     // Catch: java.lang.Exception -> L4a
            goto L75
        L4a:
            goto L75
        L4c:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r2
            r2 = r5
            goto L5a
        L52:
            r5 = r2
            r2 = r0
            r0 = r5
            goto L69
        L57:
            r1 = move-exception
            r2 = r1
            r1 = r0
        L5a:
            if (r0 == 0) goto L61
            r0.close()     // Catch: java.lang.Exception -> L60
            goto L61
        L60:
        L61:
            if (r1 == 0) goto L66
            r1.close()     // Catch: java.lang.Exception -> L66
        L66:
            throw r2
        L67:
            r2 = r0
        L69:
            if (r0 == 0) goto L70
            r0.close()     // Catch: java.lang.Exception -> L6f
            goto L70
        L6f:
        L70:
            if (r2 == 0) goto L75
            r2.close()     // Catch: java.lang.Exception -> L4a
        L75:
            int r0 = r6.f
            if (r0 != 0) goto L7f
            int r0 = r6.e
            if (r0 != 0) goto L7f
            r0 = 1
            return r0
        L7f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.g.a():boolean");
    }

    List<Poi> b(double d, double d2) {
        Poi poi;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        Poi poi2 = null;
        Cursor cursor2 = null;
        try {
            Cursor cursorRawQuery = this.d.rawQuery(b.d.a(this.f4267c, d, d2), null);
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        poi = null;
                        int i = 0;
                        while (!cursorRawQuery.isAfterLast()) {
                            try {
                                String string = cursorRawQuery.getString(0);
                                String string2 = cursorRawQuery.getString(2);
                                double d3 = cursorRawQuery.getDouble(4);
                                double d4 = cursorRawQuery.getDouble(5);
                                int i2 = cursorRawQuery.getInt(6);
                                double dC = c(d2, d, d4, d3);
                                if (dC < b.d.e) {
                                    Poi poi3 = new Poi(new String(Base64.decode(string.getBytes(), 0)), new String(Base64.decode(string2.getBytes(), 0)), 1.0d, "", "");
                                    int iA = a(i2, Math.round((float) dC));
                                    if (iA > i) {
                                        i = iA;
                                        poi = poi3;
                                    }
                                }
                                cursorRawQuery.moveToNext();
                            } catch (Exception unused) {
                                cursor2 = cursorRawQuery;
                                if (cursor2 != null) {
                                    try {
                                        cursor2.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                poi2 = poi;
                            }
                        }
                        poi2 = poi;
                    }
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused5) {
                poi = null;
            }
        } catch (Exception unused6) {
            poi = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (poi2 != null) {
            arrayList.add(poi2);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0228 A[Catch: Exception -> 0x01fb, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x01fb, blocks: (B:112:0x0228, B:86:0x01f7), top: B:133:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0210 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0221 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    JSONObject b() {
        Cursor cursorRawQuery;
        Cursor cursorRawQuery2;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        String str;
        Cursor cursor2;
        g gVar;
        String str2 = "poi";
        JSONObject jSONObject = new JSONObject();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 86400000);
        try {
            try {
                sQLiteDatabase = this.d;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            cursorRawQuery = null;
            cursor = null;
        } catch (Throwable th) {
            th = th;
            cursorRawQuery = null;
            cursorRawQuery2 = null;
        }
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    JSONArray jSONArray3 = new JSONArray();
                    JSONArray jSONArray4 = new JSONArray();
                    cursorRawQuery2 = this.d.rawQuery(String.format("SELECT * FROM RGCUPDATE WHERE type=%d AND %d > timestamp+%d ORDER BY gridkey", 0, Integer.valueOf(iCurrentTimeMillis), Integer.valueOf(this.f4266a.l().p())), null);
                    try {
                        cursorRawQuery = this.d.rawQuery(String.format("SELECT * FROM RGCUPDATE WHERE type=%d AND %d > timestamp+%d ORDER BY gridkey", 1, Integer.valueOf(iCurrentTimeMillis), Integer.valueOf(this.f4266a.l().q())), null);
                        try {
                            try {
                                if (cursorRawQuery2.moveToFirst()) {
                                    try {
                                        HashSet hashSet = new HashSet();
                                        while (!cursorRawQuery2.isAfterLast()) {
                                            String string = cursorRawQuery2.getString(0);
                                            str = str2;
                                            try {
                                                String string2 = cursorRawQuery2.getString(1);
                                                jSONArray3.put(string);
                                                hashSet.add(string2);
                                                if (stringBuffer2.length() > 0) {
                                                    stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                }
                                                stringBuffer2.append("\"");
                                                stringBuffer2.append(string);
                                                stringBuffer2.append("\"");
                                                cursorRawQuery2.moveToNext();
                                                str2 = str;
                                            } catch (Exception unused3) {
                                                cursor = cursorRawQuery2;
                                                str2 = str;
                                                if (cursor != null) {
                                                }
                                                if (cursorRawQuery != null) {
                                                }
                                                if (!jSONObject.has(str2)) {
                                                }
                                            }
                                        }
                                        str = str2;
                                        int size = hashSet.size();
                                        String[] strArr = new String[size];
                                        hashSet.toArray(strArr);
                                        for (int i = 0; i < size; i++) {
                                            jSONArray4.put(strArr[i]);
                                        }
                                    } catch (Exception unused4) {
                                        cursor = cursorRawQuery2;
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Exception unused5) {
                                            }
                                        }
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        return !jSONObject.has(str2) ? jSONObject : jSONObject;
                                    }
                                } else {
                                    str = "poi";
                                }
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        HashSet hashSet2 = new HashSet();
                                        while (!cursorRawQuery.isAfterLast()) {
                                            String string3 = cursorRawQuery.getString(0);
                                            String string4 = cursorRawQuery.getString(1);
                                            jSONArray.put(string3);
                                            hashSet2.add(string4);
                                            if (stringBuffer.length() > 0) {
                                                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                            }
                                            stringBuffer.append("\"");
                                            stringBuffer.append(string3);
                                            stringBuffer.append("\"");
                                            cursorRawQuery.moveToNext();
                                        }
                                        int size2 = hashSet2.size();
                                        String[] strArr2 = new String[size2];
                                        hashSet2.toArray(strArr2);
                                        for (int i2 = 0; i2 < size2; i2++) {
                                            jSONArray2.put(strArr2[i2]);
                                        }
                                    }
                                    if (jSONArray3.length() != 0) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("gk", jSONArray3);
                                        jSONObject2.put("ver", jSONArray4);
                                        jSONObject.put("addr", jSONObject2);
                                    }
                                    if (jSONArray.length() != 0) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("gk", jSONArray);
                                        jSONObject3.put("ver", jSONArray2);
                                        str2 = str;
                                        jSONObject.put(str2, jSONObject3);
                                    } else {
                                        str2 = str;
                                    }
                                    cursor2 = cursorRawQuery;
                                } catch (Exception unused6) {
                                    str2 = str;
                                    cursor = cursorRawQuery2;
                                    if (cursor != null) {
                                    }
                                    if (cursorRawQuery != null) {
                                    }
                                    if (!jSONObject.has(str2)) {
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursorRawQuery2 != null) {
                                    try {
                                        cursorRawQuery2.close();
                                    } catch (Exception unused7) {
                                    }
                                }
                                if (cursorRawQuery != null) {
                                    throw th;
                                }
                                try {
                                    cursorRawQuery.close();
                                    throw th;
                                } catch (Exception unused8) {
                                    throw th;
                                }
                            }
                        } catch (Exception unused9) {
                        }
                    } catch (Exception unused10) {
                        cursorRawQuery = null;
                    } catch (Throwable th3) {
                        th = th3;
                        cursorRawQuery = null;
                    }
                } else {
                    cursorRawQuery2 = null;
                    cursor2 = null;
                }
                try {
                    if (stringBuffer2.length() > 0) {
                        String str3 = String.format(Locale.US, "UPDATE RGCUPDATE SET timestamp=timestamp+1 WHERE type = %d AND gridkey IN (%s)", 0, stringBuffer2.toString());
                        gVar = this;
                        try {
                            SQLiteDatabase sQLiteDatabase2 = gVar.d;
                            if (sQLiteDatabase2 != null) {
                                sQLiteDatabase2.execSQL(str3);
                            }
                        } catch (Exception unused11) {
                            cursorRawQuery = cursor2;
                            cursor = cursorRawQuery2;
                            if (cursor != null) {
                            }
                            if (cursorRawQuery != null) {
                            }
                            if (!jSONObject.has(str2)) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            cursorRawQuery = cursor2;
                            if (cursorRawQuery2 != null) {
                            }
                            if (cursorRawQuery != null) {
                            }
                        }
                    } else {
                        gVar = this;
                    }
                    if (stringBuffer.length() > 0) {
                        String str4 = String.format(Locale.US, "UPDATE RGCUPDATE SET timestamp=timestamp+1 WHERE type = %d AND gridkey IN (%s)", 1, stringBuffer.toString());
                        SQLiteDatabase sQLiteDatabase3 = gVar.d;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.execSQL(str4);
                        }
                    }
                    if (cursorRawQuery2 != null) {
                        try {
                            cursorRawQuery2.close();
                        } catch (Exception unused12) {
                        }
                    }
                } catch (Exception unused13) {
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Exception unused14) {
                cursorRawQuery = null;
                cursor = null;
            } catch (Throwable th6) {
                th = th6;
                cursorRawQuery = null;
                cursorRawQuery2 = null;
            }
            if (cursor2 != null) {
                cursor2.close();
            }
        }
        if (!jSONObject.has(str2) && !jSONObject.has("addr")) {
            return null;
        }
    }
}
