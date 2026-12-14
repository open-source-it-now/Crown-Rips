package com.optimove.android.optimobile;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.app.C3550n;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.C2506e;
import p246U5.C2507f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class Optimobile {
    static final String KEY_AUTH_HEADER = "Authorization";
    private static final String TAG = "com.optimove.android.optimobile.Optimobile";
    private static DeferredDeepLinkHelper deepLinkHelper;
    static ExecutorService executorService;
    private static boolean initialized;
    private static String installId;
    static SessionHelper sessionHelper;
    static UrlBuilder urlBuilder;
    static final Handler handler = new Handler(Looper.getMainLooper());
    private static final Object userIdLocker = new Object();
    static PushActionHandlerInterface pushActionHandler = null;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class BaseCallback {
        BaseCallback() {
        }

        public void onFailure(Exception exc) {
            exc.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class PartialInitialisationException extends Exception {
        PartialInitialisationException() {
            super("The Optimobile has not been fully initialised. Trying to make network requets without credntials");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class ResultCallback<S> extends BaseCallback {
        ResultCallback() {
        }

        public abstract void onSuccess(S s10);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class UninitializedException extends RuntimeException {
        UninitializedException() {
            super("The Optimobile has not been correctly initialized. Please ensure you have followed the integration guide before invoking SDK methods");
        }
    }

    public static void associateUserWithInstall(Context context, String str) {
        associateUserWithInstallImpl(context, str, null);
    }

    private static void associateUserWithInstallImpl(Context context, String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Optimobile.associateUserWithInstall requires a non-empty user identifier");
        }
        boolean zEquals = str.equals(getCurrentUserIdentifier(context));
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", str);
            if (jSONObject != null) {
                jSONObject2.put("attributes", jSONObject);
            }
            if (!zEquals) {
                SharedPreferences sharedPreferences = context.getSharedPreferences("optimobile_prefs", 0);
                synchronized (userIdLocker) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString("user_identifier", str);
                    editorEdit.apply();
                }
            }
            trackEventImmediately(context, "k.stats.userAssociated", jSONObject2);
            if (zEquals) {
                return;
            }
            OptimoveInApp.getInstance().handleInAppUserChange(context, C2506e.m9655g());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static void clearUserAssociation(Context context) {
        String string;
        SharedPreferences sharedPreferences = context.getSharedPreferences("optimobile_prefs", 0);
        Object obj = userIdLocker;
        synchronized (obj) {
            string = sharedPreferences.getString("user_identifier", null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oldUserIdentifier", string);
            trackEvent(context, "k.stats.userAssociationCleared", jSONObject);
            synchronized (obj) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove("user_identifier");
                editorEdit.apply();
            }
            OptimoveInApp.getInstance().handleInAppUserChange(context, C2506e.m9655g());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static synchronized void completeDelayedConfiguration(Context context, C2507f c2507f) {
        try {
            if (!c2507f.m9731j0()) {
                throw new IllegalStateException("Trying to complete optimobile init without using delayed configuration");
            }
            if (urlBuilder == null && c2507f.m9733r() != null) {
                urlBuilder = new UrlBuilder(c2507f.m9733r());
                persistMediaBaseUrl(context, c2507f.m9733r());
                OptimoveInApp.getInstance().onCredentialsAvailable();
                if (c2507f.m9725M()) {
                    OptimoveOverlayMessaging.getInstance().onCredentialsAvailable();
                }
            }
            flushEvents(context);
            maybeTriggerInAppSync(context);
            if (c2507f.m9737v() != null) {
                deepLinkHelper.maybeProcessCachedLink(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void flushEvents(Context context) {
        executorService.submit(new AnalyticsContract.FlushEventsRunnable(context));
    }

    public static String getCurrentUserIdentifier(Context context) {
        String string;
        synchronized (userIdLocker) {
            string = context.getSharedPreferences("optimobile_prefs", 0).getString("user_identifier", getInstallId());
        }
        return string;
    }

    static String getInstallId() {
        if (initialized) {
            return installId;
        }
        throw new UninitializedException();
    }

    static String getMediaBaseUrl(Context context) {
        UrlBuilder urlBuilder2 = urlBuilder;
        return urlBuilder2 != null ? urlBuilder2.urlForService(UrlBuilder.Service.MEDIA, "") : context.getSharedPreferences("optimobile_prefs", 0).getString("media_base_url", null);
    }

    public static synchronized void initialize(Application application, C2507f c2507f, String str, String str2) {
        if (!c2507f.m9723K()) {
            throw new UninitializedException();
        }
        if (initialized) {
            log("Optimobile is already initialized, aborting...");
            return;
        }
        installId = str;
        if (c2507f.m9733r() != null) {
            urlBuilder = new UrlBuilder(c2507f.m9733r());
            persistMediaBaseUrl(application, c2507f.m9733r());
        }
        executorService = Executors.newSingleThreadExecutor();
        initialized = true;
        OptimoveInApp.initialize(application, c2507f);
        if (c2507f.m9725M()) {
            OptimoveOverlayMessaging.initialize(application, c2507f);
        }
        if (c2507f.m9737v() != null) {
            deepLinkHelper = new DeferredDeepLinkHelper();
        }
        sessionHelper = new SessionHelper(application);
        executorService.submit(new AnalyticsContract.StatsCallHomeRunnable(application));
        maybeMigrateUserAssociation(application, str2);
    }

    static boolean isInitialized() {
        return initialized;
    }

    private static void maybeMigrateUserAssociation(Application application, String str) {
        if (str == null || str.equals(getCurrentUserIdentifier(application))) {
            return;
        }
        associateUserWithInstall(application, str);
    }

    private static void maybeTriggerInAppSync(final Context context) {
        if (OptimoveInApp.getInstance().isInAppEnabled()) {
            executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.Optimobile.1
                @Override // java.lang.Runnable
                public void run() {
                    InAppMessageService.fetch(context, true);
                }
            });
        }
    }

    static void notificationEnablementStatusChanged(Context context, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("notificationsEnabled", z10);
            trackEventImmediately(context, "k.push.notificationEnablementChanged", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    private static void persistMediaBaseUrl(Context context, Map<UrlBuilder.Service, String> map) {
        String str = map.get(UrlBuilder.Service.MEDIA);
        if (str == null) {
            return;
        }
        context.getSharedPreferences("optimobile_prefs", 0).edit().putString("media_base_url", str).apply();
    }

    public static void pushRequestDeviceToken(Context context) {
        executorService.submit(new PushRegistration.RegisterTask(context));
    }

    public static void pushTokenStore(Context context, PushTokenType pushTokenType, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("token", str);
            jSONObject.put("type", pushTokenType.getValue());
            jSONObject.put("package", context.getPackageName());
            jSONObject.put("areNotificationsEnabled", C3550n.m14603d(context).m14604a());
            trackEventImmediately(context, "k.push.deviceRegistered", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static void pushTrackDismissed(Context context, int i10) {
        log("PUSH: Tracking dismissal for " + i10);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 1);
            jSONObject.put("id", i10);
            trackEvent(context, "k.message.dismissed", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static void pushTrackOpen(Context context, int i10) {
        log("PUSH: Tracking open for " + i10);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 1);
            jSONObject.put("id", i10);
            trackEvent(context, "k.message.opened", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static void pushUnregister(Context context) {
        executorService.submit(new PushRegistration.UnregisterTask(context));
    }

    public static void seeInputFocus(Context context, boolean z10) {
        if (!z10 || C2506e.m9655g().m9737v() == null || DeferredDeepLinkHelper.nonContinuationLinkCheckedForSession.getAndSet(true)) {
            return;
        }
        deepLinkHelper.checkForNonContinuationLinkMatch(context);
    }

    public static void seeIntent(Context context, Intent intent, Bundle bundle) {
        if (bundle != null) {
            return;
        }
        seeIntent(context, intent);
    }

    public static void sendLocationUpdate(Context context, Location location) {
        if (location == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lat", location.getLatitude());
            jSONObject.put("lng", location.getLongitude());
            trackEvent(context, "k.engage.locationUpdated", jSONObject, location.getTime(), true);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static void setPushActionHandler(PushActionHandlerInterface pushActionHandlerInterface) {
        pushActionHandler = pushActionHandlerInterface;
    }

    public static void trackEddystoneBeaconProximity(Context context, String str, String str2, Double d10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            jSONObject.put("namespace", str);
            jSONObject.put("instance", str2);
            if (d10 != null) {
                jSONObject.put("distance", d10);
            }
            trackEvent(context, "k.engage.beaconEnteredProximity", jSONObject, System.currentTimeMillis(), true);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    static void trackEvent(Context context, String str, JSONObject jSONObject, long j10, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Optimobile.trackEvent expects a non-empty event type");
        }
        executorService.submit(new AnalyticsContract.TrackEventRunnable(context, str, j10, jSONObject, z10));
    }

    static void trackEventImmediately(Context context, String str, JSONObject jSONObject) {
        trackEvent(context, str, jSONObject, System.currentTimeMillis(), true);
    }

    public static void trackIBeaconProximity(Context context, String str, int i10, int i11, C2506e.a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 1);
            jSONObject.put("uuid", str);
            jSONObject.put("major", i10);
            jSONObject.put("minor", i11);
            if (aVar != null) {
                jSONObject.put("proximity", aVar.ordinal());
            }
            trackEvent(context, "k.engage.beaconEnteredProximity", jSONObject, System.currentTimeMillis(), true);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    static String urlForService(UrlBuilder.Service service, String str) throws PartialInitialisationException {
        UrlBuilder urlBuilder2 = urlBuilder;
        if (urlBuilder2 != null) {
            return urlBuilder2.urlForService(service, str);
        }
        throw new PartialInitialisationException();
    }

    public static void associateUserWithInstall(Context context, String str, JSONObject jSONObject) {
        associateUserWithInstallImpl(context, str, jSONObject);
    }

    protected static void log(String str) {
        log(TAG, str);
    }

    public static void seeIntent(Context context, Intent intent) {
        Uri data;
        if (!"android.intent.action.VIEW".equals(intent.getAction()) || (data = intent.getData()) == null || C2506e.m9655g().m9737v() == null) {
            return;
        }
        deepLinkHelper.maybeProcessUrl(context, data.toString(), false);
    }

    static void trackEvent(Context context, String str, JSONObject jSONObject) {
        trackEvent(context, str, jSONObject, System.currentTimeMillis(), false);
    }

    protected static void log(String str, String str2) {
    }
}
