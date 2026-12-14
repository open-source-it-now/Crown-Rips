package com.optimove.android.optimobile;

import android.app.Application;
import p246U5.C2507f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class OptimoveOverlayMessaging {
    private static OptimoveOverlayMessaging shared;
    private final Application application;
    private final OverlayMessagingManager manager;
    private final long sessionLengthHours;
    private OverlayMessagingSessionManager sessionManager;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface OverlayMessagingInterceptor {
        default long getTimeoutMs() {
            return 5000L;
        }

        void onMessageLoaded(OverlayMessagingMessage overlayMessagingMessage, OverlayMessagingInterceptorCallback overlayMessagingInterceptorCallback);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface OverlayMessagingInterceptorCallback {
        void defer();

        void discard();

        void show();
    }

    private OptimoveOverlayMessaging(Application application, long j10) {
        this.application = application;
        this.sessionLengthHours = j10;
        this.manager = new OverlayMessagingManager(application);
    }

    public static OptimoveOverlayMessaging getInstance() {
        OptimoveOverlayMessaging optimoveOverlayMessaging = shared;
        if (optimoveOverlayMessaging != null) {
            return optimoveOverlayMessaging;
        }
        throw new IllegalStateException("OptimoveOverlayMessaging is not initialized");
    }

    static void initialize(Application application, C2507f c2507f) {
        shared = new OptimoveOverlayMessaging(application, c2507f.m9716C());
        if (c2507f.m9731j0()) {
            return;
        }
        shared.startSessionManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSessionManager() {
        this.sessionManager = new OverlayMessagingSessionManager(this.application, this.sessionLengthHours, new OverlayMessagingSessionManager.Listener() { // from class: com.optimove.android.optimobile.v
            @Override // com.optimove.android.optimobile.OverlayMessagingSessionManager.Listener
            public final void onSessionStarted() {
                this.f22517a.manager.onTriggerReceived(OverlayMessagingMessage.MessageType.SESSION);
            }
        });
    }

    void onCredentialsAvailable() {
        Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f22518a.startSessionManager();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPushTriggerReceived() {
        this.manager.onTriggerReceived(OverlayMessagingMessage.MessageType.IMMEDIATE);
    }

    public void resetSession() {
        OverlayMessagingSessionManager overlayMessagingSessionManager = this.sessionManager;
        if (overlayMessagingSessionManager != null) {
            overlayMessagingSessionManager.resetSession();
        }
    }

    public void setInterceptor(OverlayMessagingInterceptor overlayMessagingInterceptor) {
        this.manager.setInterceptor(overlayMessagingInterceptor);
    }
}
