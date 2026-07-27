package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.qchat.enums.QChatSearchServerTypeEnum;
import com.netease.nimlib.sdk.qchat.enums.QChatServerSearchSortEnum;
import com.netease.nimlib.sdk.qchat.param.QChatSearchServerByPageParam;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSearchServerByPageParam {
    private final boolean asc;
    private String cursor;

    @Nullable
    private Long endTime;

    @NonNull
    private final String keyword;

    @Nullable
    private Integer limit;

    @NonNull
    private final QChatSearchServerTypeEnum searchType;

    @Nullable
    private List<Integer> serverTypes;
    private QChatServerSearchSortEnum sort;

    @Nullable
    private Long startTime;

    public QChatSearchServerByPageParam(@NonNull String str, boolean z, @NonNull QChatSearchServerTypeEnum qChatSearchServerTypeEnum) {
        this(str, z, qChatSearchServerTypeEnum, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isValid$0(Integer num) {
        return Boolean.valueOf(num == null || num.intValue() <= 0);
    }

    public String getCursor() {
        return this.cursor;
    }

    @Nullable
    public Long getEndTime() {
        return this.endTime;
    }

    public String getKeyword() {
        return this.keyword;
    }

    @Nullable
    public Integer getLimit() {
        return this.limit;
    }

    public QChatSearchServerTypeEnum getSearchType() {
        return this.searchType;
    }

    @Nullable
    public List<Integer> getServerTypes() {
        return this.serverTypes;
    }

    public QChatServerSearchSortEnum getSort() {
        return this.sort;
    }

    @Nullable
    public Long getStartTime() {
        return this.startTime;
    }

    public boolean isAsc() {
        return this.asc;
    }

    public boolean isValid() {
        QChatSearchServerTypeEnum qChatSearchServerTypeEnum;
        if (w.a((CharSequence) this.keyword) || (qChatSearchServerTypeEnum = this.searchType) == null || qChatSearchServerTypeEnum == QChatSearchServerTypeEnum.undefined) {
            return false;
        }
        Long l = this.startTime;
        if (l != null && l.longValue() < 0) {
            return false;
        }
        Long l2 = this.endTime;
        if (l2 != null && l2.longValue() < 0) {
            return false;
        }
        Integer num = this.limit;
        return ((num != null && num.intValue() < 0) || f.b((Collection) this.serverTypes) || f.b(this.serverTypes, new f.b() { // from class: w23
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return QChatSearchServerByPageParam.lambda$isValid$0((Integer) obj);
            }
        })) ? false : true;
    }

    public void setCursor(String str) {
        this.cursor = str;
    }

    public void setEndTime(@Nullable Long l) {
        this.endTime = l;
    }

    public void setLimit(@Nullable Integer num) {
        this.limit = num;
    }

    public void setServerTypes(@Nullable List<Integer> list) {
        this.serverTypes = list;
    }

    public void setSort(QChatServerSearchSortEnum qChatServerSearchSortEnum) {
        this.sort = qChatServerSearchSortEnum;
    }

    public void setStartTime(@Nullable Long l) {
        this.startTime = l;
    }

    public String toString() {
        return "QChatSearchServerByPageParam{keyword='" + this.keyword + "', asc=" + this.asc + ", searchType=" + this.searchType + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", limit=" + this.limit + ", serverTypes=" + this.serverTypes + ", sort=" + this.sort + ", cursor='" + this.cursor + "'}";
    }

    public QChatSearchServerByPageParam(@NonNull String str, boolean z, @NonNull QChatSearchServerTypeEnum qChatSearchServerTypeEnum, @Nullable Long l, @Nullable Long l2, @Nullable Integer num, @Nullable List<Integer> list) {
        this.keyword = str;
        this.asc = z;
        this.searchType = qChatSearchServerTypeEnum;
        this.startTime = l;
        this.endTime = l2;
        this.limit = num;
        this.serverTypes = list;
    }

    public QChatSearchServerByPageParam(@NonNull String str, boolean z, @NonNull QChatSearchServerTypeEnum qChatSearchServerTypeEnum, @Nullable Long l, @Nullable Long l2, @Nullable Integer num, @Nullable List<Integer> list, @Nullable String str2) {
        this.keyword = str;
        this.asc = z;
        this.searchType = qChatSearchServerTypeEnum;
        this.startTime = l;
        this.endTime = l2;
        this.limit = num;
        this.serverTypes = list;
        this.cursor = str2;
    }

    public QChatSearchServerByPageParam(@NonNull String str, boolean z, @NonNull QChatSearchServerTypeEnum qChatSearchServerTypeEnum, @Nullable Long l, @Nullable Long l2, @Nullable Integer num, @Nullable List<Integer> list, QChatServerSearchSortEnum qChatServerSearchSortEnum, @Nullable String str2) {
        this.keyword = str;
        this.asc = z;
        this.searchType = qChatSearchServerTypeEnum;
        this.startTime = l;
        this.endTime = l2;
        this.limit = num;
        this.serverTypes = list;
        this.sort = qChatServerSearchSortEnum;
        this.cursor = str2;
    }
}
