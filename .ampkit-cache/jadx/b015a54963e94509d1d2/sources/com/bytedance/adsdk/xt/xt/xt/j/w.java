package com.bytedance.adsdk.xt.xt.xt.j;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class w extends i {
    private static final ThreadLocal<StringBuilder> r = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.xt.xt.xt.j.w.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public w() {
        super(com.bytedance.adsdk.xt.xt.r.cw.PLUS);
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public Object j(Map<String, JSONObject> map) {
        Object objJ;
        Object objJ2 = this.j.j(map);
        if (objJ2 == null || (objJ = this.xt.j(map)) == null) {
            return null;
        }
        if (!(objJ2 instanceof String) && !(objJ instanceof String)) {
            return com.bytedance.adsdk.xt.xt.up.j.tl.j((Number) objJ2, (Number) objJ);
        }
        StringBuilder sb = r.get();
        sb.append(objJ2);
        sb.append(objJ);
        String string = sb.toString();
        sb.setLength(0);
        return string;
    }
}
