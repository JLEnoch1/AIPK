package xyz.adscope.amps.model.config.response;

/* JADX INFO: loaded from: classes6.dex */
public class SimilarStrategyModel {
    private String cacheTime;
    private int isOpen;
    private int isReport;
    private int similarity;

    public String getCacheTime() {
        return this.cacheTime;
    }

    public int getIsOpen() {
        return this.isOpen;
    }

    public int getIsReport() {
        return this.isReport;
    }

    public int getSimilarity() {
        return this.similarity;
    }

    public void setCacheTime(String str) {
        this.cacheTime = str;
    }

    public void setIsOpen(int i) {
        this.isOpen = i;
    }

    public void setIsReport(int i) {
        this.isReport = i;
    }

    public void setSimilarity(int i) {
        this.similarity = i;
    }

    public String toString() {
        return "{\"isOpen\":" + this.isOpen + ", \"cacheTime\":\"" + this.cacheTime + "\", \"similarity\":" + this.similarity + ", \"isReport\":" + this.isReport + "} ";
    }
}
