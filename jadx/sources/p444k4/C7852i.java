package p444k4;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC4838c;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: k4.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7852i extends AbstractC4838c {
    public C7852i(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: a */
    public void mo21117b(View view, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "clearElementsHighlights":
                ((InterfaceC7853j) this.f19294a).clearElementsHighlights(view);
                break;
            case "highlightTraceUpdates":
                ((InterfaceC7853j) this.f19294a).highlightTraceUpdates(view, readableArray.getArray(0));
                break;
            case "highlightElements":
                ((InterfaceC7853j) this.f19294a).highlightElements(view, readableArray.getArray(0));
                break;
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: d */
    public void mo21118d(View view, String str, Object obj) {
        super.mo21118d(view, str, obj);
    }
}
