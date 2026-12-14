package p444k4;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.AbstractC4838c;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: renamed from: k4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7846c extends AbstractC4838c {
    public C7846c(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: d */
    public void mo21118d(View view, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1001078227:
                if (str.equals(ReactProgressBarViewManager.PROP_PROGRESS)) {
                    b10 = 0;
                }
                break;
            case -877170387:
                if (str.equals("testID")) {
                    b10 = 1;
                }
                break;
            case -676876213:
                if (str.equals(ReactProgressBarViewManager.PROP_ATTR)) {
                    b10 = 2;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b10 = 3;
                }
                break;
            case 633138363:
                if (str.equals(ReactProgressBarViewManager.PROP_INDETERMINATE)) {
                    b10 = 4;
                }
                break;
            case 1118509918:
                if (str.equals(ReactProgressBarViewManager.PROP_ANIMATING)) {
                    b10 = 5;
                }
                break;
            case 1804741442:
                if (str.equals(ReactProgressBarViewManager.PROP_STYLE)) {
                    b10 = 6;
                }
                break;
        }
        switch (b10) {
            case 0:
                ((InterfaceC7847d) this.f19294a).setProgress(view, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case 1:
                ((InterfaceC7847d) this.f19294a).setTestID(view, obj == null ? "" : (String) obj);
                break;
            case 2:
                ((InterfaceC7847d) this.f19294a).setTypeAttr(view, obj != null ? (String) obj : null);
                break;
            case 3:
                ((InterfaceC7847d) this.f19294a).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 4:
                ((InterfaceC7847d) this.f19294a).setIndeterminate(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((InterfaceC7847d) this.f19294a).setAnimating(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 6:
                ((InterfaceC7847d) this.f19294a).setStyleAttr(view, obj != null ? (String) obj : null);
                break;
            default:
                super.mo21118d(view, str, obj);
                break;
        }
    }
}
