package com.netease.nimlib.session.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.GetMessageDirectionEnum;
import com.netease.nimlib.sdk.msg.model.GetMessagesDynamicallyParam;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f16642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final SessionTypeEnum f16643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16644c;
    private final long d;
    private final long e;
    private final String f;
    private final int g;

    @Nullable
    private final GetMessageDirectionEnum h;
    private final List<MsgTypeEnum> i;
    private final boolean j;
    private final boolean k;

    public a(@NonNull String str, @NonNull SessionTypeEnum sessionTypeEnum, long j, long j2, long j3, String str2, int i, @Nullable GetMessageDirectionEnum getMessageDirectionEnum, @Nullable List<MsgTypeEnum> list, boolean z, boolean z2) {
        this.f16642a = str;
        this.f16643b = sessionTypeEnum;
        this.f16644c = j;
        this.d = j2;
        this.e = j3;
        this.f = str2;
        this.g = i;
        this.h = getMessageDirectionEnum;
        this.i = list;
        this.j = z;
        this.k = z2;
    }

    @NonNull
    public String a() {
        return this.f16642a;
    }

    @NonNull
    public SessionTypeEnum b() {
        return this.f16643b;
    }

    public long c() {
        return this.f16644c;
    }

    public long d() {
        return this.d;
    }

    public long e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public GetMessageDirectionEnum h() {
        return this.h;
    }

    public List<MsgTypeEnum> i() {
        return this.i;
    }

    public boolean j() {
        return this.j;
    }

    public boolean k() {
        return this.k;
    }

    @NonNull
    public IMMessage l() {
        String strF = f();
        if (w.b((CharSequence) strF)) {
            IMMessageImpl iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid(strF);
            if (iMMessageImplQueryMessageByUuid instanceof IMMessageImpl) {
                return iMMessageImplQueryMessageByUuid;
            }
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) MessageBuilder.createEmptyMessage(a(), b(), h() == GetMessageDirectionEnum.BACKWARD ? c() : d());
        iMMessageImpl.setUuid(f());
        iMMessageImpl.setServerId(e());
        return iMMessageImpl;
    }

    public boolean m() {
        SessionTypeEnum sessionTypeEnum;
        if (w.b((CharSequence) this.f16642a) && ((sessionTypeEnum = this.f16643b) == SessionTypeEnum.P2P || sessionTypeEnum == SessionTypeEnum.Team || sessionTypeEnum == SessionTypeEnum.SUPER_TEAM)) {
            long j = this.f16644c;
            if (j >= 0) {
                long j2 = this.d;
                if (j2 >= 0 && ((j2 == 0 || j2 >= j) && this.g > 0 && (this.e == 0 || w.b((CharSequence) this.f)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public String toString() {
        return "GetMessagesDynamicallyParam{sessionId='" + this.f16642a + "', sessionType=" + this.f16643b + ", fromTime=" + this.f16644c + ", toTime=" + this.d + ", excludeServerId=" + this.e + ", excludeClientId='" + this.f + "', limit=" + this.g + ", direction=" + this.h + ", messageTypes=" + this.i + ", strictMode=" + this.j + ", isV2Mode=" + this.k + '}';
    }

    public a(GetMessagesDynamicallyParam getMessagesDynamicallyParam, boolean z) {
        this(getMessagesDynamicallyParam.getSessionId(), getMessagesDynamicallyParam.getSessionType(), getMessagesDynamicallyParam.getFromTime(), getMessagesDynamicallyParam.getToTime(), getMessagesDynamicallyParam.getAnchorServerId(), getMessagesDynamicallyParam.getAnchorClientId(), getMessagesDynamicallyParam.getLimit(), getMessagesDynamicallyParam.getDirection(), getMessagesDynamicallyParam.getMessageTypes(), getMessagesDynamicallyParam.isStrictMode(), z);
    }
}
