package xyz.adscope.common.network;

import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class Params {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, List<Object>> f28065a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, List<Object>> f28066a;

        public Builder add(String str, int i) {
            return add(str, Integer.toString(i));
        }

        public Builder binaries(String str, List<Binary> list) {
            Iterator<Binary> it = list.iterator();
            while (it.hasNext()) {
                binary(str, it.next());
            }
            return this;
        }

        public Builder binary(String str, Binary binary) {
            return a(str, binary);
        }

        public Params build() {
            return new Params(this);
        }

        public Builder clear() {
            this.f28066a.clear();
            return this;
        }

        public Builder file(String str, File file) {
            return a(str, file);
        }

        public Builder files(String str, List<File> list) {
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                a(str, it.next());
            }
            return this;
        }

        public Builder remove(String str) {
            this.f28066a.remove(str);
            return this;
        }

        public Builder set(Params params) {
            return clear().add(params);
        }

        private Builder a(String str, Object obj) {
            if (!TextUtils.isEmpty(str)) {
                if (!this.f28066a.containsKey(str)) {
                    this.f28066a.put(str, new ArrayList(1));
                }
                if (obj == null) {
                    obj = "";
                }
                if (obj instanceof File) {
                    obj = new FileBinary((File) obj);
                }
                this.f28066a.get(str).add(obj);
            }
            return this;
        }

        public Builder add(String str, long j) {
            return add(str, Long.toString(j));
        }

        private Builder() {
            this.f28066a = new LinkedHashMap();
        }

        public Builder add(String str, boolean z) {
            return add(str, Boolean.toString(z));
        }

        public Builder add(String str, char c2) {
            return add(str, String.valueOf(c2));
        }

        private Builder(Map<String, List<Object>> map) {
            this.f28066a = map;
        }

        public Builder add(String str, double d) {
            return add(str, Double.toString(d));
        }

        public Builder add(String str, float f) {
            return add(str, Float.toString(f));
        }

        public Builder add(String str, short s) {
            return add(str, Integer.toString(s));
        }

        public Builder add(String str, CharSequence charSequence) {
            return a(str, charSequence);
        }

        public Builder add(String str, List<String> list) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                add(str, it.next());
            }
            return this;
        }

        public Builder add(Params params) {
            for (Map.Entry<String, List<Object>> entry : params.entrySet()) {
                String key = entry.getKey();
                Iterator<Object> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    a(key, it.next());
                }
            }
            return this;
        }

        public Builder add(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                add(entry.getKey(), entry.getValue());
            }
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public Builder builder() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<Object>> entry : this.f28065a.entrySet()) {
            linkedHashMap.put(entry.getKey(), new ArrayList(entry.getValue()));
        }
        return new Builder(linkedHashMap);
    }

    public boolean containsKey(String str) {
        return this.f28065a.containsKey(str);
    }

    public Set<Map.Entry<String, List<Object>>> entrySet() {
        return this.f28065a.entrySet();
    }

    public List<Object> get(String str) {
        return this.f28065a.get(str);
    }

    public Object getFirst(String str) {
        List<Object> list = this.f28065a.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public boolean hasBinary() {
        Iterator<Map.Entry<String, List<Object>>> it = entrySet().iterator();
        while (it.hasNext()) {
            List<Object> value = it.next().getValue();
            if (value.size() > 0) {
                Iterator<Object> it2 = value.iterator();
                while (it2.hasNext()) {
                    if (it2.next() instanceof Binary) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isEmpty() {
        return this.f28065a.isEmpty();
    }

    public Set<String> keySet() {
        return this.f28065a.keySet();
    }

    public FormBody toFormBody() {
        return FormBody.newBuilder().params(this).build();
    }

    public String toString() {
        return toString(false);
    }

    public UrlBody toUrlBody() {
        return UrlBody.newBuilder().params(this).build();
    }

    private Params(Builder builder) {
        this.f28065a = builder.f28066a;
    }

    public String toString(boolean z) {
        StringBuilder sb = new StringBuilder();
        for (String str : keySet()) {
            for (Object obj : get(str)) {
                if (obj instanceof CharSequence) {
                    String strEncode = z ? Uri.encode(obj.toString()) : obj.toString();
                    sb.append("&");
                    sb.append(str);
                    sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    sb.append(strEncode);
                }
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(0);
        }
        return sb.toString();
    }
}
