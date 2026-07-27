package com.netease.nimlib.sdk.v2.team.option;

import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamJoinActionStatus;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamJoinActionType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMTeamJoinActionInfoQueryOption {
    private Integer limit;
    private Long offset;
    private List<V2NIMTeamJoinActionStatus> status;
    private List<V2NIMTeamJoinActionType> types;

    public int getLimit() {
        Integer num = this.limit;
        if (num == null) {
            return 50;
        }
        return num.intValue();
    }

    public long getOffset() {
        Long l = this.offset;
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public List<V2NIMTeamJoinActionStatus> getStatus() {
        return this.status;
    }

    public List<V2NIMTeamJoinActionType> getTypes() {
        return this.types;
    }

    public boolean isValid() {
        Integer num = this.limit;
        return num == null || num.intValue() > 0;
    }

    public void setLimit(int i) {
        this.limit = Integer.valueOf(i);
    }

    public void setOffset(long j) {
        this.offset = Long.valueOf(j);
    }

    public void setStatus(List<V2NIMTeamJoinActionStatus> list) {
        this.status = list;
    }

    public void setTypes(List<V2NIMTeamJoinActionType> list) {
        this.types = list;
    }
}
