package p444k4;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC4838c;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;

/* JADX INFO: renamed from: k4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7844a extends AbstractC4838c {
    public C7844a(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: a */
    public void mo21117b(View view, String str, ReadableArray readableArray) {
        str.getClass();
        if (str.equals(ReactDrawerLayoutManager.COMMAND_CLOSE_DRAWER)) {
            ((InterfaceC7845b) this.f19294a).closeDrawer(view);
        } else if (str.equals(ReactDrawerLayoutManager.COMMAND_OPEN_DRAWER)) {
            ((InterfaceC7845b) this.f19294a).openDrawer(view);
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: d */
    public void mo21118d(View view, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "statusBarBackgroundColor":
                ((InterfaceC7845b) this.f19294a).setStatusBarBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "drawerBackgroundColor":
                ((InterfaceC7845b) this.f19294a).setDrawerBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "keyboardDismissMode":
                ((InterfaceC7845b) this.f19294a).setKeyboardDismissMode(view, (String) obj);
                break;
            case "drawerWidth":
                ((InterfaceC7845b) this.f19294a).setDrawerWidth(view, obj == null ? null : Float.valueOf(((Double) obj).floatValue()));
                break;
            case "drawerPosition":
                ((InterfaceC7845b) this.f19294a).setDrawerPosition(view, (String) obj);
                break;
            case "drawerLockMode":
                ((InterfaceC7845b) this.f19294a).setDrawerLockMode(view, (String) obj);
                break;
            default:
                super.mo21118d(view, str, obj);
                break;
        }
    }
}
