package com.optimove.android.optimobile;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import androidx.work.AbstractC3964x;
import androidx.work.C3924c;
import androidx.work.C3955o;
import androidx.work.EnumC3928g;
import androidx.work.EnumC3954n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.C2506e;
import p246U5.C2507f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class AnalyticsContract {
    static final String EVENT_TYPE_ASSOCIATE_USER = "k.stats.userAssociated";
    static final String EVENT_TYPE_BACKGROUND = "k.bg";
    private static final String EVENT_TYPE_CALL_HOME = "k.stats.installTracked";
    static final String EVENT_TYPE_CLEAR_USER_ASSOCIATION = "k.stats.userAssociationCleared";
    static final String EVENT_TYPE_DEEP_LINK_MATCHED = "k.deepLink.matched";
    static final String EVENT_TYPE_ENTERED_BEACON_PROXIMITY = "k.engage.beaconEnteredProximity";
    static final String EVENT_TYPE_LOCATION_UPDATED = "k.engage.locationUpdated";
    static final String EVENT_TYPE_MESSAGE_DELIVERED = "k.message.delivered";
    static final String EVENT_TYPE_MESSAGE_DISMISSED = "k.message.dismissed";
    static final String EVENT_TYPE_MESSAGE_OPENED = "k.message.opened";
    static final String EVENT_TYPE_MESSAGE_READ = "k.message.read";
    static final String EVENT_TYPE_OM_DISMISSED = "optimove.om.dismissed";
    static final String EVENT_TYPE_OM_INTERCEPTED = "optimove.om.intercepted";
    static final String EVENT_TYPE_PUSH_DEVICE_REGISTERED = "k.push.deviceRegistered";
    static final String EVENT_TYPE_PUSH_DEVICE_UNSUBSCRIBED = "k.push.deviceUnsubscribed";
    static final String EVENT_TYPE_PUSH_NOTIFICATION_ENABLEMENT_CHANGED = "k.push.notificationEnablementChanged";
    static final String MESSAGE_DELETED_FROM_INBOX = "k.message.inbox.deleted";
    static final int MESSAGE_TYPE_IN_APP = 2;
    static final int MESSAGE_TYPE_PUSH = 1;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class AnalyticsEvent {
        static final String COL_EVENT_TYPE = "type";
        static final String COL_HAPPENED_AT_MILLIS = "happened_at";
        static final String COL_ID = "id";
        static final String COL_PROPERTIES = "properties";
        static final String COL_USER_IDENTIFIER = "user_identifier";
        static final String COL_UUID = "uuid";
        static final String TABLE_NAME = "events";

        AnalyticsEvent() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class FlushEventsRunnable implements Runnable {
        private final Context mContext;

        FlushEventsRunnable(Context context) {
            this.mContext = context.getApplicationContext();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (new AnalyticsUploadHelper().flushEvents(this.mContext) != AnalyticsUploadHelper.Result.FAILED_RETRY_LATER) {
                return;
            }
            AnalyticsContract.scheduleEventSync(this.mContext);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class StatsCallHomeRunnable implements Runnable {
        private static final int OS_TYPE = 3;
        private static final int RUNTIME_TYPE = 1;
        private static final int SDK_TYPE = 102;
        private Context mContext;

        private StatsCallHomeRunnable() {
        }

        private static String getLocale() {
            return Locale.getDefault().toLanguageTag();
        }

        private static boolean isEmulator() {
            String str = Build.FINGERPRINT;
            if (str.startsWith("generic") || str.startsWith("unknown")) {
                return true;
            }
            String str2 = Build.MODEL;
            if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
                return true;
            }
            if (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) {
                return true;
            }
            String str3 = Build.PRODUCT;
            return "google_sdk".equals(str3) || str3.contains("vbox86p") || Build.DEVICE.contains("Droid4X");
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            try {
                PackageInfo packageInfo = this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0);
                C2507f c2507fM9655g = C2506e.m9655g();
                JSONObject jSONObjectPut = new JSONObject().put("version", packageInfo.versionName).put("target", 2).put("bundle", packageInfo.packageName);
                JSONObject jSONObjectM9719F = c2507fM9655g.m9719F();
                if (jSONObjectM9719F == null) {
                    jSONObjectM9719F = new JSONObject().put("id", SDK_TYPE).put("version", "7.14.0");
                }
                JSONObject jSONObjectM9718E = c2507fM9655g.m9718E();
                if (jSONObjectM9718E == null) {
                    jSONObjectM9718E = new JSONObject().put("id", 1).put("version", Build.VERSION.RELEASE);
                }
                JSONObject jSONObjectPut2 = new JSONObject().put("id", 3).put("version", Build.VERSION.RELEASE);
                Optimobile.trackEvent(this.mContext, AnalyticsContract.EVENT_TYPE_CALL_HOME, new JSONObject().put("app", jSONObjectPut).put("sdk", jSONObjectM9719F).put("runtime", jSONObjectM9718E).put("os", jSONObjectPut2).put("device", new JSONObject().put(AppMeasurementSdk.ConditionalUserProperty.NAME, Build.MODEL).put("tz", TimeZone.getDefault().getID()).put("isSimulator", isEmulator()).put("locale", getLocale())));
            } catch (PackageManager.NameNotFoundException | JSONException unused) {
            }
        }

        StatsCallHomeRunnable(Context context) {
            this.mContext = context.getApplicationContext();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class TrackEventRunnable implements Runnable {
        private static final String TAG = "com.optimove.android.optimobile.AnalyticsContract$TrackEventRunnable";
        private String eventType;
        private long happenedAt;
        private boolean immediateFlush;
        private Context mContext;
        private JSONObject properties;

        private TrackEventRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = UUID.randomUUID().toString();
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", this.eventType);
            contentValues.put("uuid", string);
            contentValues.put("happened_at", Long.valueOf(this.happenedAt));
            contentValues.put("user_identifier", Optimobile.getCurrentUserIdentifier(this.mContext));
            JSONObject jSONObject = this.properties;
            contentValues.put("properties", jSONObject == null ? null : jSONObject.toString());
            try {
                AnalyticsDbHelper analyticsDbHelper = new AnalyticsDbHelper(this.mContext);
                try {
                    analyticsDbHelper.getWritableDatabase().insertOrThrow("events", null, contentValues);
                    Optimobile.log(TAG, "Tracked event " + this.eventType + " with UUID " + string);
                    analyticsDbHelper.close();
                    if (!this.immediateFlush || new AnalyticsUploadHelper().flushEvents(this.mContext) == AnalyticsUploadHelper.Result.FAILED_RETRY_LATER) {
                        AnalyticsContract.scheduleEventSync(this.mContext);
                    }
                } catch (Throwable th) {
                    try {
                        analyticsDbHelper.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                e10.printStackTrace();
            }
        }

        TrackEventRunnable(Context context, String str, long j10, JSONObject jSONObject, boolean z10) {
            this.mContext = context.getApplicationContext();
            this.eventType = str;
            this.happenedAt = j10;
            this.properties = jSONObject;
            this.immediateFlush = z10;
        }
    }

    private AnalyticsContract() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void scheduleEventSync(Context context) {
        C3955o.a aVar = (C3955o.a) new C3955o.a(AnalyticsUploadWorker.class).m18010e(new C3924c.a().m17827b(EnumC3954n.CONNECTED).m17826a());
        aVar.m18011f(1L, TimeUnit.MINUTES);
        AbstractC3964x.m18001g(context).m18004e(AnalyticsUploadWorker.TAG, EnumC3928g.REPLACE, (C3955o) aVar.m18009b());
    }
}
