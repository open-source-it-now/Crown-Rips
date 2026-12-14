package com.facebook.react.views.safeareaview;

import android.view.View;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4873u;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.InterfaceC4865p0;
import com.facebook.react.uimanager.ViewGroupManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p160N3.InterfaceC1700a;
import p444k4.C7865v;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m34231d2 = {"Lcom/facebook/react/views/safeareaview/ReactSafeAreaViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/safeareaview/b;", "", "<init>", "()V", "Lcom/facebook/react/uimanager/f0;", "getDelegate", "()Lcom/facebook/react/uimanager/f0;", "Lcom/facebook/react/uimanager/X;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/safeareaview/b;", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/u;", "createShadowNodeInstance", "()Lcom/facebook/react/uimanager/u;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "view", "Lcom/facebook/react/uimanager/N;", "props", "Lcom/facebook/react/uimanager/W;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/safeareaview/b;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;", "delegate", "Lcom/facebook/react/uimanager/f0;", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = ReactSafeAreaViewManager.REACT_CLASS)
public final class ReactSafeAreaViewManager extends ViewGroupManager<C4909b> implements InterfaceC4865p0 {
    public static final String REACT_CLASS = "RCTSafeAreaView";
    private final InterfaceC4845f0 delegate;

    public ReactSafeAreaViewManager() {
        super(null, 1, null);
        this.delegate = new C7865v(this);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected InterfaceC4845f0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<? extends C4873u> getShadowNodeClass() {
        return C4873u.class;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public C4873u createShadowNodeInstance() {
        return new C4873u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C4909b createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C4909b(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C4909b view, C4815N props, InterfaceC4830W stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        view.setStateWrapper$ReactAndroid_release(stateWrapper);
        return null;
    }
}
