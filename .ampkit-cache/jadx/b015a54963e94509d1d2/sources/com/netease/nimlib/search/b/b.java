package com.netease.nimlib.search.b;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16628b;

        /* JADX INFO: renamed from: com.netease.nimlib.search.b.b$a$a, reason: collision with other inner class name */
        static class C0575a implements Comparator<a> {
            C0575a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(a aVar, a aVar2) {
                return aVar.f16627a - aVar2.f16627a;
            }
        }

        public a(int i, int i2) {
            this.f16627a = i;
            this.f16628b = i2;
        }

        public String toString() {
            return "[" + this.f16627a + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f16628b + "]";
        }
    }

    /* JADX INFO: renamed from: com.netease.nimlib.search.b.b$b, reason: collision with other inner class name */
    public static class C0576b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16629a = new b();
    }

    public ArrayList<a> a(String str, String str2, boolean z, boolean z2) {
        ArrayList<a> arrayList = new ArrayList<>();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return arrayList;
        }
        String lowerCase = str.toLowerCase(Locale.CHINA);
        for (String str3 : com.netease.nimlib.search.b.a.a().a(str2.toLowerCase(Locale.CHINA), z2)) {
            int iA = com.netease.nimlib.search.b.a.a().a(str3.charAt(0));
            int iIndexOf = -1;
            while (true) {
                iIndexOf = lowerCase.indexOf(str3, iIndexOf + 1);
                if (iIndexOf != -1) {
                    if (!z || iA != 0 || iIndexOf <= 0 || iA != com.netease.nimlib.search.b.a.a().a(lowerCase.charAt(iIndexOf - 1))) {
                        arrayList.add(new a(iIndexOf, (str3.length() + iIndexOf) - 1));
                    }
                }
            }
        }
        return a(arrayList);
    }

    private ArrayList<a> a(ArrayList<a> arrayList) {
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<a> it = arrayList.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            a next = it.next();
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                a aVar = (a) it2.next();
                if (a(next, aVar)) {
                    aVar.f16627a = Math.min(next.f16627a, aVar.f16627a);
                    aVar.f16628b = Math.max(next.f16628b, aVar.f16628b);
                    z = true;
                    break;
                }
            }
            if (!z) {
                arrayList2.add(next);
            }
        }
        Collections.sort(arrayList2, new a.C0575a());
        ArrayList<a> arrayList3 = new ArrayList<>(arrayList2.size());
        if (arrayList2.size() <= 1) {
            arrayList3.addAll(arrayList2);
        } else {
            a aVar2 = (a) arrayList2.get(0);
            for (int i = 1; i < arrayList2.size(); i++) {
                a aVar3 = (a) arrayList2.get(i);
                int i2 = aVar2.f16628b;
                if (i2 + 1 == aVar3.f16627a) {
                    aVar2.f16628b = aVar3.f16628b;
                } else {
                    arrayList3.add(new a(aVar2.f16627a, i2));
                    aVar2.f16627a = aVar3.f16627a;
                    aVar2.f16628b = aVar3.f16628b;
                }
                if (i == arrayList2.size() - 1) {
                    arrayList3.add(new a(aVar2.f16627a, aVar2.f16628b));
                }
            }
        }
        return arrayList3;
    }

    private boolean a(a aVar, a aVar2) {
        a aVar3 = aVar.f16627a <= aVar2.f16627a ? aVar : aVar2;
        if (aVar3 == aVar) {
            aVar = aVar2;
        }
        return aVar3.f16628b >= aVar.f16627a;
    }

    public static b a() {
        return C0576b.f16629a;
    }
}
