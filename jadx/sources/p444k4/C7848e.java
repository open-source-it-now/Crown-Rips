package p444k4;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC4838c;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: k4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7848e extends AbstractC4838c {
    public C7848e(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: a */
    public void mo21117b(View view, String str, ReadableArray readableArray) {
        str.getClass();
        if (str.equals("setNativeRefreshing")) {
            ((InterfaceC7849f) this.f19294a).setNativeRefreshing(view, readableArray.getBoolean(0));
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: d */
    public void mo21118d(View view, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "enabled":
                ((InterfaceC7849f) this.f19294a).setEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "colors":
                ((InterfaceC7849f) this.f19294a).setColors(view, (ReadableArray) obj);
                break;
            case "progressBackgroundColor":
                ((InterfaceC7849f) this.f19294a).setProgressBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "progressViewOffset":
                ((InterfaceC7849f) this.f19294a).setProgressViewOffset(view, obj == null ? 0.0f : ((Double) obj).floatValue());
                break;
            case "refreshing":
                ((InterfaceC7849f) this.f19294a).setRefreshing(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "size":
                ((InterfaceC7849f) this.f19294a).setSize(view, (String) obj);
                break;
            default:
                super.mo21118d(view, str, obj);
                break;
        }
    }
}
