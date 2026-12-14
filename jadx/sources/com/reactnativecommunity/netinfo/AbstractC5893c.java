package com.reactnativecommunity.netinfo;

import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Locale;
import p460l6.EnumC8192a;
import p460l6.EnumC8193b;

/* JADX INFO: renamed from: com.reactnativecommunity.netinfo.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5893c {

    /* JADX INFO: renamed from: a */
    private final ConnectivityManager f22564a;

    /* JADX INFO: renamed from: b */
    private final WifiManager f22565b;

    /* JADX INFO: renamed from: c */
    private final TelephonyManager f22566c;

    /* JADX INFO: renamed from: d */
    private final ReactApplicationContext f22567d;

    /* JADX INFO: renamed from: e */
    public boolean f22568e = false;

    /* JADX INFO: renamed from: f */
    private EnumC8193b f22569f = EnumC8193b.UNKNOWN;

    /* JADX INFO: renamed from: g */
    private EnumC8192a f22570g = null;

    /* JADX INFO: renamed from: h */
    private boolean f22571h = false;

    /* JADX INFO: renamed from: i */
    private Boolean f22572i;

    AbstractC5893c(ReactApplicationContext reactApplicationContext) {
        this.f22567d = reactApplicationContext;
        this.f22564a = (ConnectivityManager) reactApplicationContext.getSystemService("connectivity");
        this.f22565b = (WifiManager) reactApplicationContext.getApplicationContext().getSystemService("wifi");
        this.f22566c = (TelephonyManager) reactApplicationContext.getSystemService("phone");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: b */
    private WritableMap m25183b(String str) {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        WritableMap writableMapCreateMap = Arguments.createMap();
        str.getClass();
        switch (str) {
            case "ethernet":
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                writableMapCreateMap.putString("ipAddress", inetAddressNextElement.getHostAddress());
                                writableMapCreateMap.putString("subnet", m25184f(inetAddressNextElement));
                                return writableMapCreateMap;
                            }
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return writableMapCreateMap;
            case "cellular":
                EnumC8192a enumC8192a = this.f22570g;
                if (enumC8192a != null) {
                    writableMapCreateMap.putString("cellularGeneration", enumC8192a.f31111a);
                }
                String networkOperatorName = this.f22566c.getNetworkOperatorName();
                if (networkOperatorName != null) {
                    writableMapCreateMap.putString("carrier", networkOperatorName);
                    return writableMapCreateMap;
                }
                return writableMapCreateMap;
            case "wifi":
                if (AbstractC5897g.m25202b(m25188e()) && (wifiManager = this.f22565b) != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                    try {
                        String ssid = connectionInfo.getSSID();
                        if (ssid != null && !ssid.contains("<unknown ssid>")) {
                            writableMapCreateMap.putString("ssid", ssid.replace("\"", ""));
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        String bssid = connectionInfo.getBSSID();
                        if (bssid != null) {
                            writableMapCreateMap.putString("bssid", bssid);
                        }
                        break;
                    } catch (Exception unused2) {
                    }
                    try {
                        writableMapCreateMap.putInt("strength", WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 100));
                        break;
                    } catch (Exception unused3) {
                    }
                    try {
                        writableMapCreateMap.putInt("frequency", connectionInfo.getFrequency());
                        break;
                    } catch (Exception unused4) {
                    }
                    try {
                        byte[] byteArray = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        AbstractC5897g.m25203c(byteArray);
                        writableMapCreateMap.putString("ipAddress", InetAddress.getByAddress(byteArray).getHostAddress());
                        break;
                    } catch (Exception unused5) {
                    }
                    try {
                        byte[] byteArray2 = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        AbstractC5897g.m25203c(byteArray2);
                        writableMapCreateMap.putString("subnet", m25184f(InetAddress.getByAddress(byteArray2)));
                        break;
                    } catch (Exception unused6) {
                    }
                    try {
                        writableMapCreateMap.putInt("linkSpeed", connectionInfo.getLinkSpeed());
                        break;
                    } catch (Exception unused7) {
                    }
                    try {
                        writableMapCreateMap.putInt("rxLinkSpeed", connectionInfo.getRxLinkSpeedMbps());
                        break;
                    } catch (Exception unused8) {
                    }
                    try {
                        writableMapCreateMap.putInt("txLinkSpeed", connectionInfo.getTxLinkSpeedMbps());
                        break;
                    } catch (Exception unused9) {
                    }
                }
                return writableMapCreateMap;
            default:
                return writableMapCreateMap;
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m25184f(InetAddress inetAddress) {
        short networkPrefixLength;
        for (InterfaceAddress interfaceAddress : NetworkInterface.getByInetAddress(inetAddress).getInterfaceAddresses()) {
            if (interfaceAddress.getAddress().getAddress().length == 4) {
                networkPrefixLength = interfaceAddress.getNetworkPrefixLength();
                int i10 = (-1) << (32 - networkPrefixLength);
                return String.format(Locale.US, "%d.%d.%d.%d", Integer.valueOf((i10 >> 24) & JfifUtil.MARKER_FIRST_BYTE), Integer.valueOf((i10 >> 16) & JfifUtil.MARKER_FIRST_BYTE), Integer.valueOf((i10 >> 8) & JfifUtil.MARKER_FIRST_BYTE), Integer.valueOf(i10 & JfifUtil.MARKER_FIRST_BYTE));
            }
        }
        networkPrefixLength = 0;
        int i11 = (-1) << (32 - networkPrefixLength);
        return String.format(Locale.US, "%d.%d.%d.%d", Integer.valueOf((i11 >> 24) & JfifUtil.MARKER_FIRST_BYTE), Integer.valueOf((i11 >> 16) & JfifUtil.MARKER_FIRST_BYTE), Integer.valueOf((i11 >> 8) & JfifUtil.MARKER_FIRST_BYTE), Integer.valueOf(i11 & JfifUtil.MARKER_FIRST_BYTE));
    }

    /* JADX INFO: renamed from: a */
    protected WritableMap m25185a(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        boolean z10 = false;
        if (AbstractC5897g.m25202b(m25188e())) {
            WifiManager wifiManager = this.f22565b;
            writableMapCreateMap.putBoolean("isWifiEnabled", wifiManager != null ? wifiManager.isWifiEnabled() : false);
        }
        writableMapCreateMap.putString("type", str != null ? str : this.f22569f.f31121a);
        boolean z11 = (this.f22569f.equals(EnumC8193b.NONE) || this.f22569f.equals(EnumC8193b.UNKNOWN)) ? false : true;
        writableMapCreateMap.putBoolean("isConnected", z11);
        if (this.f22571h && (str == null || str.equals(this.f22569f.f31121a))) {
            z10 = true;
        }
        writableMapCreateMap.putBoolean("isInternetReachable", z10);
        if (str == null) {
            str = this.f22569f.f31121a;
        }
        WritableMap writableMapM25183b = m25183b(str);
        if (z11) {
            writableMapM25183b.putBoolean("isConnectionExpensive", m25186c() != null ? m25186c().isActiveNetworkMetered() : true);
        }
        writableMapCreateMap.putMap("details", writableMapM25183b);
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: c */
    ConnectivityManager m25186c() {
        return this.f22564a;
    }

    /* JADX INFO: renamed from: d */
    public void m25187d(String str, Promise promise) {
        promise.resolve(m25185a(str));
    }

    /* JADX INFO: renamed from: e */
    ReactApplicationContext m25188e() {
        return this.f22567d;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo25189g();

    /* JADX INFO: renamed from: h */
    protected void m25190h() {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) m25188e().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("netInfo.networkStatusDidChange", m25185a(null));
    }

    /* JADX INFO: renamed from: i */
    public void m25191i(boolean z10) {
        this.f22572i = Boolean.valueOf(z10);
        m25193k(this.f22569f, this.f22570g, this.f22571h);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo25192j();

    /* JADX INFO: renamed from: k */
    void m25193k(EnumC8193b enumC8193b, EnumC8192a enumC8192a, boolean z10) {
        Boolean bool = this.f22572i;
        if (bool != null) {
            z10 = bool.booleanValue();
        }
        boolean z11 = enumC8193b != this.f22569f;
        boolean z12 = enumC8192a != this.f22570g;
        boolean z13 = z10 != this.f22571h;
        if (z11 || z12 || z13) {
            this.f22569f = enumC8193b;
            this.f22570g = enumC8192a;
            this.f22571h = z10;
            if (this.f22568e) {
                m25190h();
            }
        }
    }
}
