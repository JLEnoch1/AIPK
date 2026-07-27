package anet.channel.strategy;

import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.util.ALog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1719c;
        public final int d;
        public final int e;
        public final int f;
        public final String g;
        public final String h;

        public a(JSONObject jSONObject) {
            this.f1717a = jSONObject.optInt("port");
            this.f1718b = jSONObject.optString("protocol");
            this.f1719c = jSONObject.optInt("cto");
            this.d = jSONObject.optInt("rto");
            this.e = jSONObject.optInt("retry");
            this.f = jSONObject.optInt("heartbeat");
            this.g = jSONObject.optString("rtt", "");
            this.h = jSONObject.optString("publickey");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1722c;
        public final String d;
        public final String e;
        public final String[] f;
        public final String[] g;
        public final a[] h;
        public final e[] i;
        public final boolean j;
        public final boolean k;
        public final int l;

        public b(JSONObject jSONObject) {
            this.f1720a = jSONObject.optString(Constants.KEY_HOST);
            this.f1721b = jSONObject.optInt(RemoteMessageConst.TTL);
            this.f1722c = jSONObject.optString("safeAisles");
            this.d = jSONObject.optString("cname", null);
            this.e = jSONObject.optString("unit", null);
            this.j = jSONObject.optInt("clear") == 1;
            this.k = jSONObject.optBoolean("effectNow");
            this.l = jSONObject.optInt("version");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f = new String[length];
                for (int i = 0; i < length; i++) {
                    this.f[i] = jSONArrayOptJSONArray.optString(i);
                }
            } else {
                this.f = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sips");
            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                this.g = null;
            } else {
                int length2 = jSONArrayOptJSONArray2.length();
                this.g = new String[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    this.g[i2] = jSONArrayOptJSONArray2.optString(i2);
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("aisles");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                this.h = new a[length3];
                for (int i3 = 0; i3 < length3; i3++) {
                    this.h[i3] = new a(jSONArrayOptJSONArray3.optJSONObject(i3));
                }
            } else {
                this.h = null;
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() <= 0) {
                this.i = null;
                return;
            }
            int length4 = jSONArrayOptJSONArray4.length();
            this.i = new e[length4];
            for (int i4 = 0; i4 < length4; i4++) {
                this.i[i4] = new e(jSONArrayOptJSONArray4.optJSONObject(i4));
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e[] f1724b;

        public c(JSONObject jSONObject) {
            this.f1723a = jSONObject.optString(Constants.KEY_HOST);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray == null) {
                this.f1724b = null;
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            this.f1724b = new e[length];
            for (int i = 0; i < length; i++) {
                this.f1724b[i] = new e(jSONArrayOptJSONArray.optJSONObject(i));
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b[] f1726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c[] f1727c;
        public final String d;
        public final String e;
        public final int f;
        public final int g;
        public final int h;

        public d(JSONObject jSONObject) {
            this.f1725a = jSONObject.optString("ip");
            this.d = jSONObject.optString("uid", null);
            this.e = jSONObject.optString("utdid", null);
            this.f = jSONObject.optInt(DispatchConstants.CONFIG_VERSION);
            this.g = jSONObject.optInt("fcl");
            this.h = jSONObject.optInt("fct");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(BaseMonitor.COUNT_POINT_DNS);
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f1726b = new b[length];
                for (int i = 0; i < length; i++) {
                    this.f1726b[i] = new b(jSONArrayOptJSONArray.optJSONObject(i));
                }
            } else {
                this.f1726b = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("hrTask");
            if (jSONArrayOptJSONArray2 == null) {
                this.f1727c = null;
                return;
            }
            int length2 = jSONArrayOptJSONArray2.length();
            this.f1727c = new c[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                this.f1727c[i2] = new c(jSONArrayOptJSONArray2.optJSONObject(i2));
            }
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f1729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1730c;

        public e(JSONObject jSONObject) {
            this.f1728a = jSONObject.optString("ip");
            this.f1730c = jSONObject.optString(FileAttachment.KEY_PATH);
            this.f1729b = new a(jSONObject);
        }
    }

    public static d a(JSONObject jSONObject) {
        try {
            return new d(jSONObject);
        } catch (Exception e2) {
            ALog.e("StrategyResultParser", "Parse HttpDns response failed.", null, e2, "JSON Content", jSONObject.toString());
            return null;
        }
    }
}
