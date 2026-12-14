package com.facebook.react.fabric;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.C4713b;
import com.facebook.react.uimanager.AbstractChoreographerFrameCallbackC4860n;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\bJ\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#¨\u0006%"}, m34231d2 = {"Lcom/facebook/react/fabric/AnimationBackendChoreographer;", "", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactApplicationContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "scheduleCallback", "()V", "", "frameTimeNanos", "executeFrameCallback", "(J)V", "", "calculateTimestamp", "(J)D", "resume", "pause", "Lcom/facebook/react/fabric/a;", "frameCallback", "Lcom/facebook/react/fabric/a;", "getFrameCallback", "()Lcom/facebook/react/fabric/a;", "setFrameCallback", "(Lcom/facebook/react/fabric/a;)V", "lastFrameTimeMs", "D", "Lcom/facebook/react/modules/core/b;", "reactChoreographer", "Lcom/facebook/react/modules/core/b;", "Lcom/facebook/react/uimanager/n;", "choreographerCallback", "Lcom/facebook/react/uimanager/n;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "callbackPosted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "paused", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class AnimationBackendChoreographer {
    private final AtomicBoolean callbackPosted;
    private final AbstractChoreographerFrameCallbackC4860n choreographerCallback;
    private InterfaceC4659a frameCallback;
    private double lastFrameTimeMs;
    private final AtomicBoolean paused;
    private final C4713b reactChoreographer;

    /* JADX INFO: renamed from: com.facebook.react.fabric.AnimationBackendChoreographer$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4648a extends AbstractChoreographerFrameCallbackC4860n {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AnimationBackendChoreographer f18699b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4648a(ReactApplicationContext reactApplicationContext, AnimationBackendChoreographer animationBackendChoreographer) {
            super(reactApplicationContext);
            this.f18699b = animationBackendChoreographer;
        }

        @Override // com.facebook.react.uimanager.AbstractChoreographerFrameCallbackC4860n
        /* JADX INFO: renamed from: a */
        protected void mo20123a(long j10) {
            this.f18699b.executeFrameCallback(j10);
        }
    }

    public AnimationBackendChoreographer(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactApplicationContext");
        this.reactChoreographer = C4713b.f18865f.m20639a();
        this.choreographerCallback = new C4648a(reactApplicationContext, this);
        this.callbackPosted = new AtomicBoolean();
        this.paused = new AtomicBoolean(true);
    }

    private final double calculateTimestamp(long frameTimeNanos) {
        return frameTimeNanos / 1000000.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeFrameCallback(long frameTimeNanos) {
        InterfaceC4659a interfaceC4659a;
        this.callbackPosted.set(false);
        double dCalculateTimestamp = calculateTimestamp(frameTimeNanos);
        if (dCalculateTimestamp > this.lastFrameTimeMs && (interfaceC4659a = this.frameCallback) != null) {
            interfaceC4659a.mo20493a(dCalculateTimestamp);
        }
        this.lastFrameTimeMs = dCalculateTimestamp;
        scheduleCallback();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    private final void scheduleCallback() {
        boolean z10;
        synchronized (this.paused) {
            try {
                if (this.paused.get()) {
                    z10 = false;
                } else {
                    z10 = true;
                    if (this.callbackPosted.getAndSet(true)) {
                        z10 = false;
                    }
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.reactChoreographer.m20634k(C4713b.a.NATIVE_ANIMATED_MODULE, this.choreographerCallback);
        }
    }

    public final InterfaceC4659a getFrameCallback() {
        return this.frameCallback;
    }

    public final void pause() {
        boolean z10;
        synchronized (this.paused) {
            try {
                z10 = true;
                if (this.paused.getAndSet(true) || !this.callbackPosted.getAndSet(false)) {
                    z10 = false;
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.reactChoreographer.m20635n(C4713b.a.NATIVE_ANIMATED_MODULE, this.choreographerCallback);
        }
    }

    public final void resume() {
        if (this.paused.getAndSet(false)) {
            scheduleCallback();
        }
    }

    public final void setFrameCallback(InterfaceC4659a interfaceC4659a) {
        this.frameCallback = interfaceC4659a;
    }
}
