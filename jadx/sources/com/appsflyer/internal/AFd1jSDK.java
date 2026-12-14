package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1jSDK {
    private final int getMediationNetwork;

    public AFd1jSDK(int i10) {
        this.getMediationNetwork = i10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    private static String AFAdRevenueData(HttpURLConnection httpURLConnection) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        InputStream errorStream;
        InputStreamReader inputStreamReader = null;
        try {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (Exception e10) {
                errorStream = httpURLConnection.getErrorStream();
                AFLogger.INSTANCE.mo18811e(AFg1cSDK.HTTP_CLIENT, e10.getMessage() != null ? e10.getMessage() : "", e10, false, false, false, false);
            }
            if (errorStream == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            InputStreamReader inputStreamReader2 = new InputStreamReader(errorStream, Charset.defaultCharset());
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                boolean z10 = true;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            inputStreamReader2.close();
                            bufferedReader2.close();
                            return string;
                        }
                        if (!z10) {
                            sb2.append('\n');
                        }
                        sb2.append(line);
                        z10 = false;
                    } catch (Throwable th2) {
                        bufferedReader = bufferedReader2;
                        th = th2;
                        inputStreamReader = inputStreamReader2;
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            throw th;
                        }
                        bufferedReader.close();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        if (inputStreamReader != null) {
            inputStreamReader.close();
        }
        if (bufferedReader != null) {
            throw th;
        }
        bufferedReader.close();
        throw th;
    }

    public final AFe1ySDK<String> getMonetizationNetwork(AFd1cSDK aFd1cSDK) {
        Throwable th;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpURLConnection httpURLConnection = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            byte[] mediationNetwork = aFd1cSDK.getMediationNetwork();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aFd1cSDK.getMediationNetwork);
            sb2.append(":");
            sb2.append(aFd1cSDK.AFAdRevenueData);
            StringBuilder sb3 = new StringBuilder(sb2.toString());
            byte[] mediationNetwork2 = aFd1cSDK.getMediationNetwork();
            if (aFd1cSDK.getRevenue() && mediationNetwork2 != null) {
                String str = aFd1cSDK.getMonetizationNetwork() ? "<encrypted>" : new String(mediationNetwork2, Charset.defaultCharset());
                sb3.append("\n payload: ");
                sb3.append(str);
            }
            for (Map.Entry<String, String> entry : aFd1cSDK.getRevenue.entrySet()) {
                sb3.append("\n ");
                sb3.append(entry.getKey());
                sb3.append(": ");
                sb3.append(entry.getValue());
            }
            StringBuilder sb4 = new StringBuilder("[");
            sb4.append(aFd1cSDK.hashCode());
            sb4.append("] ");
            sb4.append((Object) sb3);
            AFLogger.INSTANCE.m18868d(AFg1cSDK.HTTP_CLIENT, sb4.toString());
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(aFd1cSDK.AFAdRevenueData).openConnection();
            try {
                httpURLConnection2.setRequestMethod(aFd1cSDK.getMediationNetwork);
                if (aFd1cSDK.AFAdRevenueData()) {
                    httpURLConnection2.setUseCaches(false);
                }
                if (!aFd1cSDK.component3()) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
                int i10 = this.getMediationNetwork;
                int i11 = aFd1cSDK.areAllFieldsValid;
                if (i11 != -1) {
                    i10 = i11;
                }
                httpURLConnection2.setConnectTimeout(i10);
                httpURLConnection2.setReadTimeout(i10);
                httpURLConnection2.addRequestProperty("Content-Type", aFd1cSDK.getMonetizationNetwork() ? "application/octet-stream" : "application/json");
                for (Map.Entry<String, String> entry2 : aFd1cSDK.getRevenue.entrySet()) {
                    httpURLConnection2.setRequestProperty(entry2.getKey(), entry2.getValue());
                }
                if (mediationNetwork != null) {
                    httpURLConnection2.setDoOutput(true);
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(mediationNetwork.length);
                    httpURLConnection2.setRequestProperty("Content-Length", sb5.toString());
                    try {
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                        try {
                            bufferedOutputStream2.write(mediationNetwork);
                            bufferedOutputStream2.close();
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedOutputStream = bufferedOutputStream2;
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                boolean z10 = httpURLConnection2.getResponseCode() / 100 == 2;
                String strAFAdRevenueData = aFd1cSDK.getCurrencyIso4217Code() ? AFAdRevenueData(httpURLConnection2) : "";
                AFd1dSDK aFd1dSDK = new AFd1dSDK(System.currentTimeMillis() - jCurrentTimeMillis);
                StringBuilder sb6 = new StringBuilder("response code:");
                sb6.append(httpURLConnection2.getResponseCode());
                sb6.append(" ");
                sb6.append(httpURLConnection2.getResponseMessage());
                sb6.append("\n body:");
                sb6.append(strAFAdRevenueData);
                sb6.append("\n took ");
                sb6.append(aFd1dSDK.AFAdRevenueData);
                sb6.append("ms");
                String string = sb6.toString();
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK = AFg1cSDK.HTTP_CLIENT;
                StringBuilder sb7 = new StringBuilder("[");
                sb7.append(aFd1cSDK.hashCode());
                sb7.append("] ");
                sb7.append(string);
                aFLogger.m18868d(aFg1cSDK, sb7.toString());
                HashMap map = new HashMap(httpURLConnection2.getHeaderFields());
                map.remove(null);
                AFe1ySDK<String> aFe1ySDK = new AFe1ySDK<>(strAFAdRevenueData, httpURLConnection2.getResponseCode(), z10, map, aFd1dSDK);
                httpURLConnection2.disconnect();
                return aFe1ySDK;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = httpURLConnection2;
                try {
                    AFd1dSDK aFd1dSDK2 = new AFd1dSDK(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilder sb8 = new StringBuilder("error: ");
                    sb8.append(th);
                    sb8.append("\n took ");
                    sb8.append(aFd1dSDK2.AFAdRevenueData);
                    sb8.append("ms");
                    String string2 = sb8.toString();
                    AFLogger aFLogger2 = AFLogger.INSTANCE;
                    AFg1cSDK aFg1cSDK2 = AFg1cSDK.HTTP_CLIENT;
                    StringBuilder sb9 = new StringBuilder("[");
                    sb9.append(aFd1cSDK.hashCode());
                    sb9.append("] ");
                    sb9.append(string2);
                    aFLogger2.m18872e(aFg1cSDK2, sb9.toString(), th, false, false, false);
                    throw new HttpException(th, aFd1dSDK2);
                } catch (Throwable th5) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
