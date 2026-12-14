package p444k4;

import android.view.View;
import com.facebook.react.uimanager.AbstractC4838c;
import com.facebook.react.uimanager.BaseViewManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: renamed from: k4.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7866w extends AbstractC4838c {
    public C7866w(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: d */
    public void mo21118d(View view, String str, Object obj) {
        str.getClass();
        if (str.equals(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
            ((InterfaceC7867x) this.f19294a).setName(view, obj == null ? "" : (String) obj);
        } else {
            super.mo21118d(view, str, obj);
        }
    }
}
