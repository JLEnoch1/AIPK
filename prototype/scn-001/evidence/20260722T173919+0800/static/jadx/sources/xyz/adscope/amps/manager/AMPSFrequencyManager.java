package xyz.adscope.amps.manager;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.amps.model.config.response.FrequencyModel;
import xyz.adscope.amps.model.frequency.AMPSFrequencyEventModel;
import xyz.adscope.amps.tool.persistent.db.AMPSDataBaseManager;
import xyz.adscope.amps.tool.util.AMPSDateUtil;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSFrequencyManager {
    static final String KEY_TABLE_NAME = "amps_frequency_event_table";
    private static AMPSFrequencyManager instance;
    private AMPSDataBaseManager mAmpsDataBaseManager;
    private static Map<String, List<AMPSFrequencyEventModel>> mMediationFrequencyData = new HashMap();
    private static Map<String, List<AMPSFrequencyEventModel>> mAdSourceFrequencyData = new HashMap();
    private static Comparator<AMPSFrequencyEventModel> mComparator = new Comparator<AMPSFrequencyEventModel>() { // from class: xyz.adscope.amps.manager.AMPSFrequencyManager.1
        @Override // java.util.Comparator
        public int compare(AMPSFrequencyEventModel aMPSFrequencyEventModel, AMPSFrequencyEventModel aMPSFrequencyEventModel2) {
            return aMPSFrequencyEventModel2.getEventTime().compareTo(aMPSFrequencyEventModel.getEventTime());
        }
    };

    public static synchronized AMPSFrequencyManager getInstance() {
        if (instance == null) {
            synchronized (AMPSFrequencyManager.class) {
                instance = new AMPSFrequencyManager();
            }
        }
        return instance;
    }

    private void putAdsourceFrequencyData(AMPSFrequencyEventModel aMPSFrequencyEventModel) {
        if (aMPSFrequencyEventModel == null) {
            return;
        }
        try {
            String adSourceSpaceId = aMPSFrequencyEventModel.getAdSourceSpaceId();
            if (TextUtils.isEmpty(adSourceSpaceId)) {
                return;
            }
            List<AMPSFrequencyEventModel> arrayList = mAdSourceFrequencyData.containsKey(adSourceSpaceId) ? mAdSourceFrequencyData.get(adSourceSpaceId) : null;
            if (arrayList == null || arrayList.size() == 0) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(aMPSFrequencyEventModel);
            Collections.sort(arrayList, mComparator);
            mAdSourceFrequencyData.put(adSourceSpaceId, arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void putMediationFrequencyData(AMPSFrequencyEventModel aMPSFrequencyEventModel) {
        if (aMPSFrequencyEventModel == null) {
            return;
        }
        try {
            String mediationSpaceId = aMPSFrequencyEventModel.getMediationSpaceId();
            if (TextUtils.isEmpty(mediationSpaceId)) {
                return;
            }
            List<AMPSFrequencyEventModel> arrayList = mMediationFrequencyData.containsKey(mediationSpaceId) ? mMediationFrequencyData.get(mediationSpaceId) : null;
            if (arrayList == null || arrayList.size() == 0) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(aMPSFrequencyEventModel);
            Collections.sort(arrayList, mComparator);
            mMediationFrequencyData.put(mediationSpaceId, arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initFrequencyData(String str) {
        try {
            if (this.mAmpsDataBaseManager == null) {
                this.mAmpsDataBaseManager = new AMPSDataBaseManager(AMPSSDKManager.getInstance().getContext());
            }
            this.mAmpsDataBaseManager.setTableNameAndModel("amps_frequency_event_table_" + str, AMPSFrequencyEventModel.class);
            if (mMediationFrequencyData.containsKey(str)) {
                return;
            }
            System.currentTimeMillis();
            if (this.mAmpsDataBaseManager == null) {
                return;
            }
            AMPSFrequencyEventModel aMPSFrequencyEventModel = new AMPSFrequencyEventModel();
            aMPSFrequencyEventModel.setEventTime(String.valueOf(AMPSDateUtil.getTimeMillisBeforeDay(2)));
            this.mAmpsDataBaseManager.deleteOutTime(aMPSFrequencyEventModel);
            AMPSFrequencyEventModel aMPSFrequencyEventModel2 = new AMPSFrequencyEventModel();
            aMPSFrequencyEventModel2.setMediationSpaceId(str);
            putFrequencyData(str, this.mAmpsDataBaseManager.query(aMPSFrequencyEventModel2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isPassAdSourceFrequencyLimit(String str, FrequencyModel frequencyModel) {
        List<AMPSFrequencyEventModel> list;
        try {
            if (!TextUtils.isEmpty(str) && frequencyModel != null) {
                long time = frequencyModel.getTime();
                String event = frequencyModel.getEvent();
                if (time != 0 && !TextUtils.isEmpty(event) && mAdSourceFrequencyData.containsKey(str) && (list = mAdSourceFrequencyData.get(str)) != null && list.size() != 0) {
                    int count = frequencyModel.getCount();
                    String strValueOf = String.valueOf(System.currentTimeMillis() - time);
                    int i = 0;
                    for (AMPSFrequencyEventModel aMPSFrequencyEventModel : list) {
                        if (aMPSFrequencyEventModel != null && !TextUtils.isEmpty(aMPSFrequencyEventModel.getEventCode()) && !TextUtils.isEmpty(aMPSFrequencyEventModel.getEventTime())) {
                            String eventCode = aMPSFrequencyEventModel.getEventCode();
                            String eventTime = aMPSFrequencyEventModel.getEventTime();
                            if (event.equalsIgnoreCase(eventCode)) {
                                if (eventTime.compareTo(strValueOf) > 0) {
                                    i++;
                                }
                                LogUtil.d(AMPSConstants.AMPS_LOG_TAG, "filter isPassAdSourceFrequencyLimit tempFrequencyCount:" + i + ";eventCode:" + event + ";spaceId:" + str + ";eventTime:" + eventTime + ";compareTo:" + eventTime.compareTo(strValueOf));
                                if (i >= count) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public boolean isPassMediationFrequencyLimit(String str, FrequencyModel frequencyModel) {
        List<AMPSFrequencyEventModel> list;
        try {
            if (!TextUtils.isEmpty(str) && frequencyModel != null) {
                long time = frequencyModel.getTime();
                String event = frequencyModel.getEvent();
                if (time != 0 && !TextUtils.isEmpty(event) && mMediationFrequencyData.containsKey(str) && (list = mMediationFrequencyData.get(str)) != null && list.size() != 0) {
                    String strValueOf = String.valueOf(System.currentTimeMillis() - time);
                    int count = frequencyModel.getCount();
                    int i = 0;
                    for (AMPSFrequencyEventModel aMPSFrequencyEventModel : list) {
                        if (aMPSFrequencyEventModel != null && !TextUtils.isEmpty(aMPSFrequencyEventModel.getEventCode()) && !TextUtils.isEmpty(aMPSFrequencyEventModel.getEventTime())) {
                            String eventCode = aMPSFrequencyEventModel.getEventCode();
                            String eventTime = aMPSFrequencyEventModel.getEventTime();
                            if (event.equalsIgnoreCase(eventCode) && (!AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST.equalsIgnoreCase(eventCode) || TextUtils.isEmpty(aMPSFrequencyEventModel.getAdSourceSpaceId()))) {
                                if (event.equalsIgnoreCase(eventCode) && eventTime.compareTo(strValueOf) > 0) {
                                    i++;
                                }
                                if (i >= count) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public void putFrequencyData(AMPSFrequencyEventModel aMPSFrequencyEventModel) {
        if (aMPSFrequencyEventModel == null) {
            return;
        }
        try {
            putMediationFrequencyData(aMPSFrequencyEventModel);
            putAdsourceFrequencyData(aMPSFrequencyEventModel);
            AMPSDataBaseManager aMPSDataBaseManager = this.mAmpsDataBaseManager;
            if (aMPSDataBaseManager != null) {
                aMPSDataBaseManager.insert(aMPSFrequencyEventModel);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void putFrequencyData(String str, List<AMPSFrequencyEventModel> list) {
        if (list != null) {
            try {
                if (list.size() == 0) {
                    return;
                }
                for (AMPSFrequencyEventModel aMPSFrequencyEventModel : list) {
                    putMediationFrequencyData(aMPSFrequencyEventModel);
                    putAdsourceFrequencyData(aMPSFrequencyEventModel);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
