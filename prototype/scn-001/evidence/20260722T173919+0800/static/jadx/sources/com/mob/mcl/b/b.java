package com.mob.mcl.b;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, Object> f13571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13572b;

    public b(HashMap<String, Object> map) {
        this.f13571a = map;
        this.f13572b = false;
    }

    private byte[] f() {
        HashMap<String, Object> map = this.f13571a;
        return ((map == null || !map.containsKey(AgooConstants.MESSAGE_BODY)) ? "{}" : (String) this.f13571a.get(AgooConstants.MESSAGE_BODY)).getBytes();
    }

    public HashMap<String, Object> a() {
        return this.f13571a;
    }

    public int b() throws IOException {
        HashMap<String, Object> map = this.f13571a;
        if (map != null) {
            return ((Integer) map.get("code")).intValue();
        }
        return -1;
    }

    public InputStream c() throws IOException {
        return new ByteArrayInputStream(f());
    }

    public InputStream d() throws IOException {
        return new ByteArrayInputStream(f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, List<String>> e() throws IOException {
        HashMap map;
        HashMap map2 = new HashMap();
        a(map2, "apc", String.valueOf(this.f13572b));
        HashMap<String, Object> map3 = this.f13571a;
        if (map3 != null && map3.containsKey("headers") && (map = (HashMap) this.f13571a.get("headers")) != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() instanceof String) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) entry.getValue());
                    map2.put(entry.getKey(), arrayList);
                } else if (entry.getValue() instanceof List) {
                    map2.put(entry.getKey(), (List) entry.getValue());
                }
            }
        }
        return map2;
    }

    private void a(HashMap<String, List<String>> map, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        map.put(str, arrayList);
    }

    public b(HashMap<String, Object> map, boolean z) {
        this.f13571a = map;
        this.f13572b = z;
    }
}
