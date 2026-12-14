package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.views.view.C5007f;
import com.facebook.react.views.view.ReactViewManager;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p160N3.InterfaceC1700a;
import p342c4.InterfaceC4073a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0012\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006%"}, m34231d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/X;", "context", "Lcom/th3rdwave/safeareacontext/k;", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/th3rdwave/safeareacontext/k;", "Lcom/th3rdwave/safeareacontext/p;", "createShadowNodeInstance", "()Lcom/th3rdwave/safeareacontext/p;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "view", "mode", "", "setMode", "(Lcom/th3rdwave/safeareacontext/k;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "propList", "setEdges", "(Lcom/th3rdwave/safeareacontext/k;Lcom/facebook/react/bridge/ReadableMap;)V", "Lcom/facebook/react/views/view/f;", "Lcom/facebook/react/uimanager/N;", "props", "Lcom/facebook/react/uimanager/W;", "stateWrapper", "", "updateState", "(Lcom/facebook/react/views/view/f;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;", "Companion", "a", "react-native-safe-area-context_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = SafeAreaViewManager.REACT_CLASS)
public final class SafeAreaViewManager extends ReactViewManager {
    public static final String REACT_CLASS = "RNCSafeAreaView";

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<C5956p> getShadowNodeClass() {
        return C5956p.class;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    @InterfaceC4073a(name = "edges")
    public final void setEdges(ViewTreeObserverOnPreDrawListenerC5951k view, ReadableMap propList) {
        EnumC5952l enumC5952lValueOf;
        EnumC5952l enumC5952lValueOf2;
        EnumC5952l enumC5952lValueOf3;
        EnumC5952l enumC5952lValueOf4;
        Intrinsics.checkNotNullParameter(view, "view");
        if (propList != null) {
            String string = propList.getString("top");
            if (string != null) {
                String upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                enumC5952lValueOf = EnumC5952l.valueOf(upperCase);
                if (enumC5952lValueOf == null) {
                    enumC5952lValueOf = EnumC5952l.OFF;
                }
            } else {
                enumC5952lValueOf = EnumC5952l.OFF;
            }
            String string2 = propList.getString("right");
            if (string2 != null) {
                String upperCase2 = string2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                enumC5952lValueOf2 = EnumC5952l.valueOf(upperCase2);
                if (enumC5952lValueOf2 == null) {
                    enumC5952lValueOf2 = EnumC5952l.OFF;
                }
            } else {
                enumC5952lValueOf2 = EnumC5952l.OFF;
            }
            String string3 = propList.getString("bottom");
            if (string3 != null) {
                String upperCase3 = string3.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                enumC5952lValueOf3 = EnumC5952l.valueOf(upperCase3);
                if (enumC5952lValueOf3 == null) {
                    enumC5952lValueOf3 = EnumC5952l.OFF;
                }
            } else {
                enumC5952lValueOf3 = EnumC5952l.OFF;
            }
            String string4 = propList.getString("left");
            if (string4 != null) {
                String upperCase4 = string4.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                enumC5952lValueOf4 = EnumC5952l.valueOf(upperCase4);
                if (enumC5952lValueOf4 == null) {
                    enumC5952lValueOf4 = EnumC5952l.OFF;
                }
            } else {
                enumC5952lValueOf4 = EnumC5952l.OFF;
            }
            view.setEdges(new C5953m(enumC5952lValueOf, enumC5952lValueOf2, enumC5952lValueOf3, enumC5952lValueOf4));
        }
    }

    @InterfaceC4073a(name = "mode")
    public final void setMode(ViewTreeObserverOnPreDrawListenerC5951k view, String mode) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.m34617b(mode, "padding")) {
            view.setMode(EnumC5955o.PADDING);
        } else if (Intrinsics.m34617b(mode, "margin")) {
            view.setMode(EnumC5955o.MARGIN);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C5007f view, C4815N props, InterfaceC4830W stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((ViewTreeObserverOnPreDrawListenerC5951k) view).setStateWrapper(stateWrapper);
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public C5956p createShadowNodeInstance() {
        return new C5956p();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public ViewTreeObserverOnPreDrawListenerC5951k createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ViewTreeObserverOnPreDrawListenerC5951k(context);
    }
}
