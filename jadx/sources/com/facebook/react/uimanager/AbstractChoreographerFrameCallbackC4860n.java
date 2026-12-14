package com.facebook.react.uimanager;

import android.view.Choreographer;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.uimanager.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractChoreographerFrameCallbackC4860n implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a */
    private final JSExceptionHandler f19320a;

    protected AbstractChoreographerFrameCallbackC4860n(JSExceptionHandler exceptionHandler) {
        Intrinsics.checkNotNullParameter(exceptionHandler, "exceptionHandler");
        this.f19320a = exceptionHandler;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo20123a(long j10);

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        try {
            mo20123a(j10);
        } catch (RuntimeException e10) {
            this.f19320a.handleException(e10);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected AbstractChoreographerFrameCallbackC4860n(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        JSExceptionHandler exceptionHandler = reactContext.getExceptionHandler();
        Intrinsics.checkNotNullExpressionValue(exceptionHandler, "getExceptionHandler(...)");
        this(exceptionHandler);
    }
}
