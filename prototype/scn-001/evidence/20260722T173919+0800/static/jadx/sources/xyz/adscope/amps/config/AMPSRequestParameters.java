package xyz.adscope.amps.config;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSRequestParameters {
    private int adCount;
    private Map<String, Object> customExtraParameters;
    private String extraData;
    private int height;
    private String jsonObject;
    private String loadType;
    private String spaceId;
    private int timeOut;
    private String userId;
    private int width;

    public static class Builder {
        private Map<String, Object> customExtraParameters;
        private String extraData;
        private int height;
        private String spaceId;
        private String userId;
        private int width;
        private int timeOut = 5000;
        private int adCount = 1;

        public AMPSRequestParameters build() {
            AMPSRequestParameters aMPSRequestParameters = new AMPSRequestParameters();
            aMPSRequestParameters.setSpaceId(this.spaceId);
            aMPSRequestParameters.setWidth(this.width);
            aMPSRequestParameters.setHeight(this.height);
            aMPSRequestParameters.setUserId(this.userId);
            aMPSRequestParameters.setExtraData(this.extraData);
            aMPSRequestParameters.setTimeOut(this.timeOut);
            aMPSRequestParameters.setAdCount(this.adCount);
            aMPSRequestParameters.setCustomExtraParameters(this.customExtraParameters);
            return aMPSRequestParameters;
        }

        public Builder setAdCount(int i) {
            this.adCount = i;
            return this;
        }

        public Builder setCustomExtraParameters(Map<String, Object> map) {
            this.customExtraParameters = map;
            return this;
        }

        public Builder setExtraData(String str) {
            this.extraData = str;
            return this;
        }

        public Builder setHeight(int i) {
            this.height = i;
            return this;
        }

        public Builder setSpaceId(String str) {
            this.spaceId = str;
            return this;
        }

        public Builder setTimeOut(int i) {
            this.timeOut = i;
            return this;
        }

        public Builder setUserId(String str) {
            this.userId = str;
            return this;
        }

        public Builder setWidth(int i) {
            this.width = i;
            return this;
        }
    }

    public int getAdCount() {
        return this.adCount;
    }

    public Map<String, Object> getCustomExtraParameters() {
        return this.customExtraParameters;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public int getHeight() {
        return this.height;
    }

    public String getJsonObject() {
        return this.jsonObject;
    }

    public String getLoadType() {
        return this.loadType;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public int getTimeOut() {
        return this.timeOut;
    }

    public String getUserId() {
        return this.userId;
    }

    public int getWidth() {
        return this.width;
    }

    public void setAdCount(int i) {
        this.adCount = i;
    }

    public void setCustomExtraParameters(Map<String, Object> map) {
        this.customExtraParameters = map;
    }

    public void setExtraData(String str) {
        this.extraData = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setJsonObject(String str) {
        this.jsonObject = str;
    }

    public void setLoadType(String str) {
        this.loadType = str;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }

    public void setTimeOut(int i) {
        this.timeOut = i;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }
}
