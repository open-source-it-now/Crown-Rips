package p356d6;

import android.content.Context;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Locale;
import p383f6.AbstractC6483d;

/* JADX INFO: renamed from: d6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6017a {

    /* JADX INFO: renamed from: a */
    private final Context f22885a;

    public C6017a(Context context) {
        this.f22885a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m25581a(Context context, Location location) {
        try {
            List<Address> fromLocation = new Geocoder(context, Locale.ENGLISH).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            if (fromLocation.size() > 0) {
                return fromLocation.get(0).getLocality();
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m25582b() {
        return Locale.getDefault().toString();
    }

    /* JADX INFO: renamed from: c */
    public Location m25583c(Context context) {
        LocationManager locationManager = (LocationManager) context.getApplicationContext().getSystemService(FirebaseAnalytics.Param.LOCATION);
        String bestProvider = locationManager.getBestProvider(new Criteria(), false);
        if (bestProvider == null) {
            return null;
        }
        try {
            return locationManager.getLastKnownLocation(bestProvider);
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m25584d(Context context) {
        try {
            int ipAddress = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getIpAddress();
            if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN)) {
                ipAddress = Integer.reverseBytes(ipAddress);
            }
            return InetAddress.getByAddress(BigInteger.valueOf(ipAddress).toByteArray()).getHostAddress();
        } catch (SecurityException | UnknownHostException | Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public String m25585e() {
        try {
            return System.getProperty("http.agent");
        } catch (Throwable th) {
            AbstractC6483d.m27584c("Cannot get user agent - %s", th.getMessage());
            return null;
        }
    }
}
