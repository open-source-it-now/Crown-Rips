package p025C0;

import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0244F {

    /* JADX INFO: renamed from: a */
    private final WebkitToCompatConverterBoundaryInterface f917a;

    public C0244F(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f917a = webkitToCompatConverterBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public C0258n m960a(WebSettings webSettings) {
        return new C0258n((WebSettingsBoundaryInterface) AbstractC9469a.m40245a(WebSettingsBoundaryInterface.class, this.f917a.convertSettings(webSettings)));
    }
}
