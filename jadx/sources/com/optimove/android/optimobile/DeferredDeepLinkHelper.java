package com.optimove.android.optimobile;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.C2506e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class DeferredDeepLinkHelper {
    private static AtomicBoolean continuationHandled;
    static AtomicBoolean nonContinuationLinkCheckedForSession = new AtomicBoolean(false);
    private CachedLink cachedLink;
    private AtomicBoolean installReferrerChecked = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class CachedLink {
        private final URL url;
        private final boolean wasDeferred;

        private CachedLink(URL url, boolean z10) {
            this.url = url;
            this.wasDeferred = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class DeepLink {
        public DeepLinkContent content;
        public JSONObject data;
        public String url;

        DeepLink(URL url, JSONObject jSONObject) throws JSONException {
            this.url = url.toString();
            this.data = jSONObject.getJSONObject("linkData");
            JSONObject jSONObject2 = jSONObject.getJSONObject(FirebaseAnalytics.Param.CONTENT);
            this.content = DeferredDeepLinkHelper.this.new DeepLinkContent(jSONObject2.has("title") ? jSONObject2.getString("title") : null, jSONObject2.has("description") ? jSONObject2.getString("description") : null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class DeepLinkContent {
        public String description;
        public String title;

        DeepLinkContent(String str, String str2) {
            this.title = str;
            this.description = str2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum DeepLinkResolution {
        LOOKUP_FAILED,
        LINK_NOT_FOUND,
        LINK_EXPIRED,
        LINK_LIMIT_EXCEEDED,
        LINK_MATCHED
    }

    DeferredDeepLinkHelper() {
        continuationHandled = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForDeferredLinkOnClipboard(Context context) {
        checkForDeferredLinkOnClipboardWithRetry(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForDeferredLinkOnClipboardWithRetry(Context context, boolean z10) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("optimobile_prefs", 0);
        if (sharedPreferences.getBoolean("optimobile_ddl_checked", false)) {
            return;
        }
        String clipText = getClipText(context, z10);
        if (clipText != null || z10) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("optimobile_ddl_checked", true);
            editorEdit.apply();
            if (clipText != null) {
                maybeProcessUrl(context, clipText, true);
            }
        }
    }

    private void checkInstallReferrer(final Context context) {
        InstallReferrerHelper.getInstallReferrer(context, new InstallReferrerHelper.InstallReferrerCallback() { // from class: com.optimove.android.optimobile.DeferredDeepLinkHelper.1
            @Override // com.optimove.android.optimobile.InstallReferrerHelper.InstallReferrerCallback
            public void onInstallReferrerFailed() {
                DeferredDeepLinkHelper.this.checkForDeferredLinkOnClipboard(context);
            }

            @Override // com.optimove.android.optimobile.InstallReferrerHelper.InstallReferrerCallback
            public void onInstallReferrerReceived(String str) {
                String strExtractDeepLinkFromReferrer = InstallReferrerHelper.extractDeepLinkFromReferrer(str);
                if (strExtractDeepLinkFromReferrer != null) {
                    DeferredDeepLinkHelper.this.maybeProcessUrl(context, strExtractDeepLinkFromReferrer, true);
                } else {
                    DeferredDeepLinkHelper.this.checkForDeferredLinkOnClipboard(context);
                }
            }
        });
    }

    private void clearClipboard(Context context) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager == null) {
            return;
        }
        clipboardManager.clearPrimaryClip();
    }

    private String getClipText(final Context context, boolean z10) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            ClipDescription primaryClipDescription = clipboardManager.getPrimaryClipDescription();
            if (primaryClipDescription == null || primaryClipDescription.getClassificationStatus() != 3) {
                if (!z10) {
                    Optimobile.handler.postDelayed(new Runnable() { // from class: com.optimove.android.optimobile.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f22496a.checkForDeferredLinkOnClipboardWithRetry(context, true);
                        }
                    }, 400L);
                }
                return null;
            }
            if (primaryClipDescription.getConfidenceScore(ImagesContract.URL) != 1.0f) {
                return null;
            }
        }
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() != 1) {
            return null;
        }
        CharSequence text = primaryClip.getItemAt(0).getText();
        if (TextUtils.isEmpty(text)) {
            return null;
        }
        return text.toString();
    }

    private URL getURL(String str) {
        if (!URLUtil.isValidUrl(str)) {
            return null;
        }
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private void handleDeepLink(Context context, URL url, boolean z10) {
        makeNetworkRequest(context, url, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFailedResponse(Context context, URL url, Response response) {
        int iCode = response.code();
        if (iCode == 404) {
            invokeDeepLinkHandler(context, DeepLinkResolution.LINK_NOT_FOUND, url, null);
            return;
        }
        if (iCode == 410) {
            invokeDeepLinkHandler(context, DeepLinkResolution.LINK_EXPIRED, url, null);
        } else if (iCode != 429) {
            invokeDeepLinkHandler(context, DeepLinkResolution.LOOKUP_FAILED, url, null);
        } else {
            invokeDeepLinkHandler(context, DeepLinkResolution.LINK_LIMIT_EXCEEDED, url, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handledSuccessResponse(Context context, URL url, boolean z10, Response response) {
        if (response.code() != 200) {
            invokeDeepLinkHandler(context, DeepLinkResolution.LOOKUP_FAILED, url, null);
            return;
        }
        try {
            invokeDeepLinkHandler(context, DeepLinkResolution.LINK_MATCHED, url, new DeepLink(url, new JSONObject(response.body().string())));
            trackLinkMatched(context, url, z10);
        } catch (NullPointerException | JSONException unused) {
            invokeDeepLinkHandler(context, DeepLinkResolution.LOOKUP_FAILED, url, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeDeepLinkHandler(final Context context, final DeepLinkResolution deepLinkResolution, final URL url, final DeepLink deepLink) {
        final DeferredDeepLinkHandlerInterface deferredDeepLinkHandlerInterfaceM9737v = C2506e.m9655g().m9737v();
        if (deferredDeepLinkHandlerInterfaceM9737v == null) {
            return;
        }
        Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.i
            @Override // java.lang.Runnable
            public final void run() {
                deferredDeepLinkHandlerInterfaceM9737v.handle(context, deepLinkResolution, url.toString(), deepLink);
            }
        });
    }

    private void makeNetworkRequest(final Context context, final URL url, final boolean z10) {
        final OptimobileHttpClient optimobileHttpClient = OptimobileHttpClient.getInstance();
        Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.DeferredDeepLinkHelper.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strEncode = Uri.encode(url.getPath().replaceAll("/$|^/", ""));
                    String str = "?wasDeferred=" + (z10 ? 1 : 0);
                    String query = url.getQuery();
                    if (query != null) {
                        str = str + "&" + query;
                    }
                    Response sync = optimobileHttpClient.getSync(Optimobile.urlForService(UrlBuilder.Service.DDL, "/v1/deeplinks/" + strEncode + str));
                    try {
                        DeferredDeepLinkHelper.this.cachedLink = null;
                        if (sync.isSuccessful()) {
                            DeferredDeepLinkHelper.this.handledSuccessResponse(context, url, z10, sync);
                        } else {
                            DeferredDeepLinkHelper.this.handleFailedResponse(context, url, sync);
                        }
                        sync.close();
                    } catch (Throwable th) {
                        if (sync != null) {
                            try {
                                sync.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Optimobile.PartialInitialisationException unused) {
                    DeferredDeepLinkHelper.this.cachedLink = new CachedLink(url, z10);
                } catch (IOException e10) {
                    e10.printStackTrace();
                    DeferredDeepLinkHelper.this.invokeDeepLinkHandler(context, DeepLinkResolution.LOOKUP_FAILED, url, null);
                }
            }
        });
    }

    private void trackLinkMatched(Context context, URL url, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ImagesContract.URL, url.toString());
            jSONObject.put("wasDeferred", z10);
            Optimobile.trackEvent(context, "k.deepLink.matched", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    private boolean urlShouldBeHandled(URL url) {
        String host = url.getHost();
        URL urlM9736u = C2506e.m9655g().m9736u();
        if (host.endsWith("lnk.click")) {
            return true;
        }
        return urlM9736u != null && host.equals(urlM9736u.getHost());
    }

    void checkForNonContinuationLinkMatch(Context context) {
        if (continuationHandled.get()) {
            return;
        }
        if (!InstallReferrerHelper.isInstallReferrerAvailable() || this.installReferrerChecked.getAndSet(true)) {
            checkForDeferredLinkOnClipboard(context);
        } else {
            checkInstallReferrer(context);
        }
    }

    void maybeProcessCachedLink(Context context) {
        CachedLink cachedLink = this.cachedLink;
        if (cachedLink != null) {
            handleDeepLink(context, cachedLink.url, this.cachedLink.wasDeferred);
        }
    }

    void maybeProcessUrl(Context context, String str, boolean z10) {
        URL url = getURL(str);
        if (url != null && urlShouldBeHandled(url)) {
            if (z10) {
                clearClipboard(context);
            } else {
                continuationHandled.set(true);
            }
            handleDeepLink(context, url, z10);
        }
    }
}
