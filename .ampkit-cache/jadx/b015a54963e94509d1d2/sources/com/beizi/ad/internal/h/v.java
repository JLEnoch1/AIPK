package com.beizi.ad.internal.h;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.umeng.analytics.pro.cj;
import com.xiaomi.mipush.sdk.Constants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6663a = false;
    private static SimpleDateFormat l;
    private static SimpleDateFormat m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6665c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private w k;

    static {
        Locale locale = Locale.US;
        l = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZZZZZ", locale);
        m = new SimpleDateFormat("yyyy-MM-dd'T'HH:mmZZZZZ", locale);
    }

    private v() {
    }

    public static v j(String str) {
        v vVar = new v();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull("id")) {
                vVar.a(jSONObject.getString("id"));
            }
            if (!jSONObject.isNull("description")) {
                vVar.b(jSONObject.getString("description"));
            }
            if (!jSONObject.isNull(MapController.LOCATION_LAYER_TAG)) {
                vVar.c(jSONObject.getString(MapController.LOCATION_LAYER_TAG));
            }
            if (!jSONObject.isNull("summary")) {
                vVar.d(jSONObject.getString("summary"));
            }
            if (!jSONObject.isNull(cj.r)) {
                vVar.e(jSONObject.getString(cj.r));
            }
            if (!jSONObject.isNull(cj.s)) {
                if (jSONObject.isNull(cj.r)) {
                    vVar.e(jSONObject.getString(cj.s));
                }
                vVar.f(jSONObject.getString(cj.s));
            }
            if (!jSONObject.isNull("status")) {
                vVar.g(jSONObject.getString("status"));
            }
            if (!jSONObject.isNull("freebusy")) {
                vVar.h(jSONObject.getString("freebusy"));
            }
            if (!jSONObject.isNull(NotificationCompat.CATEGORY_REMINDER)) {
                vVar.i(jSONObject.getString(NotificationCompat.CATEGORY_REMINDER));
            }
            if (!jSONObject.isNull("recurrence")) {
                vVar.a(new w());
                JSONObject jSONObject2 = jSONObject.getJSONObject("recurrence");
                if (!jSONObject2.isNull("frequency")) {
                    vVar.i().a(jSONObject2.getString("frequency"));
                }
                if (!jSONObject2.isNull("interval")) {
                    vVar.i().a(jSONObject2.getInt("interval"));
                }
                if (!jSONObject2.isNull("expires")) {
                    vVar.i().b(jSONObject2.getString("expires"));
                }
                if (!jSONObject2.isNull("exceptionDates")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("exceptionDates");
                    int length = jSONArray.length();
                    vVar.i().a(new String[length]);
                    for (int i = 0; i < length; i++) {
                        vVar.i().d()[i] = jSONArray.getString(i);
                    }
                }
                if (!jSONObject2.isNull("daysInWeek")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("daysInWeek");
                    int length2 = jSONArray2.length();
                    vVar.i().a(new int[length2]);
                    for (int i2 = 0; i2 < length2; i2++) {
                        vVar.i().e()[i2] = jSONArray2.getInt(i2);
                    }
                }
                if (!jSONObject2.isNull("daysInMonth")) {
                    JSONArray jSONArray3 = jSONObject2.getJSONArray("daysInMonth");
                    int length3 = jSONArray3.length();
                    vVar.i().b(new int[length3]);
                    for (int i3 = 0; i3 < length3; i3++) {
                        vVar.i().f()[i3] = jSONArray3.getInt(i3);
                    }
                }
                if (!jSONObject2.isNull("daysInYear")) {
                    JSONArray jSONArray4 = jSONObject2.getJSONArray("daysInYear");
                    int length4 = jSONArray4.length();
                    vVar.i().c(new int[length4]);
                    for (int i4 = 0; i4 < length4; i4++) {
                        vVar.i().g()[i4] = jSONArray4.getInt(i4);
                    }
                }
                if (!jSONObject2.isNull("weeksInMonth")) {
                    JSONArray jSONArray5 = jSONObject2.getJSONArray("weeksInMonth");
                    int length5 = jSONArray5.length();
                    vVar.i().e(new int[length5]);
                    for (int i5 = 0; i5 < length5; i5++) {
                        vVar.i().i()[i5] = jSONArray5.getInt(i5);
                    }
                }
                if (!jSONObject2.isNull("monthsInYear")) {
                    JSONArray jSONArray6 = jSONObject2.getJSONArray("monthsInYear");
                    int length6 = jSONArray6.length();
                    vVar.i().d(new int[length6]);
                    for (int i6 = 0; i6 < length6; i6++) {
                        vVar.i().h()[i6] = jSONArray6.getInt(i6);
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return vVar;
    }

    private long k(String str) {
        try {
            try {
                try {
                    return l.parse(str).getTime();
                } catch (ParseException unused) {
                    return Long.parseLong(str);
                }
            } catch (ParseException unused2) {
                return m.parse(str).getTime();
            }
        } catch (NumberFormatException unused3) {
            return -1L;
        }
    }

    public void a(String str) {
        this.f6664b = str;
    }

    public void b(String str) {
        this.f6665c = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.e = str;
    }

    public void e(String str) {
        this.f = str;
    }

    public void f(String str) {
        this.g = str;
    }

    public void g(String str) {
        this.h = str;
    }

    public void h(String str) {
        this.i = str;
    }

    public void i(String str) {
        this.j = str;
    }

    public String a() {
        return this.f6665c;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.g;
    }

    public String f() {
        return this.h;
    }

    public String g() {
        return this.i;
    }

    public String h() {
        return this.j;
    }

    public w i() {
        return this.k;
    }

    public void a(w wVar) {
        this.k = wVar;
    }

    @SuppressLint({"NewApi", "InlinedApi"})
    public Intent j() {
        Intent type;
        boolean z = !f6663a;
        if (z) {
            type = new Intent("android.intent.action.EDIT").setData(Uri.parse(com.beizi.ad.lance.a.b.b("Y29udGVudDovL2NvbS5hbmRyb2lkLmNhbGVuZGFyL2V2ZW50cw==")));
        } else {
            type = new Intent("android.intent.action.EDIT").setType("vnd.android.cursor.item/event");
        }
        if (!o.a(a())) {
            type.putExtra("title", a());
        }
        if (!o.a(b())) {
            type.putExtra("eventLocation", b());
        }
        if (!o.a(c())) {
            type.putExtra("description", c());
        }
        if (!o.a(d())) {
            long jK = k(d());
            if (jK > 0) {
                type.putExtra("beginTime", jK);
            }
        }
        if (!o.a(e())) {
            long jK2 = k(e());
            if (jK2 > 0) {
                type.putExtra("endTime", jK2);
            }
        }
        if (!o.a(f()) && z) {
            type.putExtra("eventStatus", f());
        }
        if (!o.a(g()) && z) {
            type.putExtra(MapBundleKey.MapObjKey.OBJ_SL_VISI, !g().equals("opaque"));
        }
        if (!o.a(h())) {
            long jK3 = k(h());
            if (jK3 < 0) {
                if (z) {
                    type.putExtra("minutes", Math.abs(jK3 / 60000));
                }
            } else if (!o.a(d()) && z) {
                long jK4 = k(d());
                if (jK4 > 0) {
                    type.putExtra("minutes", Math.abs((jK4 - jK3) / 60000));
                }
            }
        }
        String str = "";
        StringBuilder sb = new StringBuilder("");
        if (i() != null) {
            String strA = i().a();
            if (!o.a(strA)) {
                if ("daily".equals(strA)) {
                    sb.append("FREQ=DAILY;");
                } else if ("weekly".equals(strA)) {
                    sb.append("FREQ=WEEKLY;");
                } else if ("monthly".equals(strA)) {
                    sb.append("FREQ=MONTHLY;");
                } else if ("yearly".equals(strA)) {
                    sb.append("FREQ=YEARLY;");
                }
                str = strA;
            }
            if (i().b() > 0) {
                sb.append("INTERVAL=");
                sb.append(i().b());
                sb.append(";");
            }
            if ("weekly".equals(str) && i().e() != null && i().e().length > 0) {
                sb.append("BYDAY=");
                for (int i : i().e()) {
                    switch (i) {
                        case 0:
                            sb.append("SU,");
                            break;
                        case 1:
                            sb.append("MO,");
                            break;
                        case 2:
                            sb.append("TU,");
                            break;
                        case 3:
                            sb.append("WE,");
                            break;
                        case 4:
                            sb.append("TH,");
                            break;
                        case 5:
                            sb.append("FR,");
                            break;
                        case 6:
                            sb.append("SA,");
                            break;
                    }
                }
                sb.setCharAt(sb.length() - 1, ';');
            }
            if ("monthly".equals(str) && i().f() != null && i().f().length > 0) {
                sb.append("BYMONTHDAY=");
                for (int i2 : i().f()) {
                    sb.append(i2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.setCharAt(sb.length() - 1, ';');
            }
            if ("yearly".equals(str) && i().g() != null && i().g().length > 0) {
                sb.append("BYYEARDAY=");
                for (int i3 : i().g()) {
                    sb.append(i3);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.setCharAt(sb.length() - 1, ';');
            }
            if ("yearly".equals(str) && i().h() != null && i().h().length > 0) {
                sb.append("BYMONTH=");
                for (int i4 : i().h()) {
                    sb.append(i4);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.setCharAt(sb.length() - 1, ';');
            }
            if ("monthly".equals(str) && i().i() != null && i().i().length > 0) {
                sb.append("BYWEEKNO=");
                for (int i5 : i().i()) {
                    sb.append(i5);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.setCharAt(sb.length() - 1, ';');
            }
            if (!o.a(i().c())) {
                sb.append("UNTIL=");
                sb.append(i().c());
                sb.append(";");
            }
            if (i().d() != null && i().d().length > 0) {
                sb.append("EXDATE=");
                for (String str2 : i().d()) {
                    sb.append(str2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.setCharAt(sb.length() - 1, ';');
            }
            type.putExtra("rrule", sb.toString());
        }
        return type;
    }
}
