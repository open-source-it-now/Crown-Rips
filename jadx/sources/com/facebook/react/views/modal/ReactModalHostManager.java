package com.facebook.react.views.modal;

import android.content.DialogInterface;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p160N3.InterfaceC1700a;
import p342c4.InterfaceC4073a;
import p444k4.C7856m;
import p444k4.InterfaceC7857n;
import p462l8.AbstractC8213r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u00018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0019\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001a\u0010\u0016J!\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u001b\u0010\u0013J\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001c\u0010\u0016J!\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020 H\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0014H\u0017¢\u0006\u0004\b#\u0010\u0016J!\u0010$\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b$\u0010\u0013J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020(0'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b+\u0010\u0010J)\u00100\u001a\u0004\u0018\u00010(2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020\u000202H\u0014¢\u0006\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, m34231d2 = {"Lcom/facebook/react/views/modal/ReactModalHostManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/modal/d;", "Lk4/n;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/X;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/modal/d;", "view", "", "onDropViewInstance", "(Lcom/facebook/react/views/modal/d;)V", "value", "setAnimationType", "(Lcom/facebook/react/views/modal/d;Ljava/lang/String;)V", "", "setTransparent", "(Lcom/facebook/react/views/modal/d;Z)V", "setStatusBarTranslucent", "setNavigationBarTranslucent", "setHardwareAccelerated", "setVisible", "setPresentationStyle", "setAnimated", "Lcom/facebook/react/bridge/ReadableArray;", "setSupportedOrientations", "(Lcom/facebook/react/views/modal/d;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setIdentifier", "(Lcom/facebook/react/views/modal/d;I)V", "setAllowSwipeDismissal", "setTestId", "addEventEmitters", "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/modal/d;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "Lcom/facebook/react/uimanager/N;", "props", "Lcom/facebook/react/uimanager/W;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/modal/d;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;", "Lcom/facebook/react/uimanager/f0;", "getDelegate", "()Lcom/facebook/react/uimanager/f0;", "delegate", "Lcom/facebook/react/uimanager/f0;", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = ReactModalHostManager.REACT_CLASS)
public final class ReactModalHostManager extends ViewGroupManager<C4902d> implements InterfaceC7857n {
    public static final String REACT_CLASS = "RCTModalHostView";
    private final InterfaceC4845f0 delegate;

    public ReactModalHostManager() {
        super(null, 1, null);
        this.delegate = new C7856m(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(EventDispatcher eventDispatcher, C4831X c4831x, C4902d c4902d, DialogInterface dialogInterface) {
        eventDispatcher.mo21136b(new C4903e(C4837b0.m21112e(c4831x), c4902d.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$1(EventDispatcher eventDispatcher, C4831X c4831x, C4902d c4902d, DialogInterface dialogInterface) {
        eventDispatcher.mo21136b(new C4904f(C4837b0.m21112e(c4831x), c4902d.getId()));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected InterfaceC4845f0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topRequestClose", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onRequestClose")));
        exportedCustomDirectEventTypeConstants.put("topShow", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onShow")));
        exportedCustomDirectEventTypeConstants.put("topDismiss", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onDismiss")));
        exportedCustomDirectEventTypeConstants.put("topOrientationChange", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onOrientationChange")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "allowSwipeDismissal")
    public void setAllowSwipeDismissal(C4902d view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "animated")
    public void setAnimated(C4902d view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "identifier")
    public void setIdentifier(C4902d view, int value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "presentationStyle")
    public void setPresentationStyle(C4902d view, String value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "supportedOrientations")
    public void setSupportedOrientations(C4902d view, ReadableArray value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "visible")
    public void setVisible(C4902d view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final C4831X reactContext, final C4902d view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        final EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(reactContext);
        if (eventDispatcherM21109b != null) {
            view.setOnRequestCloseListener(new C4902d.c() { // from class: com.facebook.react.views.modal.a
                @Override // com.facebook.react.views.modal.C4902d.c
                /* JADX INFO: renamed from: a */
                public final void mo21337a(DialogInterface dialogInterface) {
                    ReactModalHostManager.addEventEmitters$lambda$0(eventDispatcherM21109b, reactContext, view, dialogInterface);
                }
            });
            view.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.facebook.react.views.modal.b
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ReactModalHostManager.addEventEmitters$lambda$1(eventDispatcherM21109b, reactContext, view, dialogInterface);
                }
            });
            view.setEventDispatcher(eventDispatcherM21109b);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C4902d createViewInstance(C4831X reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return new C4902d(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C4902d view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterUpdateTransaction(view);
        view.m21347e();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(C4902d view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onDropViewInstance(view);
        view.m21346d();
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "animationType")
    public void setAnimationType(C4902d view, String value) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (value != null) {
            view.setAnimationType(value);
        }
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "hardwareAccelerated")
    public void setHardwareAccelerated(C4902d view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setHardwareAccelerated(value);
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(C4902d view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNavigationBarTranslucent(value);
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(C4902d view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setStatusBarTranslucent(value);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTestId(C4902d view, String value) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setTestId(view, value);
        view.setDialogRootViewGroupTestId(value);
    }

    @Override // p444k4.InterfaceC7857n
    @InterfaceC4073a(name = "transparent")
    public void setTransparent(C4902d view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTransparent(value);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C4902d view, C4815N props, InterfaceC4830W stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }
}
