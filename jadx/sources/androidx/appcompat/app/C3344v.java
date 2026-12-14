package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;
import p627z.AbstractC9475f;

/* JADX INFO: renamed from: androidx.appcompat.app.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3344v {

    /* JADX INFO: renamed from: d */
    private static C3344v f11930d;

    /* JADX INFO: renamed from: a */
    private final Context f11931a;

    /* JADX INFO: renamed from: b */
    private final LocationManager f11932b;

    /* JADX INFO: renamed from: c */
    private final a f11933c = new a();

    /* JADX INFO: renamed from: androidx.appcompat.app.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {

        /* JADX INFO: renamed from: a */
        boolean f11934a;

        /* JADX INFO: renamed from: b */
        long f11935b;

        a() {
        }
    }

    C3344v(Context context, LocationManager locationManager) {
        this.f11931a = context;
        this.f11932b = locationManager;
    }

    /* JADX INFO: renamed from: a */
    static C3344v m13007a(Context context) {
        if (f11930d == null) {
            Context applicationContext = context.getApplicationContext();
            f11930d = new C3344v(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
        }
        return f11930d;
    }

    /* JADX INFO: renamed from: b */
    private Location m13008b() {
        Location locationM13009c = AbstractC9475f.m40296b(this.f11931a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m13009c("network") : null;
        Location locationM13009c2 = AbstractC9475f.m40296b(this.f11931a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? m13009c("gps") : null;
        if (locationM13009c2 == null || locationM13009c == null) {
            return locationM13009c2 != null ? locationM13009c2 : locationM13009c;
        }
        return locationM13009c2.getTime() > locationM13009c.getTime() ? locationM13009c2 : locationM13009c;
    }

    /* JADX INFO: renamed from: c */
    private Location m13009c(String str) {
        try {
            if (this.f11932b.isProviderEnabled(str)) {
                return this.f11932b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m13010e() {
        return this.f11933c.f11935b > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: f */
    private void m13011f(Location location) {
        long j10;
        a aVar = this.f11933c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C3343u c3343uM13005b = C3343u.m13005b();
        c3343uM13005b.m13006a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        c3343uM13005b.m13006a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = c3343uM13005b.f11929c == 1;
        long j11 = c3343uM13005b.f11928b;
        long j12 = c3343uM13005b.f11927a;
        c3343uM13005b.m13006a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = c3343uM13005b.f11928b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f11934a = z10;
        aVar.f11935b = j10;
    }

    /* JADX INFO: renamed from: d */
    boolean m13012d() {
        a aVar = this.f11933c;
        if (m13010e()) {
            return aVar.f11934a;
        }
        Location locationM13008b = m13008b();
        if (locationM13008b != null) {
            m13011f(locationM13008b);
            return aVar.f11934a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
