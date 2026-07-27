package com.netease.nimflutter;

import com.netease.nimlib.sdk.msg.model.CollectInfo;
import defpackage.ce0;
import defpackage.lr4;
import defpackage.p83;
import defpackage.pn1;
import java.util.Map;
import kotlin.Result;

/* JADX INFO: loaded from: classes4.dex */
public final class NimCollectInfo implements CollectInfo {
    public static final Companion Companion = new Companion(null);
    private final long createTime;
    private final String data;
    private final String ext;
    private final long id;
    private final int type;
    private final String uniqueId;
    private final long updateTime;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }

        public final NimCollectInfo fromMap(Map<String, ?> map) {
            Object objM788constructorimpl;
            if (map == null) {
                return null;
            }
            try {
                Result.a aVar = Result.Companion;
                Object obj = map.get("id");
                pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue = ((Number) obj).longValue();
                Object obj2 = map.get("type");
                pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue = ((Number) obj2).intValue();
                Object obj3 = map.get("data");
                pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj3;
                String str2 = (String) map.get("ext");
                String str3 = (String) map.get("uniqueId");
                Object obj4 = map.get("createTime");
                pn1.d(obj4, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue2 = ((Number) obj4).longValue();
                Object obj5 = map.get("updateTime");
                pn1.d(obj5, "null cannot be cast to non-null type kotlin.Number");
                objM788constructorimpl = Result.m788constructorimpl(new NimCollectInfo(jLongValue, iIntValue, str, str2, str3, jLongValue2, ((Number) obj5).longValue()));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
            }
            return (NimCollectInfo) (Result.m794isFailureimpl(objM788constructorimpl) ? null : objM788constructorimpl);
        }
    }

    public NimCollectInfo(long j, int i, String str, String str2, String str3, long j2, long j3) {
        pn1.f(str, "data");
        this.id = j;
        this.type = i;
        this.data = str;
        this.ext = str2;
        this.uniqueId = str3;
        this.createTime = j2;
        this.updateTime = j3;
    }

    private final long component1() {
        return this.id;
    }

    private final int component2() {
        return this.type;
    }

    private final String component3() {
        return this.data;
    }

    private final String component4() {
        return this.ext;
    }

    private final String component5() {
        return this.uniqueId;
    }

    private final long component6() {
        return this.createTime;
    }

    private final long component7() {
        return this.updateTime;
    }

    public final NimCollectInfo copy(long j, int i, String str, String str2, String str3, long j2, long j3) {
        pn1.f(str, "data");
        return new NimCollectInfo(j, i, str, str2, str3, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NimCollectInfo)) {
            return false;
        }
        NimCollectInfo nimCollectInfo = (NimCollectInfo) obj;
        return this.id == nimCollectInfo.id && this.type == nimCollectInfo.type && pn1.a(this.data, nimCollectInfo.data) && pn1.a(this.ext, nimCollectInfo.ext) && pn1.a(this.uniqueId, nimCollectInfo.uniqueId) && this.createTime == nimCollectInfo.createTime && this.updateTime == nimCollectInfo.updateTime;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public long getCreateTime() {
        return this.createTime;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public String getData() {
        return this.data;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public String getExt() {
        return this.ext;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public long getId() {
        return this.id;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public int getType() {
        return this.type;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public String getUniqueId() {
        return this.uniqueId;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfo
    public long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int iA = ((((lr4.a(this.id) * 31) + this.type) * 31) + this.data.hashCode()) * 31;
        String str = this.ext;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.uniqueId;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + lr4.a(this.createTime)) * 31) + lr4.a(this.updateTime);
    }

    public String toString() {
        return "NimCollectInfo(id=" + this.id + ", type=" + this.type + ", data=" + this.data + ", ext=" + this.ext + ", uniqueId=" + this.uniqueId + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ')';
    }

    public /* synthetic */ NimCollectInfo(long j, int i, String str, String str2, String str3, long j2, long j3, int i2, ce0 ce0Var) {
        this(j, i, str, str2, str3, (i2 & 32) != 0 ? 0L : j2, (i2 & 64) != 0 ? 0L : j3);
    }
}
