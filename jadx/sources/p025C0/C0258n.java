package p025C0;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: renamed from: C0.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0258n {

    /* JADX INFO: renamed from: a */
    private final WebSettingsBoundaryInterface f932a;

    public C0258n(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f932a = webSettingsBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public void mo973a(int i10) {
        this.f932a.setForceDark(i10);
    }

    /* JADX INFO: renamed from: b */
    public void mo974b(int i10) {
        this.f932a.setForceDarkBehavior(i10);
    }

    /* JADX INFO: renamed from: c */
    public void mo975c(boolean z10) {
        this.f932a.setPaymentRequestEnabled(z10);
    }
}
