package cn.sharesdk.framework.utils;

import android.util.Base64;
import anet.channel.util.HttpConstant;
import com.mob.tools.network.KVPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f2876a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f2877b = new d("-._~", false);

    /* JADX INFO: renamed from: cn.sharesdk.framework.utils.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2878a;

        static {
            int[] iArr = new int[a.values().length];
            f2878a = iArr;
            try {
                iArr[a.HMAC_SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2878a[a.PLAINTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum a {
        HMAC_SHA1,
        PLAINTEXT
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f2884c;
        public String d;
        public String e;
    }

    public void a(String str, String str2, String str3) {
        b bVar = this.f2876a;
        bVar.f2882a = str;
        bVar.f2883b = str2;
        bVar.e = str3;
    }

    public ArrayList<KVPair<String>> b(String str, ArrayList<KVPair<String>> arrayList) throws Throwable {
        return b(str, arrayList, a.HMAC_SHA1);
    }

    public ArrayList<KVPair<String>> c(String str, ArrayList<KVPair<String>> arrayList, a aVar) throws Throwable {
        return a(str, "PUT", arrayList, aVar);
    }

    public ArrayList<KVPair<String>> b(String str, ArrayList<KVPair<String>> arrayList, a aVar) throws Throwable {
        return a(str, "GET", arrayList, aVar);
    }

    private String b(ArrayList<KVPair<String>> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (KVPair<String> kVPair : arrayList) {
            if (i > 0) {
                sb.append('&');
            }
            sb.append(kVPair.name);
            sb.append('=');
            sb.append(kVPair.value);
            i++;
        }
        return sb.toString();
    }

    public b a() {
        return this.f2876a;
    }

    public ArrayList<KVPair<String>> a(String str, ArrayList<KVPair<String>> arrayList) throws Throwable {
        return a(str, arrayList, a.HMAC_SHA1);
    }

    public ArrayList<KVPair<String>> a(String str, ArrayList<KVPair<String>> arrayList, a aVar) throws Throwable {
        return a(str, "POST", arrayList, aVar);
    }

    public void a(String str, String str2) {
        b bVar = this.f2876a;
        bVar.f2884c = str;
        bVar.d = str2;
    }

    private ArrayList<KVPair<String>> a(String str, String str2, ArrayList<KVPair<String>> arrayList, a aVar) throws Throwable {
        String strTrim;
        String str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = AnonymousClass1.f2878a[aVar.ordinal()];
        if (i == 1) {
            SecretKeySpec secretKeySpec = new SecretKeySpec((a(this.f2876a.f2883b) + '&' + a(this.f2876a.d)).getBytes("utf-8"), "HMAC-SHA1");
            Mac mac = Mac.getInstance("HMAC-SHA1");
            mac.init(secretKeySpec);
            strTrim = new String(Base64.encode(mac.doFinal((str2 + '&' + a(str) + '&' + a(b(a(jCurrentTimeMillis, arrayList, "HMAC-SHA1")))).getBytes("utf-8")), 0)).trim();
            str3 = "HMAC-SHA1";
        } else if (i != 2) {
            str3 = null;
            strTrim = null;
        } else {
            strTrim = a(this.f2876a.f2883b) + '&' + a(this.f2876a.d);
            str3 = "PLAINTEXT";
        }
        ArrayList<KVPair<String>> arrayListA = a(jCurrentTimeMillis, str3);
        arrayListA.add(new KVPair<>("oauth_signature", strTrim));
        return arrayListA;
    }

    public String a(String str) {
        return str == null ? "" : this.f2877b.escape(str);
    }

    private ArrayList<KVPair<String>> a(long j, ArrayList<KVPair<String>> arrayList, String str) {
        HashMap map = new HashMap();
        if (arrayList != null) {
            for (KVPair<String> kVPair : arrayList) {
                map.put(a(kVPair.name), a(kVPair.value));
            }
        }
        ArrayList<KVPair<String>> arrayListA = a(j, str);
        if (arrayListA != null) {
            for (KVPair<String> kVPair2 : arrayListA) {
                map.put(a(kVPair2.name), a(kVPair2.value));
            }
        }
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = (String) ((Map.Entry) it.next()).getKey();
            i++;
        }
        Arrays.sort(strArr);
        ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
        for (int i2 = 0; i2 < size; i2++) {
            String str2 = strArr[i2];
            arrayList2.add(new KVPair<>(str2, map.get(str2)));
        }
        return arrayList2;
    }

    private ArrayList<KVPair<String>> a(long j, String str) {
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        arrayList.add(new KVPair<>("oauth_consumer_key", this.f2876a.f2882a));
        arrayList.add(new KVPair<>("oauth_signature_method", str));
        arrayList.add(new KVPair<>("oauth_timestamp", String.valueOf(j / 1000)));
        arrayList.add(new KVPair<>("oauth_nonce", String.valueOf(j)));
        arrayList.add(new KVPair<>("oauth_version", "1.0"));
        String str2 = this.f2876a.f2884c;
        if (str2 != null && str2.length() > 0) {
            arrayList.add(new KVPair<>("oauth_token", str2));
        }
        return arrayList;
    }

    public ArrayList<KVPair<String>> a(ArrayList<KVPair<String>> arrayList) {
        StringBuilder sb = new StringBuilder("OAuth ");
        int i = 0;
        for (KVPair<String> kVPair : arrayList) {
            if (i > 0) {
                sb.append(',');
            }
            String strA = a(kVPair.value);
            sb.append(kVPair.name);
            sb.append("=\"");
            sb.append(strA);
            sb.append("\"");
            i++;
        }
        ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
        arrayList2.add(new KVPair<>(HttpConstant.AUTHORIZATION, sb.toString()));
        arrayList2.add(new KVPair<>("Content-Type", Headers.VALUE_APPLICATION_URLENCODED));
        return arrayList2;
    }
}
