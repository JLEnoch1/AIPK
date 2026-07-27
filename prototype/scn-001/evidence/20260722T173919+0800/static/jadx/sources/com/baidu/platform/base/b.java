package com.baidu.platform.base;

import com.baidu.mapapi.search.core.SearchResult;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected SearchType f5725a;

    public abstract SearchResult a(String str);

    public abstract void a(SearchResult searchResult, Object obj);

    public void a(SearchType searchType) {
        this.f5725a = searchType;
    }

    public SearchType a() {
        return this.f5725a;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0066 A[Catch: JSONException -> 0x0072, TryCatch #0 {JSONException -> 0x0072, blocks: (B:4:0x0003, B:7:0x000b, B:9:0x0012, B:30:0x0044, B:31:0x0047, B:33:0x004f, B:32:0x004a, B:34:0x0052, B:35:0x0057, B:36:0x005c, B:37:0x0061, B:38:0x0066, B:10:0x0019, B:42:0x006d), top: B:47:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean a(java.lang.String r3, com.baidu.mapapi.search.core.SearchResult r4, boolean r5) {
        /*
            r2 = this;
            r0 = 1
            if (r3 == 0) goto L6d
            int r1 = r3.length()     // Catch: org.json.JSONException -> L72
            if (r1 > 0) goto Lb
            goto L6d
        Lb:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L72
            r1.<init>(r3)     // Catch: org.json.JSONException -> L72
            if (r5 == 0) goto L19
            java.lang.String r3 = "status"
            int r3 = r1.optInt(r3)     // Catch: org.json.JSONException -> L72
            goto L1f
        L19:
            java.lang.String r3 = "status_sp"
            int r3 = r1.optInt(r3)     // Catch: org.json.JSONException -> L72
        L1f:
            if (r3 == 0) goto L6b
            r5 = 2
            if (r3 == r5) goto L66
            r5 = 200(0xc8, float:2.8E-43)
            if (r3 == r5) goto L61
            r5 = 230(0xe6, float:3.22E-43)
            if (r3 == r5) goto L61
            r5 = 10
            if (r3 == r5) goto L5c
            r5 = 11
            if (r3 == r5) goto L5c
            r5 = 40
            if (r3 == r5) goto L57
            r5 = 41
            if (r3 == r5) goto L52
            r5 = 44
            if (r3 == r5) goto L52
            r5 = 45
            if (r3 == r5) goto L66
            switch(r3) {
                case 104: goto L4a;
                case 105: goto L4a;
                case 106: goto L4a;
                case 107: goto L4a;
                case 108: goto L4a;
                default: goto L47;
            }     // Catch: org.json.JSONException -> L72
        L47:
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.RESULT_NOT_FOUND     // Catch: org.json.JSONException -> L72
            goto L4f
        L4a:
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.PERMISSION_UNFINISHED     // Catch: org.json.JSONException -> L72
            r4.error = r3     // Catch: org.json.JSONException -> L72
            goto L6a
        L4f:
            r4.error = r3     // Catch: org.json.JSONException -> L72
            goto L6a
        L52:
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.NO_DATA_FOR_LATLNG     // Catch: org.json.JSONException -> L72
            r4.error = r3     // Catch: org.json.JSONException -> L72
            goto L6a
        L57:
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.INVALID_DISTRICT_ID     // Catch: org.json.JSONException -> L72
            r4.error = r3     // Catch: org.json.JSONException -> L72
            goto L6a
        L5c:
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.PARAMER_ERROR     // Catch: org.json.JSONException -> L72
            r4.error = r3     // Catch: org.json.JSONException -> L72
            goto L6a
        L61:
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.KEY_ERROR     // Catch: org.json.JSONException -> L72
            r4.error = r3     // Catch: org.json.JSONException -> L72
            goto L6a
        L66:
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.NO_ADVANCED_PERMISSION     // Catch: org.json.JSONException -> L72
            r4.error = r3     // Catch: org.json.JSONException -> L72
        L6a:
            return r0
        L6b:
            r3 = 0
            return r3
        L6d:
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR     // Catch: org.json.JSONException -> L72
            r4.error = r3     // Catch: org.json.JSONException -> L72
            return r0
        L72:
            r3 = move-exception
            r3.printStackTrace()
            com.baidu.mapapi.search.core.SearchResult$ERRORNO r3 = com.baidu.mapapi.search.core.SearchResult.ERRORNO.RESULT_NOT_FOUND
            r4.error = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.base.b.a(java.lang.String, com.baidu.mapapi.search.core.SearchResult, boolean):boolean");
    }
}
