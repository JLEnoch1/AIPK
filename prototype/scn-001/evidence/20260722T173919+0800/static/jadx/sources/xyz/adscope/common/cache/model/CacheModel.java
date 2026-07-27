package xyz.adscope.common.cache.model;

/* JADX INFO: loaded from: classes6.dex */
public class CacheModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f27941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f27942c;
    private int d;

    public int getCanDelete() {
        return this.d;
    }

    public String getFileName() {
        return this.f27940a;
    }

    public long getFileSize() {
        return this.f27941b;
    }

    public long getLastUsedTime() {
        return this.f27942c;
    }

    public void setCanDelete(int i) {
        this.d = i;
    }

    public void setFileName(String str) {
        this.f27940a = str;
    }

    public void setFileSize(long j) {
        this.f27941b = j;
    }

    public void setLastUsedTime(long j) {
        this.f27942c = j;
    }
}
