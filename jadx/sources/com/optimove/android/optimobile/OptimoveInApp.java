package com.optimove.android.optimobile;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.C2506e;
import p246U5.C2507f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class OptimoveInApp {
    static InAppMessagePresenter presenter;
    private static OptimoveInApp shared;
    private final Application application;
    InAppDeepLinkHandlerInterface inAppDeepLinkHandler = null;
    private InAppMessageInterceptor inAppMessageInterceptor = null;
    private InAppInboxUpdatedHandler inboxUpdatedHandler;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InAppInboxSummaryHandler {
        void run(InAppInboxSummary inAppInboxSummary);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InAppInboxUpdatedHandler extends Runnable {
        @Override // java.lang.Runnable
        void run();
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum InboxMessagePresentationResult {
        FAILED,
        FAILED_EXPIRED,
        PRESENTED,
        PAUSED
    }

    private OptimoveInApp(Application application) {
        this.application = application;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25105a() {
        InAppMessagePresenter inAppMessagePresenter = presenter;
        if (inAppMessagePresenter != null) {
            inAppMessagePresenter.cancelCurrentPresentationQueue();
        }
    }

    private void clearLastSyncTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("optimobile_prefs", 0).edit();
        editorEdit.remove("in_app_last_sync_time");
        editorEdit.apply();
    }

    private void clearPresentationQueueOnUiThread() {
        Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.t
            @Override // java.lang.Runnable
            public final void run() {
                OptimoveInApp.m25105a();
            }
        });
    }

    private void fetchMessages() {
        Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.u
            @Override // java.lang.Runnable
            public final void run() {
                InAppMessageService.fetch(this.f22516a.application, true);
            }
        });
    }

    public static OptimoveInApp getInstance() {
        OptimoveInApp optimoveInApp = shared;
        if (optimoveInApp != null) {
            return optimoveInApp;
        }
        throw new IllegalStateException("OptimoveInApp is not initialized");
    }

    static void initialize(Application application, C2507f c2507f) {
        shared = new OptimoveInApp(application);
        C2507f.d dVarM9739x = c2507f.m9739x();
        boolean zIsInAppEnabled = shared.isInAppEnabled();
        if (dVarM9739x == C2507f.d.AUTO_ENROLL && !zIsInAppEnabled) {
            zIsInAppEnabled = true;
            shared.updateInAppEnablementFlags(true);
        } else if (dVarM9739x == null && zIsInAppEnabled) {
            zIsInAppEnabled = false;
            shared.updateInAppEnablementFlags(false);
            InAppMessageService.clearAllMessages(application);
            shared.clearLastSyncTime(application);
        }
        InAppMessagePresenter inAppMessagePresenter = new InAppMessagePresenter(application, c2507f.m9740y());
        presenter = inAppMessagePresenter;
        InAppMessageInterceptor inAppMessageInterceptor = shared.inAppMessageInterceptor;
        if (inAppMessageInterceptor != null) {
            inAppMessagePresenter.setInAppMessageInterceptor(inAppMessageInterceptor);
        }
        shared.toggleInAppMessageMonitoring(zIsInAppEnabled);
    }

    private void toggleInAppMessageMonitoring(boolean z10) {
        if (!z10) {
            InAppSyncWorker.cancelPeriodicFetches(this.application);
        } else {
            InAppSyncWorker.startPeriodicFetches(this.application);
            fetchMessages();
        }
    }

    private void updateInAppEnablementFlags(boolean z10) {
        updateRemoteInAppEnablementFlag(z10);
        updateLocalInAppEnablementFlag(z10);
    }

    private void updateLocalInAppEnablementFlag(boolean z10) {
        SharedPreferences.Editor editorEdit = this.application.getSharedPreferences("optimobile_prefs", 0).edit();
        editorEdit.putBoolean("in_app_enabled", z10);
        editorEdit.apply();
    }

    private void updateRemoteInAppEnablementFlag(boolean z10) {
        try {
            Optimobile.trackEvent(this.application, "k.inApp.statusUpdated", new JSONObject().put("consented", z10));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public boolean deleteMessageFromInbox(InAppInboxItem inAppInboxItem) {
        return InAppMessageService.deleteMessageFromInbox(this.application, inAppInboxItem.getId());
    }

    public List<InAppInboxItem> getInboxItems() {
        if (isInAppEnabled()) {
            return InAppMessageService.readInboxItems(this.application);
        }
        throw new RuntimeException("Optimobile: It is only possible to read In App inbox if In App messaging is enabled");
    }

    public void getInboxSummaryAsync(InAppInboxSummaryHandler inAppInboxSummaryHandler) {
        Optimobile.executorService.submit(new InAppContract.ReadInboxSummaryRunnable(this.application, inAppInboxSummaryHandler));
    }

    void handleInAppUserChange(Context context, C2507f c2507f) {
        clearPresentationQueueOnUiThread();
        InAppMessageService.clearAllMessages(context);
        clearLastSyncTime(context);
        C2507f.d dVarM9739x = c2507f.m9739x();
        if (dVarM9739x == C2507f.d.EXPLICIT_BY_USER) {
            updateLocalInAppEnablementFlag(false);
            toggleInAppMessageMonitoring(false);
        } else if (dVarM9739x == C2507f.d.AUTO_ENROLL) {
            updateRemoteInAppEnablementFlag(true);
            fetchMessages();
        } else if (dVarM9739x == null) {
            updateRemoteInAppEnablementFlag(false);
        }
    }

    boolean isInAppEnabled() {
        return this.application.getSharedPreferences("optimobile_prefs", 0).getBoolean("in_app_enabled", false);
    }

    public boolean markAllInboxItemsAsRead() {
        return InAppMessageService.markAllInboxItemsAsRead(this.application);
    }

    public boolean markAsRead(InAppInboxItem inAppInboxItem) {
        if (inAppInboxItem.isRead()) {
            return false;
        }
        boolean zMarkInboxItemRead = InAppMessageService.markInboxItemRead(this.application, inAppInboxItem.getId(), true);
        maybeRunInboxUpdatedHandler(zMarkInboxItemRead);
        return zMarkInboxItemRead;
    }

    void maybeRunInboxUpdatedHandler(boolean z10) {
        InAppInboxUpdatedHandler inAppInboxUpdatedHandler;
        if (!z10 || (inAppInboxUpdatedHandler = this.inboxUpdatedHandler) == null) {
            return;
        }
        Optimobile.handler.post(inAppInboxUpdatedHandler);
    }

    void onCredentialsAvailable() {
        InAppMessagePresenter inAppMessagePresenter = presenter;
        if (inAppMessagePresenter != null) {
            inAppMessagePresenter.retryPresentingMessages();
        }
    }

    public InboxMessagePresentationResult presentInboxMessage(InAppInboxItem inAppInboxItem) {
        if (isInAppEnabled()) {
            return InAppMessageService.presentMessage(this.application, inAppInboxItem);
        }
        throw new RuntimeException("Optimobile: It is only possible to present In App inbox if In App messaging is enabled");
    }

    public void setDeepLinkHandler(InAppDeepLinkHandlerInterface inAppDeepLinkHandlerInterface) {
        this.inAppDeepLinkHandler = inAppDeepLinkHandlerInterface;
    }

    public void setDisplayMode(C2507f.e eVar) {
        presenter.setDisplayMode(eVar);
    }

    public void setInAppMessageInterceptor(InAppMessageInterceptor inAppMessageInterceptor) {
        this.inAppMessageInterceptor = inAppMessageInterceptor;
        InAppMessagePresenter inAppMessagePresenter = presenter;
        if (inAppMessagePresenter != null) {
            inAppMessagePresenter.setInAppMessageInterceptor(inAppMessageInterceptor);
        }
    }

    public void setOnInboxUpdated(InAppInboxUpdatedHandler inAppInboxUpdatedHandler) {
        this.inboxUpdatedHandler = inAppInboxUpdatedHandler;
    }

    public void updateConsentForUser(boolean z10) {
        if (C2506e.m9655g().m9739x() != C2507f.d.EXPLICIT_BY_USER) {
            throw new RuntimeException("Optimobile: It is only possible to update In App consent for user if consent strategy is set to EXPLICIT_BY_USER");
        }
        if (z10 != isInAppEnabled()) {
            clearPresentationQueueOnUiThread();
            InAppMessageService.clearAllMessages(this.application);
            clearLastSyncTime(this.application);
            updateInAppEnablementFlags(z10);
            toggleInAppMessageMonitoring(z10);
        }
    }
}
