package xyz.adscope.amps.model;

import java.util.List;
import java.util.Map;
import xyz.adscope.amps.init.AMPSInitAdapterConfig;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSAdapterModel {
    private String accountId;
    private int adCount;
    private AMPSInitAdapterConfig ampsInitAdapterConfig;
    private String appId;
    private String biddingType;
    private int ecpm;
    private int expressViewHeight;
    private int expressViewWidth;
    private String extra;
    private int floorEcpm;
    private int isSendBidData;
    private Map<String, Object> localCustomParameter;
    private String orientation;
    private Map<String, String> parameter;
    private String publicKey;
    private String seatId;
    private String serverUrl;
    private String spaceId;
    private List<Integer> templateTypes;
    private int timeOut;
    private String userId;
    private int videoAutoPlay;
    private long videoMaxTime;
    private int videoSound = 0;
    private String zoomOut;

    public String getAccountId() {
        return this.accountId;
    }

    public int getAdCount() {
        return this.adCount;
    }

    public AMPSInitAdapterConfig getAmpsInitAdapterConfig() {
        return this.ampsInitAdapterConfig;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getBiddingType() {
        return this.biddingType;
    }

    public int getEcpm() {
        return this.ecpm;
    }

    public int getExpressViewHeight() {
        return this.expressViewHeight;
    }

    public int getExpressViewWidth() {
        return this.expressViewWidth;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getFloorEcpm() {
        return this.floorEcpm;
    }

    public int getIsSendBidData() {
        return this.isSendBidData;
    }

    public Map<String, Object> getLocalCustomParameter() {
        return this.localCustomParameter;
    }

    public String getOrientation() {
        return this.orientation;
    }

    public Map<String, String> getParameter() {
        return this.parameter;
    }

    public String getPublicKey() {
        return this.publicKey;
    }

    public String getSeatId() {
        return this.seatId;
    }

    public String getServerUrl() {
        return this.serverUrl;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public List<Integer> getTemplateTypes() {
        return this.templateTypes;
    }

    public int getTimeOut() {
        return this.timeOut;
    }

    public String getUserId() {
        return this.userId;
    }

    public int getVideoAutoPlay() {
        return this.videoAutoPlay;
    }

    public long getVideoMaxTime() {
        return this.videoMaxTime;
    }

    public int getVideoSound() {
        return this.videoSound;
    }

    public String getZoomOut() {
        return this.zoomOut;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAdCount(int i) {
        this.adCount = i;
    }

    public void setAmpsInitAdapterConfig(AMPSInitAdapterConfig aMPSInitAdapterConfig) {
        this.ampsInitAdapterConfig = aMPSInitAdapterConfig;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setBiddingType(String str) {
        this.biddingType = str;
    }

    public void setEcpm(int i) {
        this.ecpm = i;
    }

    public void setExpressViewHeight(int i) {
        this.expressViewHeight = i;
    }

    public void setExpressViewWidth(int i) {
        this.expressViewWidth = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setFloorEcpm(int i) {
        this.floorEcpm = i;
    }

    public void setIsSendBidData(int i) {
        this.isSendBidData = i;
    }

    public void setLocalCustomParameter(Map<String, Object> map) {
        this.localCustomParameter = map;
    }

    public void setOrientation(String str) {
        this.orientation = str;
    }

    public void setParameter(Map<String, String> map) {
        this.parameter = map;
    }

    public void setPublicKey(String str) {
        this.publicKey = str;
    }

    public void setSeatId(String str) {
        this.seatId = str;
    }

    public void setServerUrl(String str) {
        this.serverUrl = str;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }

    public void setTemplateTypes(List<Integer> list) {
        this.templateTypes = list;
    }

    public void setTimeOut(int i) {
        this.timeOut = i;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setVideoAutoPlay(int i) {
        this.videoAutoPlay = i;
    }

    public void setVideoMaxTime(long j) {
        this.videoMaxTime = j;
    }

    public void setVideoSound(int i) {
        this.videoSound = i;
    }

    public void setZoomOut(String str) {
        this.zoomOut = str;
    }
}
