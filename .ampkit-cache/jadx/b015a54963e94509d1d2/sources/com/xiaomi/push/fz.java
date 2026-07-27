package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class fz implements gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19501a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<fz> f561a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String[] f562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19502b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String[] f563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19503c;

    public fz(String str, String str2, String[] strArr, String[] strArr2) {
        this.f561a = null;
        this.f19501a = str;
        this.f19502b = str2;
        this.f562a = strArr;
        this.f563b = strArr2;
    }

    public fz(String str, String str2, String[] strArr, String[] strArr2, String str3, List<fz> list) {
        this.f19501a = str;
        this.f19502b = str2;
        this.f562a = strArr;
        this.f563b = strArr2;
        this.f19503c = str3;
        this.f561a = list;
    }

    public static fz a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> setKeySet = bundle2.keySet();
        String[] strArr = new String[setKeySet.size()];
        String[] strArr2 = new String[setKeySet.size()];
        int i = 0;
        for (String str : setKeySet) {
            strArr[i] = str;
            strArr2[i] = bundle2.getString(str);
            i++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            ArrayList arrayList2 = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList2.add(a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new fz(string, string2, strArr, strArr2, string3, arrayList);
    }

    public static Parcelable[] a(List<fz> list) {
        return a((fz[]) list.toArray(new fz[list.size()]));
    }

    public static Parcelable[] a(fz[] fzVarArr) {
        if (fzVarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[fzVarArr.length];
        for (int i = 0; i < fzVarArr.length; i++) {
            parcelableArr[i] = fzVarArr[i].m470a();
        }
        return parcelableArr;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.f19501a);
        bundle.putString("ext_ns", this.f19502b);
        bundle.putString("ext_text", this.f19503c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f562a;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f562a;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f563b[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<fz> list = this.f561a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", a(this.f561a));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Parcelable m470a() {
        return a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m471a() {
        return this.f19501a;
    }

    public String a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (this.f562a == null) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.f562a;
            if (i >= strArr.length) {
                return null;
            }
            if (str.equals(strArr[i])) {
                return this.f563b[i];
            }
            i++;
        }
    }

    public void a(fz fzVar) {
        if (this.f561a == null) {
            this.f561a = new ArrayList();
        }
        if (this.f561a.contains(fzVar)) {
            return;
        }
        this.f561a.add(fzVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m472a(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = gn.a(str);
        }
        this.f19503c = str;
    }

    public String b() {
        return this.f19502b;
    }

    public String c() {
        return !TextUtils.isEmpty(this.f19503c) ? gn.b(this.f19503c) : this.f19503c;
    }

    @Override // com.xiaomi.push.gd
    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f19501a);
        if (!TextUtils.isEmpty(this.f19502b)) {
            sb.append(" ");
            sb.append("xmlns=");
            sb.append("\"");
            sb.append(this.f19502b);
            sb.append("\"");
        }
        String[] strArr = this.f562a;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f562a.length; i++) {
                if (!TextUtils.isEmpty(this.f563b[i])) {
                    sb.append(" ");
                    sb.append(this.f562a[i]);
                    sb.append("=\"");
                    sb.append(gn.a(this.f563b[i]));
                    sb.append("\"");
                }
            }
        }
        if (TextUtils.isEmpty(this.f19503c)) {
            List<fz> list = this.f561a;
            if (list == null || list.size() <= 0) {
                sb.append("/>");
                return sb.toString();
            }
            sb.append(">");
            Iterator<fz> it = this.f561a.iterator();
            while (it.hasNext()) {
                sb.append(it.next().d());
            }
        } else {
            sb.append(">");
            sb.append(this.f19503c);
        }
        sb.append("</");
        sb.append(this.f19501a);
        sb.append(">");
        return sb.toString();
    }

    public String toString() {
        return d();
    }
}
