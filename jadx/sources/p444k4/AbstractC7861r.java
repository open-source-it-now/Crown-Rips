package p444k4;

import android.view.View;
import com.facebook.react.uimanager.AbstractC4838c;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: k4.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7861r extends AbstractC4838c {
    public AbstractC7861r(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: d */
    public void mo21118d(View view, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "size":
                ((InterfaceC7862s) this.f19294a).setSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "color":
                ((InterfaceC7862s) this.f19294a).setColor(view, (String) obj);
                break;
            case "disabled":
                ((InterfaceC7862s) this.f19294a).setDisabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.mo21118d(view, str, obj);
                break;
        }
    }
}
