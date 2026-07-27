package com.mob.commons.a;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0759r;
import com.mob.commons.ab;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class n extends c {
    public n() {
        super(C0759r.b("002Gefch"), 0L, C0759r.b("005Hefchdi7ci"), 3600L, c.a(C0759r.b("002Gefch"), (Long) 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        DH.requester(MobSDK.getContext()).getMwfo().getMwlfo().request(new DH.DHResponder() { // from class: com.mob.commons.a.n.2
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                HashMap<String, Object> map = new HashMap<>();
                HashMap<String, Object> mwfo = dHResponse.getMwfo();
                if (mwfo == null) {
                    return;
                }
                String str = (String) mwfo.get("bsmt");
                String str2 = (String) mwfo.get("ssmt");
                if (!TextUtils.isEmpty(str)) {
                    ArrayList<HashMap<String, Object>> mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        Iterator<HashMap<String, Object>> it = mwlfo.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            HashMap<String, Object> next = it.next();
                            Object obj = next.get(C0759r.b("005Zeidkdkddek"));
                            if (obj != null && String.valueOf(obj).equals(str)) {
                                map.putAll(next);
                                break;
                            }
                        }
                        map.remove(C0759r.b("005:eidkdkddek"));
                        map.remove(C0759r.b("004[dkdkddek"));
                    }
                } else if (TextUtils.isEmpty(str2) || C0759r.b("0142hdcfXd9dgLd^cjef<d)heehehchcbhf").equalsIgnoreCase(str2)) {
                    return;
                }
                map.putAll(mwfo);
                map.put("ssmt", str2);
                map.put("bsmt", str);
                n.this.a("WIMT", map, true);
                TreeMap treeMap = new TreeMap();
                treeMap.put("ssmt", str2);
                treeMap.put("bsmt", str);
                ab.a().a(ab.i, Data.MD5(new JSONObject(treeMap).toString()));
            }
        });
    }

    @Override // com.mob.commons.a.c
    protected void c() {
        com.mob.tools.utils.k.a().a(getClass().getName(), new k.a() { // from class: com.mob.commons.a.n.1
            @Override // com.mob.tools.utils.k.a
            public void a() {
                if (n.this.e()) {
                    n.this.m();
                }
            }
        });
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        m();
    }
}
