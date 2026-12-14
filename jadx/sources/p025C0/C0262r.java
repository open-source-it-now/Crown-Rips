package p025C0;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p013B0.AbstractC0113i;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0262r {

    /* JADX INFO: renamed from: a */
    final WebViewProviderBoundaryInterface f1036a;

    public C0262r(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f1036a = webViewProviderBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public C0253i m984a(String str, String[] strArr) {
        return C0253i.m970a(this.f1036a.addDocumentStartJavaScript(str, strArr));
    }

    /* JADX INFO: renamed from: b */
    public void m985b(String str, String[] strArr, AbstractC0113i.b bVar) {
        this.f1036a.addWebMessageListener(str, strArr, AbstractC9469a.m40247c(new C0256l(bVar)));
    }
}
