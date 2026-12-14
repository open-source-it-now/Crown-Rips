package com.optimove.android.optimobile;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class OverlayMessagingManager implements AppStateWatcher.AppStateChangedListener {
    private static final int IMMEDIATE_SLOT_CAPACITY = 1;
    private static final int SESSION_SLOT_CAPACITY = 1;
    private final Context context;
    private Activity currentActivity;
    private OverlayMessagingView currentView;
    private OptimoveOverlayMessaging.OverlayMessagingInterceptor interceptor;
    private final Queue<OverlayMessagingMessage> displayQueue = new ArrayDeque();
    private final ScheduledExecutorService interceptorExecutor = Executors.newSingleThreadScheduledExecutor();
    private int sessionSlotCount = 0;
    private int immediateSlotCount = 0;
    private final Set<Long> seenMessageIds = new HashSet();

    /* JADX INFO: renamed from: com.optimove.android.optimobile.OverlayMessagingManager$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C58371 implements OptimoveOverlayMessaging.OverlayMessagingInterceptorCallback {
        final /* synthetic */ OverlayMessagingMessage val$message;
        final /* synthetic */ AtomicBoolean val$processed;

        C58371(AtomicBoolean atomicBoolean, OverlayMessagingMessage overlayMessagingMessage) {
            this.val$processed = atomicBoolean;
            this.val$message = overlayMessagingMessage;
        }

        @Override // com.optimove.android.optimobile.OptimoveOverlayMessaging.OverlayMessagingInterceptorCallback
        public void defer() {
            if (this.val$processed.compareAndSet(false, true)) {
                Handler handler = Optimobile.handler;
                final OverlayMessagingMessage overlayMessagingMessage = this.val$message;
                handler.post(new Runnable() { // from class: com.optimove.android.optimobile.B
                    @Override // java.lang.Runnable
                    public final void run() {
                        OverlayMessagingManager.this.handleInterceptorOutcome(overlayMessagingMessage, OverlayMessagingManager.InterceptorOutcome.DEFER);
                    }
                });
            }
        }

        @Override // com.optimove.android.optimobile.OptimoveOverlayMessaging.OverlayMessagingInterceptorCallback
        public void discard() {
            if (this.val$processed.compareAndSet(false, true)) {
                Handler handler = Optimobile.handler;
                final OverlayMessagingMessage overlayMessagingMessage = this.val$message;
                handler.post(new Runnable() { // from class: com.optimove.android.optimobile.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        OverlayMessagingManager.this.handleInterceptorOutcome(overlayMessagingMessage, OverlayMessagingManager.InterceptorOutcome.DISCARD);
                    }
                });
            }
        }

        @Override // com.optimove.android.optimobile.OptimoveOverlayMessaging.OverlayMessagingInterceptorCallback
        public void show() {
            if (this.val$processed.compareAndSet(false, true)) {
                Handler handler = Optimobile.handler;
                final OverlayMessagingMessage overlayMessagingMessage = this.val$message;
                handler.post(new Runnable() { // from class: com.optimove.android.optimobile.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        OverlayMessagingManager.this.handleInterceptorOutcome(overlayMessagingMessage, OverlayMessagingManager.InterceptorOutcome.SHOW);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.optimove.android.optimobile.OverlayMessagingManager$3 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C58393 {

        /* JADX INFO: renamed from: $SwitchMap$com$optimove$android$optimobile$OverlayMessagingManager$InterceptorOutcome */
        static final /* synthetic */ int[] f22478x3b9ba795;

        /* JADX INFO: renamed from: $SwitchMap$com$optimove$android$optimobile$OverlayMessagingMessage$MessageType */
        static final /* synthetic */ int[] f22479x66892c13;

        static {
            int[] iArr = new int[OverlayMessagingMessage.MessageType.values().length];
            f22479x66892c13 = iArr;
            try {
                iArr[OverlayMessagingMessage.MessageType.SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22479x66892c13[OverlayMessagingMessage.MessageType.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[InterceptorOutcome.values().length];
            f22478x3b9ba795 = iArr2;
            try {
                iArr2[InterceptorOutcome.SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22478x3b9ba795[InterceptorOutcome.DISCARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22478x3b9ba795[InterceptorOutcome.DEFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22478x3b9ba795[InterceptorOutcome.TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum InterceptorOutcome {
        SHOW,
        DISCARD,
        DEFER,
        TIMEOUT;

        String toEventValue() {
            int i10 = C58393.f22478x3b9ba795[ordinal()];
            if (i10 == 1) {
                return "show";
            }
            if (i10 == 2) {
                return "discard";
            }
            if (i10 == 3) {
                return "defer";
            }
            if (i10 == 4) {
                return "timeout";
            }
            throw new IllegalStateException("Unhandled outcome: " + this);
        }
    }

    OverlayMessagingManager(Context context) {
        this.context = context.getApplicationContext();
        OptimobileInitProvider.getAppStateWatcher().registerListener(this);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25109a(OverlayMessagingManager overlayMessagingManager, OverlayMessagingMessage overlayMessagingMessage) {
        overlayMessagingManager.getClass();
        overlayMessagingManager.handleInterceptorOutcome(overlayMessagingMessage, InterceptorOutcome.TIMEOUT);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m25111c(final OverlayMessagingManager overlayMessagingManager, final OverlayMessagingMessage.MessageType messageType) {
        final OverlayMessagingMessage overlayMessage = OverlayMessagingRequestService.readOverlayMessage(overlayMessagingManager.context, messageType);
        Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.A
            @Override // java.lang.Runnable
            public final void run() {
                this.f22456a.onMessageLoaded(messageType, overlayMessage);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m25112d(final OverlayMessagingManager overlayMessagingManager, AtomicBoolean atomicBoolean, final OverlayMessagingMessage overlayMessagingMessage) {
        overlayMessagingManager.getClass();
        if (atomicBoolean.compareAndSet(false, true)) {
            Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.y
                @Override // java.lang.Runnable
                public final void run() {
                    OverlayMessagingManager.m25109a(this.f22521a, overlayMessagingMessage);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleInterceptorOutcome(OverlayMessagingMessage overlayMessagingMessage, InterceptorOutcome interceptorOutcome) {
        int i10 = C58393.f22478x3b9ba795[interceptorOutcome.ordinal()];
        if (i10 == 1) {
            this.displayQueue.add(overlayMessagingMessage);
            maybeShowNext();
            trackInterceptedEvent(overlayMessagingMessage.getId(), interceptorOutcome);
        } else if (i10 == 2) {
            onSlotCleared(overlayMessagingMessage.getType());
            trackInterceptedEvent(overlayMessagingMessage.getId(), interceptorOutcome);
        } else if (i10 == 3 || i10 == 4) {
            this.seenMessageIds.remove(Long.valueOf(overlayMessagingMessage.getId()));
            onSlotCleared(overlayMessagingMessage.getType());
            trackInterceptedEvent(overlayMessagingMessage.getId(), interceptorOutcome);
        }
    }

    private void loadMessage(final OverlayMessagingMessage.MessageType messageType) {
        Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.x
            @Override // java.lang.Runnable
            public final void run() {
                OverlayMessagingManager.m25111c(this.f22519a, messageType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeShowNext() {
        OverlayMessagingMessage overlayMessagingMessagePeek = this.displayQueue.peek();
        if (overlayMessagingMessagePeek == null) {
            OverlayMessagingView overlayMessagingView = this.currentView;
            if (overlayMessagingView != null) {
                overlayMessagingView.dispose();
                this.currentView = null;
                return;
            }
            return;
        }
        OverlayMessagingView overlayMessagingView2 = this.currentView;
        if (overlayMessagingView2 != null) {
            overlayMessagingView2.showMessage(overlayMessagingMessagePeek);
        } else {
            if (this.currentActivity == null) {
                return;
            }
            try {
                this.currentView = new OverlayMessagingView(overlayMessagingMessagePeek, this.currentActivity, Optimobile.urlForService(UrlBuilder.Service.IAR, ""), new OverlayMessagingView.Listener() { // from class: com.optimove.android.optimobile.OverlayMessagingManager.2
                    @Override // com.optimove.android.optimobile.OverlayMessagingView.Listener
                    public void onDismissed(OverlayMessagingMessage overlayMessagingMessage) {
                        OverlayMessagingManager.this.trackDismissedEvent(overlayMessagingMessage.getId());
                    }

                    @Override // com.optimove.android.optimobile.OverlayMessagingView.Listener
                    public void onEvents(OverlayMessagingMessage overlayMessagingMessage, List<OverlayMessagingRendererEvent> list) {
                        OverlayMessagingManager.this.trackOverlayMessagingRendererEvents(overlayMessagingMessage.getId(), list);
                    }

                    @Override // com.optimove.android.optimobile.OverlayMessagingView.Listener
                    public void onMessageClosed(OverlayMessagingMessage overlayMessagingMessage) {
                        OverlayMessagingManager.this.displayQueue.poll();
                        OverlayMessagingManager.this.onSlotCleared(overlayMessagingMessage.getType());
                        OverlayMessagingManager.this.maybeShowNext();
                    }

                    @Override // com.optimove.android.optimobile.OverlayMessagingView.Listener
                    public void onViewError(OverlayMessagingMessage overlayMessagingMessage) {
                        OverlayMessagingManager.this.currentView.dispose();
                        OverlayMessagingManager.this.currentView = null;
                        OverlayMessagingManager.this.displayQueue.poll();
                        OverlayMessagingManager.this.onSlotCleared(overlayMessagingMessage.getType());
                        OverlayMessagingManager.this.maybeShowNext();
                    }
                });
            } catch (Optimobile.PartialInitialisationException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMessageLoaded(OverlayMessagingMessage.MessageType messageType, OverlayMessagingMessage overlayMessagingMessage) {
        if (overlayMessagingMessage == null || this.seenMessageIds.contains(Long.valueOf(overlayMessagingMessage.getId()))) {
            onSlotCleared(messageType);
        } else {
            this.seenMessageIds.add(Long.valueOf(overlayMessagingMessage.getId()));
            processMessage(overlayMessagingMessage);
        }
    }

    private void processMessage(final OverlayMessagingMessage overlayMessagingMessage) {
        if (this.interceptor == null) {
            this.displayQueue.add(overlayMessagingMessage);
            maybeShowNext();
        } else {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C58371 c58371 = new C58371(atomicBoolean, overlayMessagingMessage);
            this.interceptorExecutor.schedule(new Runnable() { // from class: com.optimove.android.optimobile.z
                @Override // java.lang.Runnable
                public final void run() {
                    OverlayMessagingManager.m25112d(this.f22523a, atomicBoolean, overlayMessagingMessage);
                }
            }, this.interceptor.getTimeoutMs(), TimeUnit.MILLISECONDS);
            this.interceptor.onMessageLoaded(overlayMessagingMessage, c58371);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackDismissedEvent(long j10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", j10);
            Optimobile.trackEventImmediately(this.context, "optimove.om.dismissed", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    private void trackInterceptedEvent(long j10, InterceptorOutcome interceptorOutcome) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("outcome", interceptorOutcome.toEventValue());
            jSONObject.put("id", j10);
            Optimobile.trackEventImmediately(this.context, "optimove.om.intercepted", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackOverlayMessagingRendererEvents(long j10, List<OverlayMessagingRendererEvent> list) {
        for (OverlayMessagingRendererEvent overlayMessagingRendererEvent : list) {
            try {
                JSONObject jSONObject = overlayMessagingRendererEvent.data;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                JSONObject jSONObject2 = jSONObject;
                jSONObject2.put("id", j10);
                Optimobile.trackEvent(this.context, overlayMessagingRendererEvent.type, jSONObject2, System.currentTimeMillis(), overlayMessagingRendererEvent.immediateFlush);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void activityAvailable(Activity activity) {
        if (this.currentActivity != activity) {
            OverlayMessagingView overlayMessagingView = this.currentView;
            if (overlayMessagingView != null) {
                overlayMessagingView.dispose();
                this.currentView = null;
            }
            this.currentActivity = activity;
        }
        maybeShowNext();
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void activityUnavailable(Activity activity) {
        if (activity != this.currentActivity) {
            return;
        }
        this.currentActivity = null;
        OverlayMessagingView overlayMessagingView = this.currentView;
        if (overlayMessagingView != null) {
            overlayMessagingView.dispose();
            this.currentView = null;
        }
    }

    void onSlotCleared(OverlayMessagingMessage.MessageType messageType) {
        int i10 = C58393.f22479x66892c13[messageType.ordinal()];
        if (i10 == 1) {
            this.sessionSlotCount = Math.max(0, this.sessionSlotCount - 1);
        } else {
            if (i10 != 2) {
                return;
            }
            this.immediateSlotCount = Math.max(0, this.immediateSlotCount - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onTriggerReceived(OverlayMessagingMessage.MessageType messageType) {
        int i10;
        int i11 = C58393.f22479x66892c13[messageType.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 && (i10 = this.immediateSlotCount) < 1) {
                this.immediateSlotCount = i10 + 1;
                loadMessage(messageType);
                return;
            }
            return;
        }
        int i12 = this.sessionSlotCount;
        if (i12 >= 1) {
            return;
        }
        this.sessionSlotCount = i12 + 1;
        loadMessage(messageType);
    }

    void setInterceptor(OptimoveOverlayMessaging.OverlayMessagingInterceptor overlayMessagingInterceptor) {
        this.interceptor = overlayMessagingInterceptor;
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void appEnteredBackground() {
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void appEnteredForeground() {
    }
}
