package xyz.adscope.common.network;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import anet.channel.util.HttpConstant;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.net.URI;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import xyz.adscope.common.network.Params;

/* JADX INFO: loaded from: classes6.dex */
public class Url {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28086c;
    private final String d;
    private final String e;
    private final String f;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f28087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f28088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f28089c;
        private List<String> d;
        private Params.Builder e;
        private String f;

        public Builder addPath(int i) {
            return addPath(Integer.toString(i));
        }

        public Builder addQuery(String str, int i) {
            return addQuery(str, Integer.toString(i));
        }

        public Url build() {
            return new Url(this);
        }

        public Builder clearPath() {
            this.d.clear();
            return this;
        }

        public Builder clearQuery() {
            this.e.clear();
            return this;
        }

        public Builder removeQuery(String str) {
            this.e.remove(str);
            return this;
        }

        public Builder setFragment(String str) {
            this.f = str;
            return this;
        }

        public Builder setHost(String str) {
            this.f28088b = str;
            return this;
        }

        public Builder setPath(String str) {
            this.d = Url.c(str);
            return this;
        }

        public Builder setPort(int i) {
            this.f28089c = i;
            return this;
        }

        public Builder setQuery(String str) {
            this.e = Url.d(str).builder();
            return this;
        }

        public Builder setScheme(String str) {
            this.f28087a = str;
            return this;
        }

        private Builder(String str) {
            URI uriCreate = URI.create(str);
            this.f28087a = uriCreate.getScheme();
            this.f28088b = uriCreate.getHost();
            this.f28089c = Url.b(uriCreate.getPort());
            this.d = Url.c(uriCreate.getPath());
            this.e = Url.d(uriCreate.getQuery()).builder();
            this.f = uriCreate.getFragment();
        }

        public Builder addPath(long j) {
            return addPath(Long.toString(j));
        }

        public Builder addQuery(String str, long j) {
            return addQuery(str, Long.toString(j));
        }

        public Builder setQuery(Params params) {
            this.e = params.builder();
            return this;
        }

        public Builder addPath(boolean z) {
            return addPath(Boolean.toString(z));
        }

        public Builder addQuery(String str, boolean z) {
            return addQuery(str, Boolean.toString(z));
        }

        public Builder addPath(char c2) {
            return addPath(String.valueOf(c2));
        }

        public Builder addQuery(String str, char c2) {
            return addQuery(str, String.valueOf(c2));
        }

        public Builder addPath(double d) {
            return addPath(Double.toString(d));
        }

        public Builder addQuery(String str, double d) {
            return addQuery(str, Double.toString(d));
        }

        public Builder addPath(float f) {
            return addPath(Float.toString(f));
        }

        public Builder addQuery(String str, float f) {
            return addQuery(str, Float.toString(f));
        }

        public Builder addPath(String str) {
            this.d.add(str);
            return this;
        }

        public Builder addQuery(String str, short s) {
            return addQuery(str, Integer.toString(s));
        }

        public Builder addQuery(String str, String str2) {
            this.e.add(str, str2);
            return this;
        }

        public Builder addQuery(String str, List<String> list) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                addQuery(str, it.next());
            }
            return this;
        }

        public Builder addQuery(Params params) {
            for (Map.Entry<String, List<Object>> entry : params.entrySet()) {
                String key = entry.getKey();
                for (Object obj : entry.getValue()) {
                    if (obj instanceof CharSequence) {
                        addQuery(key, obj.toString());
                    }
                }
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(int i) {
        if (i > 0) {
            return i;
        }
        return 80;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> c(String str) {
        LinkedList linkedList = new LinkedList();
        if (!TextUtils.isEmpty(str)) {
            while (str.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                str = str.substring(1);
            }
            while (str.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                str = str.substring(0, str.length() - 1);
            }
            Collections.addAll(linkedList, str.split(HXBridgeUtil.SPLIT_MARK));
        }
        return linkedList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Params d(String str) {
        String strSubstring;
        Params.Builder builderNewBuilder = Params.newBuilder();
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("?")) {
                str = str.substring(1);
            }
            for (String str2 : str.split("&")) {
                int iIndexOf = str2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
                strSubstring = "";
                if (iIndexOf > 0) {
                    String strSubstring2 = str2.substring(0, iIndexOf);
                    strSubstring = iIndexOf < str2.length() - 1 ? str2.substring(iIndexOf + 1) : "";
                    str2 = strSubstring2;
                }
                builderNewBuilder.add(str2, strSubstring);
            }
        }
        return builderNewBuilder.build();
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public Builder builder() {
        return newBuilder(toString());
    }

    public List<String> copyPath() {
        return c(this.d);
    }

    @Deprecated
    public Params copyQuery() {
        return getParams();
    }

    public String getFragment() {
        return this.f;
    }

    public String getHost() {
        return this.f28085b;
    }

    public Params getParams() {
        return d(this.e);
    }

    public String getPath() {
        return this.d;
    }

    public int getPort() {
        return this.f28086c;
    }

    public String getQuery() {
        return this.e;
    }

    public String getScheme() {
        return this.f28084a;
    }

    public Url location(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (URLUtil.isNetworkUrl(str)) {
            return newBuilder(str).build();
        }
        URI uriCreate = URI.create(str);
        if (str.startsWith(HXBridgeUtil.SPLIT_MARK)) {
            return builder().setPath(uriCreate.getPath()).setQuery(uriCreate.getQuery()).setFragment(uriCreate.getFragment()).build();
        }
        if (!str.contains("../")) {
            List<String> listC = c(getPath());
            listC.addAll(c(uriCreate.getPath()));
            return builder().setPath(TextUtils.join(HXBridgeUtil.SPLIT_MARK, listC)).setQuery(uriCreate.getQuery()).setFragment(uriCreate.getFragment()).build();
        }
        List<String> listC2 = c(getPath());
        List<String> listC3 = c(uriCreate.getPath());
        List<String> listSubList = listC3.subList(listC3.lastIndexOf("..") + 1, listC3.size());
        if (listC2.isEmpty()) {
            return builder().setPath(TextUtils.join(HXBridgeUtil.SPLIT_MARK, listSubList)).setQuery(uriCreate.getQuery()).setFragment(uriCreate.getFragment()).build();
        }
        List<String> listSubList2 = listC2.subList(0, (listC2.size() - r3) - 2);
        listSubList2.addAll(listSubList);
        return builder().setPath(TextUtils.join(HXBridgeUtil.SPLIT_MARK, listSubList2)).setQuery(uriCreate.getQuery()).setFragment(uriCreate.getFragment()).build();
    }

    public String toString() {
        return toString(false);
    }

    private Url(Builder builder) {
        this.f28084a = builder.f28087a;
        this.f28085b = builder.f28088b;
        this.f28086c = builder.f28089c;
        this.d = a((List<String>) builder.d, false);
        this.e = builder.e.build().toString(false);
        this.f = builder.f;
    }

    public String toString(boolean z) {
        return this.f28084a + HttpConstant.SCHEME_SPLIT + this.f28085b + c(this.f28086c) + a(c(this.d), z) + a(d(this.e), z) + a(this.f, z);
    }

    private static String a(List<String> list, boolean z) {
        if (list.isEmpty()) {
            return HXBridgeUtil.SPLIT_MARK;
        }
        StringBuilder sb = new StringBuilder();
        for (String strEncode : list) {
            sb.append(HXBridgeUtil.SPLIT_MARK);
            if (z) {
                strEncode = Uri.encode(strEncode);
            }
            sb.append(strEncode);
        }
        return sb.toString();
    }

    private static String c(int i) {
        return (i <= 0 || i == 80) ? "" : String.format(Locale.getDefault(), ":%d", Integer.valueOf(i));
    }

    private static String a(Params params, boolean z) {
        String string = params.toString(z);
        return TextUtils.isEmpty(string) ? "" : String.format("?%s", string);
    }

    private static String a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Object[] objArr = new Object[1];
        if (z) {
            str = Uri.encode(str);
        }
        objArr[0] = str;
        return String.format("#%s", objArr);
    }
}
