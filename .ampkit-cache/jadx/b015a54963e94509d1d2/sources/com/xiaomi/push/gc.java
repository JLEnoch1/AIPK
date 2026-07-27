package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f19514a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final DateFormat f570a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f19516c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private gg f571a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<fz> f572a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, Object> f573a;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static final String f569a = Locale.getDefault().getLanguage().toLowerCase();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f19515b = null;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        f570a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        f19516c = gn.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        f19514a = 0L;
    }

    public gc() {
        this.d = f19515b;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f572a = new CopyOnWriteArrayList();
        this.f573a = new HashMap();
        this.f571a = null;
    }

    public gc(Bundle bundle) {
        this.d = f19515b;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f572a = new CopyOnWriteArrayList();
        this.f573a = new HashMap();
        this.f571a = null;
        this.f = bundle.getString("ext_to");
        this.g = bundle.getString("ext_from");
        this.h = bundle.getString("ext_chid");
        this.e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f572a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                fz fzVarA = fz.a((Bundle) parcelable);
                if (fzVarA != null) {
                    this.f572a.add(fzVarA);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f571a = new gg(bundle2);
        }
    }

    public static synchronized String i() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(f19516c);
        long j = f19514a;
        f19514a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    public static String q() {
        return f569a;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.d)) {
            bundle.putString("ext_ns", this.d);
        }
        if (!TextUtils.isEmpty(this.g)) {
            bundle.putString("ext_from", this.g);
        }
        if (!TextUtils.isEmpty(this.f)) {
            bundle.putString("ext_to", this.f);
        }
        if (!TextUtils.isEmpty(this.e)) {
            bundle.putString("ext_pkt_id", this.e);
        }
        if (!TextUtils.isEmpty(this.h)) {
            bundle.putString("ext_chid", this.h);
        }
        gg ggVar = this.f571a;
        if (ggVar != null) {
            bundle.putBundle("ext_ERROR", ggVar.a());
        }
        List<fz> list = this.f572a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            Iterator<fz> it = this.f572a.iterator();
            int i = 0;
            while (it.hasNext()) {
                Bundle bundleA = it.next().a();
                if (bundleA != null) {
                    bundleArr[i] = bundleA;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    public fz a(String str) {
        return a(str, null);
    }

    public fz a(String str, String str2) {
        for (fz fzVar : this.f572a) {
            if (str2 == null || str2.equals(fzVar.b())) {
                if (str.equals(fzVar.m471a())) {
                    return fzVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public gg m482a() {
        return this.f571a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Object m483a(String str) {
        Map<String, Object> map = this.f573a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo481a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<fz> m484a() {
        if (this.f572a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f572a));
    }

    public void a(fz fzVar) {
        this.f572a.add(fzVar);
    }

    public void a(gg ggVar) {
        this.f571a = ggVar;
    }

    public synchronized Collection<String> b() {
        if (this.f573a == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f573a.keySet()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        gc gcVar = (gc) obj;
        gg ggVar = this.f571a;
        if (ggVar == null ? gcVar.f571a != null : !ggVar.equals(gcVar.f571a)) {
            return false;
        }
        String str = this.g;
        if (str == null ? gcVar.g != null : !str.equals(gcVar.g)) {
            return false;
        }
        if (!this.f572a.equals(gcVar.f572a)) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null ? gcVar.e != null : !str2.equals(gcVar.e)) {
            return false;
        }
        String str3 = this.h;
        if (str3 == null ? gcVar.h != null : !str3.equals(gcVar.h)) {
            return false;
        }
        Map<String, Object> map = this.f573a;
        if (map == null ? gcVar.f573a != null : !map.equals(gcVar.f573a)) {
            return false;
        }
        String str4 = this.f;
        if (str4 == null ? gcVar.f != null : !str4.equals(gcVar.f)) {
            return false;
        }
        String str5 = this.d;
        String str6 = gcVar.d;
        if (str5 != null) {
            if (str5.equals(str6)) {
                return true;
            }
        } else if (str6 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.d;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.h;
        int iHashCode5 = (((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f572a.hashCode()) * 31) + this.f573a.hashCode()) * 31;
        gg ggVar = this.f571a;
        return iHashCode5 + (ggVar != null ? ggVar.hashCode() : 0);
    }

    public String j() {
        if ("ID_NOT_AVAILABLE".equals(this.e)) {
            return null;
        }
        if (this.e == null) {
            this.e = i();
        }
        return this.e;
    }

    public String k() {
        return this.h;
    }

    public void k(String str) {
        this.e = str;
    }

    public String l() {
        return this.f;
    }

    public void l(String str) {
        this.h = str;
    }

    public String m() {
        return this.g;
    }

    public void m(String str) {
        this.f = str;
    }

    public String n() {
        return this.i;
    }

    public void n(String str) {
        this.g = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected synchronized String o() {
        StringBuilder sb;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        Exception e;
        String str;
        sb = new StringBuilder();
        Iterator<fz> it = m484a().iterator();
        while (it.hasNext()) {
            sb.append(it.next().d());
        }
        Map<String, Object> map = this.f573a;
        if (map != null && !map.isEmpty()) {
            sb.append("<properties xmlns=\"http://www.jivesoftware.com/xmlns/xmpp/properties\">");
            for (String str2 : b()) {
                Object objM483a = m483a(str2);
                sb.append("<property>");
                sb.append("<name>");
                sb.append(gn.a(str2));
                sb.append("</name>");
                sb.append("<value type=\"");
                if (objM483a instanceof Integer) {
                    sb.append("integer\">");
                    sb.append(objM483a);
                    str = "</value>";
                } else if (objM483a instanceof Long) {
                    sb.append("long\">");
                    sb.append(objM483a);
                    str = "</value>";
                } else if (objM483a instanceof Float) {
                    sb.append("float\">");
                    sb.append(objM483a);
                    str = "</value>";
                } else if (objM483a instanceof Double) {
                    sb.append("double\">");
                    sb.append(objM483a);
                    str = "</value>";
                } else if (objM483a instanceof Boolean) {
                    sb.append("boolean\">");
                    sb.append(objM483a);
                    str = "</value>";
                } else if (objM483a instanceof String) {
                    sb.append("string\">");
                    sb.append(gn.a((String) objM483a));
                    str = "</value>";
                } else {
                    ObjectOutputStream objectOutputStream2 = null;
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                            try {
                                try {
                                    objectOutputStream.writeObject(objM483a);
                                    sb.append("java-object\">");
                                    sb.append(gn.a(byteArrayOutputStream.toByteArray()));
                                    sb.append("</value>");
                                    try {
                                        objectOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    objectOutputStream2 = objectOutputStream;
                                    if (objectOutputStream2 != null) {
                                        try {
                                            objectOutputStream2.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (byteArrayOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th;
                                    } catch (Exception unused3) {
                                        throw th;
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                if (objectOutputStream != null) {
                                    try {
                                        objectOutputStream.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                sb.append("</property>");
                            }
                        } catch (Exception e3) {
                            e = e3;
                            objectOutputStream = null;
                            e = e;
                            e.printStackTrace();
                            if (objectOutputStream != null) {
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            sb.append("</property>");
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        byteArrayOutputStream = null;
                        objectOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream = null;
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused5) {
                    }
                    sb.append("</property>");
                }
                sb.append(str);
                sb.append("</property>");
            }
            sb.append("</properties>");
        }
        return sb.toString();
    }

    public void o(String str) {
        this.i = str;
    }

    public String p() {
        return this.d;
    }
}
