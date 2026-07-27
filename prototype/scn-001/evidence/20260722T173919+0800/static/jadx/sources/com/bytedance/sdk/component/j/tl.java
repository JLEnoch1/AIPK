package com.bytedance.sdk.component.j;

import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class tl {
    private vl j;

    private tl(vl vlVar) {
        this.j = vlVar;
    }

    static tl j(vl vlVar) {
        return new tl(vlVar);
    }

    <T> T j(String str, Type type) throws JSONException {
        j(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) new JSONObject(str) : (T) this.j.j(str, type);
    }

    <T> String j(T t) {
        String string;
        if (t == null) {
            return "{}";
        }
        if (!(t instanceof JSONObject) && !(t instanceof JSONArray)) {
            string = this.j.j(t);
        } else {
            string = t.toString();
        }
        j(string);
        return string;
    }

    private static void j(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        g.j(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
