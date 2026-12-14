package com.th3rdwave.safeareacontext;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5947g {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m25383b(ViewTreeObserverOnPreDrawListenerC5946f viewTreeObserverOnPreDrawListenerC5946f, C5941a c5941a, C5943c c5943c) {
        Context context = viewTreeObserverOnPreDrawListenerC5946f.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int id = viewTreeObserverOnPreDrawListenerC5946f.getId();
        EventDispatcher eventDispatcherM21110c = C4837b0.m21110c(reactContext, id);
        if (eventDispatcherM21110c != null) {
            eventDispatcherM21110c.mo21136b(new C5942b(AbstractC5958r.m25404b(reactContext), id, c5941a, c5943c));
        }
    }
}
