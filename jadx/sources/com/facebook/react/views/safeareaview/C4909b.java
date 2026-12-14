package com.facebook.react.views.safeareaview;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.UIManagerModule;
import kotlin.jvm.internal.Intrinsics;
import p024C.C0226e;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p156N.InterfaceC1593F;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.views.safeareaview.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4909b extends ViewGroup {

    /* JADX INFO: renamed from: a */
    private final C4831X f19490a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4830W f19491b;

    /* JADX INFO: renamed from: com.facebook.react.views.safeareaview.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends GuardedRunnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C0226e f19493b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C0226e c0226e, C4831X c4831x) {
            super(c4831x);
            this.f19493b = c0226e;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            UIManagerModule uIManagerModule = (UIManagerModule) C4909b.this.getReactContext().m21061b().getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                int id = C4909b.this.getId();
                C0226e c0226e = this.f19493b;
                uIManagerModule.updateInsetsPadding(id, c0226e.f887b, c0226e.f886a, c0226e.f889d, c0226e.f888c);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4909b(C4831X reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f19490a = reactContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final C1669x0 m21356b(C4909b c4909b, View view, C1669x0 windowInsets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        C0226e c0226eM6400f = windowInsets.m6400f(C1669x0.o.m6462h() | C1669x0.o.m6456b());
        Intrinsics.checkNotNullExpressionValue(c0226eM6400f, "getInsets(...)");
        c4909b.m21357c(c0226eM6400f);
        return C1669x0.f5461b;
    }

    /* JADX INFO: renamed from: c */
    private final void m21357c(C0226e c0226e) {
        InterfaceC4830W interfaceC4830W = this.f19491b;
        if (interfaceC4830W == null) {
            if (C9327a.f34966f) {
                return;
            }
            C4831X c4831x = this.f19490a;
            c4831x.runOnNativeModulesQueueThread(new a(c0226e, c4831x));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        C4878z c4878z = C4878z.f19384a;
        writableNativeMap.putDouble("left", c4878z.m21289e(c0226e.f886a));
        writableNativeMap.putDouble("top", c4878z.m21289e(c0226e.f887b));
        writableNativeMap.putDouble("bottom", c4878z.m21289e(c0226e.f889d));
        writableNativeMap.putDouble("right", c4878z.m21289e(c0226e.f888c));
        interfaceC4830W.updateState(writableNativeMap);
    }

    public final C4831X getReactContext() {
        return this.f19490a;
    }

    public final InterfaceC4830W getStateWrapper$ReactAndroid_release() {
        return this.f19491b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC1618W.m6128u0(this, new InterfaceC1593F() { // from class: com.facebook.react.views.safeareaview.a
            @Override // p156N.InterfaceC1593F
            /* JADX INFO: renamed from: a */
            public final C1669x0 mo1123a(View view, C1669x0 c1669x0) {
                return C4909b.m21356b(this.f19489a, view, c1669x0);
            }
        });
        requestApplyInsets();
    }

    public final void setStateWrapper$ReactAndroid_release(InterfaceC4830W interfaceC4830W) {
        this.f19491b = interfaceC4830W;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
