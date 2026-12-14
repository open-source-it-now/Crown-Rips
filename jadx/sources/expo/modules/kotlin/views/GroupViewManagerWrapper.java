package expo.modules.kotlin.views;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.AbstractC4817P;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u0017J\u001b\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030 H\u0016¢\u0006\u0004\b!\u0010\u001eJ'\u0010'\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020%2\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020#H\u0016¢\u0006\u0004\b/\u00100R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u00103¨\u00064"}, m34231d2 = {"Lexpo/modules/kotlin/views/GroupViewManagerWrapper;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Landroid/view/ViewGroup;", "", "Lexpo/modules/kotlin/views/v;", "viewWrapperDelegate", "<init>", "(Lexpo/modules/kotlin/views/v;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/X;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Landroid/view/ViewGroup;", "viewToUpdate", "Lcom/facebook/react/uimanager/N;", "props", "", "updateProperties", "(Landroid/view/ViewGroup;Lcom/facebook/react/uimanager/N;)V", "view", "onAfterUpdateTransaction", "(Landroid/view/ViewGroup;)V", "Lcom/facebook/react/uimanager/W;", "stateWrapper", "updateState", "(Landroid/view/ViewGroup;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;", "", "getNativeProps", "()Ljava/util/Map;", "onDropViewInstance", "", "getExportedCustomDirectEventTypeConstants", "parent", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "addView", "(Landroid/view/ViewGroup;Landroid/view/View;I)V", "getChildCount", "(Landroid/view/ViewGroup;)I", "getChildAt", "(Landroid/view/ViewGroup;I)Landroid/view/View;", "removeViewAt", "(Landroid/view/ViewGroup;I)V", "removeView", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "Lexpo/modules/kotlin/views/v;", "getViewWrapperDelegate", "()Lexpo/modules/kotlin/views/v;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class GroupViewManagerWrapper extends ViewGroupManager<ViewGroup> {
    private final C6323v viewWrapperDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupViewManagerWrapper(C6323v viewWrapperDelegate) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(viewWrapperDelegate, "viewWrapperDelegate");
        this.viewWrapperDelegate = viewWrapperDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> mapO;
        Map<String, Object> mapM27019b = getViewWrapperDelegate().m27019b();
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        return (exportedCustomDirectEventTypeConstants == null || (mapO = AbstractC7944L.m34339o(exportedCustomDirectEventTypeConstants, mapM27019b)) == null) ? mapM27019b : mapO;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return getViewWrapperDelegate().m27024g();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, String> getNativeProps() {
        Map<String, String> nativeProps = super.getNativeProps();
        for (Map.Entry entry : getViewWrapperDelegate().m27022e().entrySet()) {
            String str = (String) entry.getKey();
            AbstractC6302a abstractC6302a = (AbstractC6302a) entry.getValue();
            Intrinsics.m34619d(nativeProps);
            nativeProps.put(str, abstractC6302a.m26973b().m37552g().m38010c().mo38003b().toString());
        }
        Intrinsics.m34619d(nativeProps);
        return nativeProps;
    }

    public C6323v getViewWrapperDelegate() {
        return this.viewWrapperDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(ViewGroup parent, View view) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(view, "view");
        getViewWrapperDelegate().m27023f();
        super.removeView(parent, view);
        Unit unit = Unit.f30640a;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public void addView(ViewGroup parent, View child, int index) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        getViewWrapperDelegate().m27023f();
        super.addView(parent, child, index);
        Unit unit = Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ViewGroup createViewInstance(C4831X reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        View viewM27018a = getViewWrapperDelegate().m27018a(reactContext);
        Intrinsics.m34620e(viewM27018a, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewM27018a;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public View getChildAt(ViewGroup parent, int index) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        getViewWrapperDelegate().m27023f();
        return super.getChildAt(parent, index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public int getChildCount(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        getViewWrapperDelegate().m27023f();
        return Integer.valueOf(super.getChildCount(parent)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterUpdateTransaction(view);
        getViewWrapperDelegate().m27026i(view);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onDropViewInstance(view);
        getViewWrapperDelegate().m27025h(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public void removeViewAt(ViewGroup parent, int index) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        getViewWrapperDelegate().m27023f();
        super.removeViewAt(parent, index);
        Unit unit = Unit.f30640a;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateProperties(ViewGroup viewToUpdate, C4815N props) {
        Intrinsics.checkNotNullParameter(viewToUpdate, "viewToUpdate");
        Intrinsics.checkNotNullParameter(props, "props");
        ReadableMap readableMapM21045a = AbstractC4817P.m21045a(props);
        List listM27029l = getViewWrapperDelegate().m27029l(viewToUpdate, readableMapM21045a);
        getViewWrapperDelegate().m27030m(viewToUpdate);
        super.updateProperties(viewToUpdate, new C4815N(new C6313l(readableMapM21045a, listM27029l)));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ViewGroup view, C4815N props, InterfaceC4830W stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC6310i abstractC6310i = view instanceof AbstractC6310i ? (AbstractC6310i) view : null;
        if (abstractC6310i != null) {
            abstractC6310i.setStateWrapper(stateWrapper);
        }
        getViewWrapperDelegate().m27030m(view);
        return null;
    }
}
