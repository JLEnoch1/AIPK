package com.cntrust.securecore.utils;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;
import com.bouncycastle.util.a;
import com.cntrust.securecore.bean.HttpCode;
import com.cntrust.securecore.bean.Message;
import com.cntrust.securecore.bean.PKI_DATA;
import com.cntrust.securecore.bean.ServerInfo;
import com.cntrust.securecore.bean.returnData;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ko4;
import defpackage.sb1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;
import java.util.regex.Pattern;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public class ApplicationAndContainerUtils {
    private static final String INSTALLATION = "INSTALLATION";
    private static final String INSTALLATIONNEW = "INSTALLATIONNEW";
    private static String sID;
    private static String sIDNew;
    public int MY_PERMISSIONS_REQUEST_READ_CONTACTS = 999;
    public sb1 gson = new sb1();

    public static synchronized String getIDFromReadInstallationFile(Context context) {
        if (sIDNew == null) {
            File file = new File(context.getFilesDir(), INSTALLATIONNEW);
            try {
                if (!file.exists()) {
                    return null;
                }
                sIDNew = readInstallationFile(file);
            } catch (Exception unused) {
                return null;
            }
        }
        return sIDNew;
    }

    public static synchronized String id(Context context) {
        if (sID == null) {
            File file = new File(context.getFilesDir(), INSTALLATION);
            try {
                if (!file.exists()) {
                    writeInstallationFile(file);
                }
                sID = readInstallationFile(file);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return sID;
    }

    public static synchronized String idFromReadInstallationFile(Context context, String str) {
        if (sIDNew == null) {
            File file = new File(context.getFilesDir(), INSTALLATIONNEW);
            try {
                if (!file.exists()) {
                    writeInstallationFile(file, str);
                }
                sIDNew = readInstallationFile(file);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return sIDNew;
    }

    private static String readInstallationFile(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        byte[] bArr = new byte[(int) randomAccessFile.length()];
        randomAccessFile.readFully(bArr);
        randomAccessFile.close();
        return new String(bArr);
    }

    private static void writeInstallationFile(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(UUID.randomUUID().toString().getBytes());
        fileOutputStream.close();
    }

    public boolean AuthPIN(ServerInfo serverInfo, String str, String str2, String str3) {
        String localPIN = getLocalPIN(str3);
        String strHashDataWithnotPubKey = HashDataWithnotPubKey(str2);
        String strSubstring = strHashDataWithnotPubKey.substring(0, strHashDataWithnotPubKey.length() / 2);
        String strSubstring2 = strHashDataWithnotPubKey.substring(strHashDataWithnotPubKey.length() / 2);
        if (!strSubstring.equals(localPIN)) {
            return false;
        }
        Message message = new Message();
        message.getContent().setPIN_ID(str);
        message.getContent().setPIN(strSubstring2);
        message.getHeader().setVersion(HttpCode.getVersion());
        message.getHeader().setAuth_Code(HttpCode.getAuth_Code());
        message.getHeader().setApp_id(HttpCode.getApp_id());
        message.getHeader().setBuss_id(AgooConstants.ACK_BODY_NULL);
        return ((returnData) this.gson.i(sendMessageToServerInfo(serverInfo, message), returnData.class)).getMessage_header().getErrorCode().equals("0");
    }

    public String HashData(String str, String str2) {
        SM2 sm2Instance = SM2.Instance();
        PKI_DATA pki_data = new PKI_DATA(str2.getBytes());
        PKI_DATA pki_data2 = new PKI_DATA("1234567812345678");
        PKI_DATA pki_data3 = new PKI_DATA();
        sm2Instance.sm3Digest.SM32hash(pki_data, new PKI_DATA(HextoString.string2bytes(str)), pki_data2, pki_data3);
        return HextoString.bytes2string(pki_data3.getValue());
    }

    public String HashDataWithnotPubKey(String str) {
        SM2 sm2Instance = SM2.Instance();
        PKI_DATA pki_data = new PKI_DATA(str.getBytes());
        PKI_DATA pki_data2 = new PKI_DATA("1234567812345678");
        PKI_DATA pki_data3 = new PKI_DATA();
        sm2Instance.sm3Digest.SM32hash(pki_data, new PKI_DATA(), pki_data2, pki_data3);
        return HextoString.bytes2string(pki_data3.getValue());
    }

    public int[] RetryCount(String str) {
        int[] iArr = new int[2];
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(str, "pinid")));
            bufferedReader.readLine();
            bufferedReader.readLine();
            String line = bufferedReader.readLine();
            PHlog.d("错误次数:" + line);
            String line2 = bufferedReader.readLine();
            PHlog.d("剩余重试次数:" + line2);
            try {
                iArr[0] = Integer.parseInt(line);
            } catch (Exception unused) {
                bufferedReader.close();
                iArr[0] = 0;
            }
            try {
                iArr[1] = Integer.parseInt(line2);
            } catch (Exception unused2) {
                bufferedReader.close();
                iArr[1] = 6;
            }
            bufferedReader.close();
            return iArr;
        } catch (FileNotFoundException unused3) {
            iArr[0] = 0;
            iArr[1] = 6;
            return iArr;
        } catch (IOException unused4) {
            iArr[0] = 0;
            iArr[1] = 6;
            return iArr;
        }
    }

    public String getImie(Context context) {
        String string;
        ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE");
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (getIDFromReadInstallationFile(context) != null) {
            return getIDFromReadInstallationFile(context);
        }
        try {
            string = telephonyManager.getDeviceId() != null ? telephonyManager.getDeviceId() : Build.SERIAL;
        } catch (Exception unused) {
            string = Settings.System.getString(context.getContentResolver(), "android_id");
        }
        if (string == null || string.equals("")) {
            string = id(context);
        }
        if (string != null && !string.equals("")) {
            idFromReadInstallationFile(context, string);
        }
        return string;
    }

    public String getLocalPIN(String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(str, "pinid")));
            bufferedReader.readLine();
            String line = bufferedReader.readLine();
            bufferedReader.close();
            return line;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String getPIN_ID(String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(str, "pinid")));
            String line = bufferedReader.readLine();
            bufferedReader.close();
            return line;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String getServerPIN(String str) {
        String strHashDataWithnotPubKey = HashDataWithnotPubKey(str);
        return strHashDataWithnotPubKey.substring(strHashDataWithnotPubKey.length() / 2);
    }

    public boolean parseApplicationName(String str) {
        return Pattern.compile("[a-zA-Z0-9_\\.\\-\\u4e00-\\u9fa5]{1,64}").matcher(str).matches();
    }

    public boolean parseContainerName(String str) {
        return Pattern.compile("[a-zA-Z0-9_\\.\\-\\u4e00-\\u9fa5]{1,64}").matcher(str).matches();
    }

    public boolean parsePINFarmat(String str) {
        return Pattern.compile("[0-9a-zA-Z]{1,32}").matcher(str).matches();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0121 A[Catch: IOException -> 0x011d, TryCatch #8 {IOException -> 0x011d, blocks: (B:38:0x0119, B:42:0x0121, B:44:0x0126), top: B:66:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0126 A[Catch: IOException -> 0x011d, TRY_LEAVE, TryCatch #8 {IOException -> 0x011d, blocks: (B:38:0x0119, B:42:0x0121, B:44:0x0126), top: B:66:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013b A[Catch: IOException -> 0x0137, TryCatch #0 {IOException -> 0x0137, blocks: (B:52:0x0133, B:56:0x013b, B:58:0x0140), top: B:62:0x0133 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140 A[Catch: IOException -> 0x0137, TRY_LEAVE, TryCatch #0 {IOException -> 0x0137, blocks: (B:52:0x0133, B:56:0x013b, B:58:0x0140), top: B:62:0x0133 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String sendMessageToServerInfo(ServerInfo serverInfo, Message message) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        Throwable th;
        HttpURLConnection httpURLConnection3;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Exception e;
        PrintWriter printWriter;
        String str = HttpCode.getHttp() + serverInfo.getIP() + Constants.COLON_SEPARATOR + String.valueOf(serverInfo.getPort()) + HttpCode.getHttpURL();
        PHlog.d("ILocalContainerimp", a.a("sendMessageToServerInfo: ：", str));
        sb1 sb1Var = new sb1();
        StringBuilder sbA = ko4.a("JsonString=");
        sbA.append(sb1Var.r(message));
        String string = sbA.toString();
        PHlog.d("ILocalContainerimp", a.a("message: ：", string));
        String str2 = "";
        PrintWriter printWriter2 = null;
        try {
            URL url = new URL(str);
            if ("https".equalsIgnoreCase(url.getProtocol())) {
                SslUtils.ignoreSsl();
            }
            httpURLConnection3 = (HttpURLConnection) url.openConnection();
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
        try {
            httpURLConnection3.setRequestProperty("accept", "*/*");
            httpURLConnection3.setRequestProperty("connection", "close");
            httpURLConnection3.setDoOutput(true);
            httpURLConnection3.setDoInput(true);
            httpURLConnection3.setConnectTimeout(60000);
            httpURLConnection3.setReadTimeout(60000);
            httpURLConnection3.setChunkedStreamingMode(0);
            PrintWriter printWriter3 = new PrintWriter(httpURLConnection3.getOutputStream());
            try {
                printWriter3.print(string);
                printWriter3.flush();
                bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection3.getInputStream(), "utf-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            str2 = str2 + line;
                        } else {
                            try {
                                break;
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                    } catch (Exception e4) {
                        printWriter = printWriter3;
                        bufferedReader2 = bufferedReader;
                        e = e4;
                        printWriter2 = printWriter;
                        try {
                            e.printStackTrace();
                            if (printWriter2 != null) {
                                try {
                                    printWriter2.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedReader = bufferedReader2;
                            if (printWriter2 != null) {
                                try {
                                    printWriter2.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                    throw th;
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        printWriter2 = printWriter3;
                        if (printWriter2 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (httpURLConnection3 != null) {
                        }
                        throw th;
                    }
                }
                printWriter3.close();
                bufferedReader.close();
                httpURLConnection3.disconnect();
            } catch (Exception e7) {
                e = e7;
                printWriter = printWriter3;
                bufferedReader2 = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedReader2 = null;
                printWriter2 = printWriter3;
                bufferedReader = bufferedReader2;
                if (printWriter2 != null) {
                }
                if (bufferedReader != null) {
                }
                if (httpURLConnection3 != null) {
                }
                throw th;
            }
        } catch (Exception e8) {
            httpURLConnection2 = httpURLConnection3;
            e = e8;
            bufferedReader2 = null;
            HttpURLConnection httpURLConnection4 = httpURLConnection2;
            e = e;
            httpURLConnection3 = httpURLConnection4;
            e.printStackTrace();
            if (printWriter2 != null) {
            }
            if (bufferedReader2 != null) {
            }
            if (httpURLConnection3 != null) {
            }
            return str2;
        } catch (Throwable th6) {
            httpURLConnection = httpURLConnection3;
            th = th6;
            th = th;
            httpURLConnection3 = httpURLConnection;
            bufferedReader = null;
            if (printWriter2 != null) {
            }
            if (bufferedReader != null) {
            }
            if (httpURLConnection3 != null) {
            }
            throw th;
        }
        return str2;
    }

    public String storePIN(String str, String str2, int i, int i2) {
        File file = new File(str, "pinid");
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String line = bufferedReader.readLine();
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(line);
            fileWriter.write("\n");
            fileWriter.write(str2);
            fileWriter.write("\n");
            fileWriter.write("" + i);
            fileWriter.write("\n");
            fileWriter.write("" + i2);
            fileWriter.flush();
            fileWriter.close();
            bufferedReader.close();
            return "0";
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String storePIN_ID(String str, String str2, String str3, int i, int i2) {
        File file = new File(str2, "pinid");
        if (file.exists()) {
            return "alreadyexist";
        }
        try {
            file.createNewFile();
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(str);
            fileWriter.write("\n");
            fileWriter.write(str3);
            fileWriter.write("\n");
            fileWriter.write("" + i);
            fileWriter.write("\n");
            fileWriter.write("" + i2);
            fileWriter.flush();
            fileWriter.close();
            return "0";
        } catch (IOException e) {
            e.printStackTrace();
            return "0";
        }
    }

    public String storeretryCount(String str, int i, int i2) {
        File file = new File(str, "pinid");
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String line = bufferedReader.readLine();
            String line2 = bufferedReader.readLine();
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(line);
            fileWriter.write("\n");
            fileWriter.write(line2);
            fileWriter.write("\n");
            fileWriter.write("" + i);
            fileWriter.write("\n");
            fileWriter.write("" + i2);
            fileWriter.flush();
            fileWriter.close();
            bufferedReader.close();
            return "0";
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static void writeInstallationFile(File file, String str) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(str.getBytes());
        fileOutputStream.close();
    }
}
