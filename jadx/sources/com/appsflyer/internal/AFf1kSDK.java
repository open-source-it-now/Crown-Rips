package com.appsflyer.internal;

import android.content.Context;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.AndroidCharacter;
import android.util.Base64;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.messaging.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1kSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int component2 = 0;
    private static int toString = 1;
    private final AFc1fSDK AFAdRevenueData;
    private volatile String component1;
    private volatile String getCurrencyIso4217Code;
    Map<String, Object> getMediationNetwork;
    private long getRevenue;
    private static char[] component3 = {28704, 28722, 28716, 28702, 28712, 28711, 28721, 28708, 28725};
    private static char areAllFieldsValid = 17880;
    private boolean getMonetizationNetwork = false;
    private volatile boolean component4 = false;

    public AFf1kSDK(AFc1fSDK aFc1fSDK) {
        this.AFAdRevenueData = aFc1fSDK;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX INFO: renamed from: a */
    private static void m18862a(byte b10, String str, int i10, Object[] objArr) {
        int i11;
        int i12 = $11 + 97;
        $10 = i12 % 128;
        Object charArray = str;
        if (i12 % 2 != 0) {
            int i13 = 77 / 0;
            charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFk1oSDK aFk1oSDK = new AFk1oSDK();
        char[] cArr2 = component3;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                cArr3[i14] = (char) (((long) cArr2[i14]) ^ 3069006688033654235L);
                i14++;
                $10 = ($11 + 41) % 128;
            }
            cArr2 = cArr3;
        }
        char c10 = (char) (3069006688033654235L ^ ((long) areAllFieldsValid));
        char[] cArr4 = new char[i10];
        if (i10 % 2 != 0) {
            i11 = i10 - 1;
            cArr4[i11] = (char) (cArr[i11] - b10);
        } else {
            i11 = i10;
        }
        if (i11 > 1) {
            $10 = ($11 + 5) % 128;
            aFk1oSDK.AFAdRevenueData = 0;
            while (true) {
                int i15 = aFk1oSDK.AFAdRevenueData;
                if (i15 >= i11) {
                    break;
                }
                char c11 = cArr[i15];
                aFk1oSDK.getCurrencyIso4217Code = c11;
                char c12 = cArr[i15 + 1];
                aFk1oSDK.getRevenue = c12;
                if (c11 == c12) {
                    cArr4[i15] = (char) (c11 - b10);
                    cArr4[i15 + 1] = (char) (c12 - b10);
                    $11 = ($10 + 15) % 128;
                } else {
                    int i16 = c11 / c10;
                    aFk1oSDK.getMonetizationNetwork = i16;
                    int i17 = c11 % c10;
                    aFk1oSDK.component3 = i17;
                    int i18 = c12 / c10;
                    aFk1oSDK.getMediationNetwork = i18;
                    int i19 = c12 % c10;
                    aFk1oSDK.component1 = i19;
                    if (i17 == i19) {
                        int i20 = ((i16 + c10) - 1) % c10;
                        aFk1oSDK.getMonetizationNetwork = i20;
                        int i21 = ((i18 + c10) - 1) % c10;
                        aFk1oSDK.getMediationNetwork = i21;
                        cArr4[i15] = cArr2[(i20 * c10) + i17];
                        cArr4[i15 + 1] = cArr2[(i21 * c10) + i19];
                    } else if (i16 == i18) {
                        int i22 = ((i17 + c10) - 1) % c10;
                        aFk1oSDK.component3 = i22;
                        int i23 = ((i19 + c10) - 1) % c10;
                        aFk1oSDK.component1 = i23;
                        cArr4[i15] = cArr2[(i16 * c10) + i22];
                        cArr4[i15 + 1] = cArr2[(i18 * c10) + i23];
                    } else {
                        cArr4[i15] = cArr2[(i16 * c10) + i19];
                        cArr4[i15 + 1] = cArr2[(i18 * c10) + i17];
                    }
                }
                aFk1oSDK.AFAdRevenueData = i15 + 2;
            }
        }
        int i24 = 0;
        while (i24 < i10) {
            int i25 = $10 + 15;
            $11 = i25 % 128;
            if (i25 % 2 == 0) {
                cArr4[i24] = (char) (cArr4[i24] ^ 23386);
                i24 += 116;
            } else {
                cArr4[i24] = (char) (cArr4[i24] ^ 13722);
                i24++;
            }
        }
        objArr[0] = new String(cArr4);
    }

    private long component2() {
        int i10 = component2;
        long j10 = this.getRevenue;
        int i11 = i10 + 69;
        toString = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 56 / 0;
        }
        return j10;
    }

    private boolean component3() {
        int i10 = toString;
        component2 = (i10 + 119) % 128;
        Map<String, Object> map = this.getMediationNetwork;
        if (map == null) {
            return false;
        }
        component2 = (i10 + 83) % 128;
        if (map.isEmpty()) {
            return false;
        }
        toString = (component2 + 37) % 128;
        return true;
    }

    private static AFf1jSDK component4() {
        AFf1jSDK aFf1jSDK = new AFf1jSDK();
        int i10 = toString + 43;
        component2 = i10 % 128;
        if (i10 % 2 == 0) {
            return aFf1jSDK;
        }
        throw null;
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFf1kSDK aFf1kSDK = (AFf1kSDK) objArr[0];
        int i10 = component2 + 115;
        toString = i10 % 128;
        int i11 = i10 % 2;
        String str = aFf1kSDK.component1;
        if (i11 == 0) {
            throw null;
        }
        toString = (component2 + 113) % 128;
        return str;
    }

    public static /* synthetic */ Object getMonetizationNetwork(Object[] objArr, int i10, int i11, int i12) {
        int i13 = ~i12;
        int i14 = (i10 * 522) + (i11 * (-520)) + (((~(i13 | i11)) | i10) * (-1042)) + ((i11 | i12) * 521);
        int i15 = ~i10;
        int i16 = i14 + (((~(i10 | i13 | i11)) | (~(i12 | i15)) | (~((~i11) | i15))) * 521);
        if (i16 == 1) {
            return getCurrencyIso4217Code(objArr);
        }
        if (i16 != 2) {
            return i16 != 3 ? getMediationNetwork(objArr) : getMonetizationNetwork(objArr);
        }
        AFf1kSDK aFf1kSDK = (AFf1kSDK) objArr[0];
        String str = (String) objArr[1];
        toString = (component2 + 35) % 128;
        aFf1kSDK.component1 = str;
        component2 = (toString + 3) % 128;
        return null;
    }

    public final Map<String, Object> AFAdRevenueData(Map<String, Object> map) {
        AFc1hSDK aFc1hSDK = new AFc1hSDK(map, this.AFAdRevenueData.getCurrencyIso4217Code);
        int i10 = toString + 115;
        component2 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 33 / 0;
        }
        return aFc1hSDK;
    }

    final void areAllFieldsValid() {
        int i10 = component2 + 17;
        toString = i10 % 128;
        this.getMediationNetwork.put("ttr", Long.valueOf(i10 % 2 == 0 ? System.currentTimeMillis() & this.getRevenue : System.currentTimeMillis() - this.getRevenue));
        this.getMediationNetwork.put("lvl_timestamp", Long.valueOf(component2()));
    }

    public final Map<String, Object> getMediationNetwork(Map<String, Object> map) {
        try {
            try {
                Object[] objArr = {map, this.AFAdRevenueData.getCurrencyIso4217Code};
                Map map2 = AFa1kSDK.f17046i;
                Object declaredConstructor = map2.get(1656961623);
                if (declaredConstructor == null) {
                    declaredConstructor = ((Class) AFa1kSDK.getMediationNetwork((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), AndroidCharacter.getMirror('0') - 11, 123 - (Process.myTid() >> 22))).getDeclaredConstructor(Map.class, Context.class);
                    map2.put(1656961623, declaredConstructor);
                }
                Map<String, Object> map3 = (Map) ((Constructor) declaredConstructor).newInstance(objArr);
                component2 = (toString + 69) % 128;
                return map3;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } catch (Throwable th2) {
            AFLogger.INSTANCE.m18872e(AFg1cSDK.ANTI_FRAUD, "AFCksmV3: reflection init failed", th2, false, false, true);
            return new HashMap();
        }
    }

    public final void getRevenue(String str) {
        component2 = (toString + 93) % 128;
        this.getCurrencyIso4217Code = str;
        toString = (component2 + 5) % 128;
    }

    public final Map<String, Object> getCurrencyIso4217Code() {
        HashMap map = new HashMap();
        if (component3()) {
            component2 = (toString + 53) % 128;
            map.put("lvl", this.getMediationNetwork);
            component2 = (toString + 59) % 128;
            return map;
        }
        if (this.getMonetizationNetwork) {
            this.getMediationNetwork = new HashMap();
            areAllFieldsValid();
            this.getMediationNetwork.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "pending LVL response");
            map.put("lvl", this.getMediationNetwork);
        }
        return map;
    }

    public final void AFAdRevenueData(AFc1kSDK aFc1kSDK) {
        this.getRevenue = System.currentTimeMillis();
        this.getMonetizationNetwork = component4().getMediationNetwork(getMonetizationNetwork(aFc1kSDK), this.AFAdRevenueData.getCurrencyIso4217Code, new AFf1jSDK.AFa1ySDK() { // from class: com.appsflyer.internal.AFf1kSDK.3
            @Override // com.appsflyer.internal.AFf1jSDK.AFa1ySDK
            public final void getMonetizationNetwork(String str, Exception exc) {
                AFf1kSDK.this.getMediationNetwork = new ConcurrentHashMap();
                String message = exc.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                AFf1kSDK.this.areAllFieldsValid();
                AFf1kSDK.this.getMediationNetwork.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, message);
                AFLogger.afErrorLog(str, exc, true, true, false);
            }

            @Override // com.appsflyer.internal.AFf1jSDK.AFa1ySDK
            public final void getRevenue(String str, String str2) {
                AFf1kSDK.this.getMediationNetwork = new ConcurrentHashMap();
                AFf1kSDK.this.getMediationNetwork.put("signedData", str);
                AFf1kSDK.this.getMediationNetwork.put("signature", str2);
                AFf1kSDK.this.areAllFieldsValid();
                AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
            }
        });
        component2 = (toString + 53) % 128;
    }

    public final boolean getRevenue() {
        toString = (component2 + 7) % 128;
        boolean z10 = this.component4;
        toString = (component2 + 111) % 128;
        return z10;
    }

    public final void getRevenue(boolean z10) {
        toString = (component2 + 87) % 128;
        this.component4 = z10;
        int i10 = component2 + 109;
        toString = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    public final String getMonetizationNetwork() {
        int i10 = component2 + 3;
        toString = i10 % 128;
        int i11 = i10 % 2;
        String str = this.getCurrencyIso4217Code;
        if (i11 == 0) {
            int i12 = 56 / 0;
        }
        return str;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) throws Throwable {
        try {
            new AFb1sSDK((AFh1sSDK) objArr[0], (byte[]) objArr[1]).afInfoLog();
            component2 = (toString + 97) % 128;
            return null;
        } catch (Exception e10) {
            AFLogger.INSTANCE.m18872e(AFg1cSDK.SECURITY, "native: reflection init failed", e10, false, false, true);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    public final boolean getMediationNetwork() {
        int i10;
        int i11 = toString + 101;
        component2 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 51 / 0;
            if (this.getMonetizationNetwork) {
                if (!component3()) {
                    i10 = component2 + 103;
                    toString = i10 % 128;
                    if (i10 % 2 != 0) {
                        return true;
                    }
                    throw null;
                }
            }
        } else if (this.getMonetizationNetwork) {
            if (!component3()) {
                i10 = component2 + 103;
                toString = i10 % 128;
                if (i10 % 2 != 0) {
                    return true;
                }
                throw null;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032 A[PHI: r2
  0x0032: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v10 java.lang.String) binds: [B:8:0x0030, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    public final String getRevenue(AFc1jSDK aFc1jSDK) {
        String revenue;
        Context context;
        String str;
        int i10;
        int i11 = toString + 73;
        component2 = i11 % 128;
        if (i11 % 2 != 0) {
            boolean z10 = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI, true);
            revenue = aFc1jSDK.getRevenue("imeiCached", (String) null);
            if (z10) {
                if (AFk1zSDK.getMediationNetwork(this.component1)) {
                    context = this.AFAdRevenueData.getCurrencyIso4217Code;
                    if (context == null && getMediationNetwork(context)) {
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                            str = (String) telephonyManager.getClass().getMethod("getDeviceId", null).invoke(telephonyManager, null);
                            if (str == null) {
                                if (revenue != null) {
                                    AFLogger.afDebugLog("use cached IMEI: ".concat(String.valueOf(revenue)));
                                } else {
                                    revenue = null;
                                }
                                str = revenue;
                            }
                        } catch (InvocationTargetException e10) {
                            if (revenue != null) {
                                AFLogger.afDebugLog("use cached IMEI: ".concat(revenue));
                            } else {
                                revenue = null;
                            }
                            StringBuilder sb2 = new StringBuilder("WARNING: Can't collect IMEI because of missing permissions: ");
                            sb2.append(e10.getMessage());
                            AFLogger.afErrorLog(sb2.toString(), e10);
                        } catch (Exception e11) {
                            if (revenue != null) {
                                AFLogger.afDebugLog("use cached IMEI: ".concat(revenue));
                            } else {
                                revenue = null;
                            }
                            StringBuilder sb3 = new StringBuilder("WARNING: Can't collect IMEI: other reason: ");
                            sb3.append(e11.getMessage());
                            AFLogger.afErrorLog(sb3.toString(), e11);
                        }
                    } else {
                        str = null;
                    }
                }
            }
            if (!AFk1zSDK.getMediationNetwork(str)) {
                i10 = toString + 125;
                component2 = i10 % 128;
                if (i10 % 2 == 0) {
                    aFc1jSDK.getMediationNetwork("imeiCached", str);
                    return str;
                }
                aFc1jSDK.getMediationNetwork("imeiCached", str);
                throw null;
            }
            AFLogger.afInfoLog("IMEI was not collected.");
            return null;
        }
        boolean z11 = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI, false);
        revenue = aFc1jSDK.getRevenue("imeiCached", (String) null);
        if (z11) {
            if (AFk1zSDK.getMediationNetwork(this.component1)) {
                context = this.AFAdRevenueData.getCurrencyIso4217Code;
                if (context == null) {
                    str = null;
                } else {
                    str = null;
                }
            }
        }
        if (!AFk1zSDK.getMediationNetwork(str)) {
            i10 = toString + 125;
            component2 = i10 % 128;
            if (i10 % 2 == 0) {
                aFc1jSDK.getMediationNetwork("imeiCached", str);
                return str;
            }
            aFc1jSDK.getMediationNetwork("imeiCached", str);
            throw null;
        }
        AFLogger.afInfoLog("IMEI was not collected.");
        return null;
        if (this.component1 != null) {
            toString = (component2 + 109) % 128;
            str = this.component1;
        } else {
            str = null;
        }
        if (!AFk1zSDK.getMediationNetwork(str)) {
            i10 = toString + 125;
            component2 = i10 % 128;
            if (i10 % 2 == 0) {
                aFc1jSDK.getMediationNetwork("imeiCached", str);
                return str;
            }
            aFc1jSDK.getMediationNetwork("imeiCached", str);
            throw null;
        }
        AFLogger.afInfoLog("IMEI was not collected.");
        return null;
    }

    private static boolean getMediationNetwork(Context context) {
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            toString = (component2 + 77) % 128;
            if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                AFa1tSDK.getMediationNetwork();
                return !AFa1tSDK.getRevenue(context);
            }
        }
        toString = (component2 + 75) % 128;
        return true;
    }

    public final String AFAdRevenueData() {
        return (String) getMonetizationNetwork(new Object[]{this}, -211782084, 211782085, System.identityHashCode(this));
    }

    private long getMonetizationNetwork(AFc1kSDK aFc1kSDK) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AFb1iSDK.getCurrencyIso4217Code(aFc1kSDK.getCurrencyIso4217Code));
        sb2.append(component2());
        long jAFAdRevenueData = AFj1jSDK.AFAdRevenueData(AFj1jSDK.AFAdRevenueData(sb2.toString()));
        int i10 = component2 + 119;
        toString = i10 % 128;
        if (i10 % 2 != 0) {
            return jAFAdRevenueData;
        }
        throw null;
    }

    public final void getCurrencyIso4217Code(String str) {
        getMonetizationNetwork(new Object[]{this, str}, 1176564115, -1176564113, System.identityHashCode(this));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ba  */
    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        String str;
        AFh1sSDK aFh1sSDK = (AFh1sSDK) objArr[0];
        AFc1kSDK aFc1kSDK = (AFc1kSDK) objArr[1];
        if (!AFk1zSDK.getMediationNetwork(aFc1kSDK.AFAdRevenueData)) {
            str = aFc1kSDK.AFAdRevenueData;
            component2 = (toString + 67) % 128;
        } else {
            String monetizationNetwork = aFc1kSDK.getMonetizationNetwork("com.appsflyer.security.uuid");
            if (AFk1zSDK.getMediationNetwork(monetizationNetwork)) {
                component2 = (toString + 39) % 128;
                str = null;
            } else {
                String strSubstring = monetizationNetwork.substring(0, 8);
                aFc1kSDK.AFAdRevenueData = strSubstring;
                str = strSubstring;
            }
        }
        if (str != null) {
            component2 = (toString + 97) % 128;
            if (str.isEmpty()) {
                component2 = (toString + 43) % 128;
            } else {
                try {
                    Map<String, Object> map = aFh1sSDK.AFAdRevenueData;
                    Object[] objArr2 = new Object[1];
                    m18862a((byte) (104 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), "\u0002\u0003\u0005\u0006\u0005\u0001\u0001\u0004\u0006\u0002\u0000\b", '<' - AndroidCharacter.getMirror('0'), objArr2);
                    long j10 = Long.parseLong(String.valueOf(map.get(((String) objArr2[0]).intern())));
                    char[] charArray = str.toCharArray();
                    int i10 = ((int) (j10 % 94)) + 33;
                    for (int i11 = 0; i11 < charArray.length; i11++) {
                        charArray[i11] = (char) (charArray[i11] ^ i10);
                    }
                    aFh1sSDK.getRevenue.put("af-sdk-sbid", Base64.encodeToString(new String(charArray).getBytes(Charset.defaultCharset()), 2));
                    return Boolean.TRUE;
                } catch (Exception e10) {
                    AFLogger.INSTANCE.m18869e(AFg1cSDK.GENERAL, "Exception occurred while generating sbid ", e10);
                }
            }
        } else {
            component2 = (toString + 43) % 128;
        }
        return Boolean.FALSE;
    }

    public static void getMonetizationNetwork(AFh1sSDK aFh1sSDK, byte[] bArr) {
        getMonetizationNetwork(new Object[]{aFh1sSDK, bArr}, -254860318, 254860321, (int) System.currentTimeMillis());
    }

    public static boolean getRevenue(AFh1sSDK aFh1sSDK, AFc1kSDK aFc1kSDK) {
        return ((Boolean) getMonetizationNetwork(new Object[]{aFh1sSDK, aFc1kSDK}, 2120438480, -2120438480, (int) System.currentTimeMillis())).booleanValue();
    }
}
