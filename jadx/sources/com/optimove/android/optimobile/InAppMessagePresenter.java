package com.optimove.android.optimobile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p246U5.C2506e;
import p246U5.C2507f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class InAppMessagePresenter implements AppStateWatcher.AppStateChangedListener {
    private static final String TAG = "com.optimove.android.optimobile.InAppMessagePresenter";
    private final Context context;
    private Activity currentActivity;
    private C2507f.e displayMode;
    private InAppMessageView view;
    private final List<InAppMessage> messageQueue = new ArrayList();
    private final ScheduledExecutorService interceptorExecutor = Executors.newSingleThreadScheduledExecutor();
    private InAppMessageInterceptor messageInterceptor = null;
    private boolean interceptionInProgress = false;
    private int lastShownByInterceptorId = -1;

    /* JADX INFO: renamed from: com.optimove.android.optimobile.InAppMessagePresenter$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C58271 implements InAppMessageInterceptorCallback {
        final /* synthetic */ InAppMessage val$message;
        final /* synthetic */ AtomicBoolean val$processed;

        C58271(AtomicBoolean atomicBoolean, InAppMessage inAppMessage) {
            this.val$processed = atomicBoolean;
            this.val$message = inAppMessage;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m25100a(C58271 c58271, InAppMessage inAppMessage) {
            InAppMessagePresenter.this.interceptionInProgress = false;
            InAppMessagePresenter.this.disposeView();
            InAppMessagePresenter.this.messageQueue.remove(inAppMessage);
            InAppMessagePresenter.this.messageQueue.add(inAppMessage);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25101b(C58271 c58271, InAppMessage inAppMessage) {
            InAppMessagePresenter.this.interceptionInProgress = false;
            InAppMessageService.handleMessageSuppressed(InAppMessagePresenter.this.context, inAppMessage);
            InAppMessagePresenter.this.messageQueue.remove(inAppMessage);
            InAppMessagePresenter.this.presentMessageToClient();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m25102c(C58271 c58271, InAppMessage inAppMessage) {
            InAppMessagePresenter.this.interceptionInProgress = false;
            InAppMessagePresenter.this.lastShownByInterceptorId = inAppMessage.getInAppId();
            if (InAppMessagePresenter.this.view != null) {
                InAppMessagePresenter.this.view.showMessage(inAppMessage);
            } else {
                InAppMessagePresenter.this.showMessageDirectly(inAppMessage);
            }
        }

        @Override // com.optimove.android.optimobile.InAppMessageInterceptorCallback
        public void postpone() {
            if (this.val$processed.compareAndSet(false, true)) {
                Handler handler = Optimobile.handler;
                final InAppMessage inAppMessage = this.val$message;
                handler.post(new Runnable() { // from class: com.optimove.android.optimobile.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppMessagePresenter.C58271.m25100a(this.f22508a, inAppMessage);
                    }
                });
            }
        }

        @Override // com.optimove.android.optimobile.InAppMessageInterceptorCallback
        public void show() {
            if (this.val$processed.compareAndSet(false, true)) {
                Handler handler = Optimobile.handler;
                final InAppMessage inAppMessage = this.val$message;
                handler.post(new Runnable() { // from class: com.optimove.android.optimobile.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppMessagePresenter.C58271.m25102c(this.f22510a, inAppMessage);
                    }
                });
            }
        }

        @Override // com.optimove.android.optimobile.InAppMessageInterceptorCallback
        public void suppress() {
            if (this.val$processed.compareAndSet(false, true)) {
                Handler handler = Optimobile.handler;
                final InAppMessage inAppMessage = this.val$message;
                handler.post(new Runnable() { // from class: com.optimove.android.optimobile.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppMessagePresenter.C58271.m25101b(this.f22506a, inAppMessage);
                    }
                });
            }
        }
    }

    InAppMessagePresenter(Context context, C2507f.e eVar) {
        this.context = context.getApplicationContext();
        this.displayMode = eVar;
        OptimobileInitProvider.getAppStateWatcher().registerListener(this);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25097a(AtomicBoolean atomicBoolean, InAppMessageInterceptorCallback inAppMessageInterceptorCallback) {
        if (atomicBoolean.get()) {
            return;
        }
        inAppMessageInterceptorCallback.suppress();
    }

    private void addMessagesToQueue(List<InAppMessage> list) {
        for (InAppMessage inAppMessage : list) {
            Iterator<InAppMessage> it = this.messageQueue.iterator();
            do {
                if (!it.hasNext()) {
                    this.messageQueue.add(inAppMessage);
                    break;
                }
            } while (inAppMessage.getInAppId() != it.next().getInAppId());
        }
    }

    private void applyMessageInterception(InAppMessage inAppMessage) {
        if (this.currentActivity == null || this.messageInterceptor == null) {
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final C58271 c58271 = new C58271(atomicBoolean, inAppMessage);
        this.interceptorExecutor.schedule(new Runnable() { // from class: com.optimove.android.optimobile.l
            @Override // java.lang.Runnable
            public final void run() {
                InAppMessagePresenter.m25097a(atomicBoolean, c58271);
            }
        }, this.messageInterceptor.getTimeoutMs(), TimeUnit.MILLISECONDS);
        try {
            this.messageInterceptor.processMessage(inAppMessage.getData(), c58271);
        } catch (Exception e10) {
            Log.e(TAG, "Error in message interceptor", e10);
            c58271.suppress();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disposeView() {
        InAppMessageView inAppMessageView = this.view;
        if (inAppMessageView == null) {
            return;
        }
        inAppMessageView.dispose();
        this.view = null;
    }

    private InAppMessage getCurrentMessage() {
        if (this.messageQueue.isEmpty()) {
            return null;
        }
        return this.messageQueue.get(0);
    }

    private void moveTicklesToFront(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : list) {
            for (int i10 = 0; i10 < this.messageQueue.size(); i10++) {
                InAppMessage inAppMessage = this.messageQueue.get(i10);
                if (num.intValue() == inAppMessage.getInAppId()) {
                    this.messageQueue.remove(i10);
                    this.messageQueue.add(0, inAppMessage);
                    break;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void presentMessageToClient() {
        InAppMessage currentMessage = getCurrentMessage();
        if (currentMessage == null || getDisplayMode() == C2507f.e.PAUSED) {
            disposeView();
            return;
        }
        if (this.view != null) {
            if (this.interceptionInProgress) {
                return;
            }
            if (this.messageInterceptor == null || currentMessage.getInAppId() == this.lastShownByInterceptorId) {
                this.view.showMessage(currentMessage);
                return;
            } else {
                this.interceptionInProgress = true;
                applyMessageInterception(currentMessage);
                return;
            }
        }
        if (this.currentActivity == null) {
            return;
        }
        if (this.messageInterceptor != null) {
            if (this.interceptionInProgress) {
                return;
            }
            if (currentMessage.getInAppId() != this.lastShownByInterceptorId) {
                this.interceptionInProgress = true;
                applyMessageInterception(currentMessage);
                return;
            }
        }
        showMessageDirectly(currentMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void presentMessagesOnUiThread(List<InAppMessage> list, List<Integer> list2) {
        if (list.isEmpty()) {
            return;
        }
        addMessagesToQueue(list);
        moveTicklesToFront(list2);
        presentMessageToClient();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMessageDirectly(InAppMessage inAppMessage) {
        if (this.currentActivity == null) {
            return;
        }
        try {
            String strUrlForService = Optimobile.urlForService(UrlBuilder.Service.IAR, "");
            this.view = new InAppMessageView(this, inAppMessage, this.currentActivity, strUrlForService, C2506e.m9655g().m9717D());
        } catch (Optimobile.PartialInitialisationException unused) {
            Optimobile.log(TAG, "Cannot present in-app message: credentials not yet available");
        }
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void activityAvailable(Activity activity) {
        if (OptimoveInApp.getInstance().isInAppEnabled()) {
            if (this.currentActivity != activity) {
                disposeView();
                this.currentActivity = activity;
            }
            Intent intent = this.currentActivity.getIntent();
            int intExtra = intent != null ? intent.getIntExtra("com.optimove.inapp.tickle.id", -1) : -1;
            if (-1 != intExtra) {
                InAppMessageService.readAndPresentMessages(this.context, false, Integer.valueOf(intExtra));
            }
            presentMessageToClient();
        }
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void activityUnavailable(Activity activity) {
        if (OptimoveInApp.getInstance().isInAppEnabled() && activity == this.currentActivity) {
            disposeView();
            this.currentActivity = null;
        }
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void appEnteredForeground() {
        if (OptimoveInApp.getInstance().isInAppEnabled()) {
            InAppMessageService.readAndPresentMessages(this.context, true, null);
        }
    }

    void cancelCurrentPresentationQueue() {
        this.messageQueue.clear();
        this.interceptionInProgress = false;
        this.lastShownByInterceptorId = -1;
        disposeView();
    }

    synchronized C2507f.e getDisplayMode() {
        return this.displayMode;
    }

    void messageClosed() {
        if (this.messageQueue.isEmpty()) {
            disposeView();
            return;
        }
        this.messageQueue.remove(0);
        this.lastShownByInterceptorId = -1;
        presentMessageToClient();
    }

    void onViewError() {
        disposeView();
    }

    synchronized void presentMessages(final List<InAppMessage> list, final List<Integer> list2) {
        Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f22503a.presentMessagesOnUiThread(list, list2);
            }
        });
    }

    void retryPresentingMessages() {
        Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f22502a.presentMessageToClient();
            }
        });
    }

    void setDisplayMode(C2507f.e eVar) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = (this.displayMode == eVar || eVar == C2507f.e.PAUSED) ? false : true;
                this.displayMode = eVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            presentMessageToClient();
        }
    }

    void setInAppMessageInterceptor(InAppMessageInterceptor inAppMessageInterceptor) {
        this.messageInterceptor = inAppMessageInterceptor;
    }

    @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
    public void appEnteredBackground() {
    }
}
