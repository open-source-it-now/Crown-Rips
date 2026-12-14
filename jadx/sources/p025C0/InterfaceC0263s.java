package p025C0;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p013B0.AbstractC0113i;
import p013B0.C0117m;
import p013B0.InterfaceC0116l;

/* JADX INFO: renamed from: C0.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0263s {
    /* JADX INFO: renamed from: a */
    void mo952a(C0117m c0117m, InterfaceC0116l interfaceC0116l);

    /* JADX INFO: renamed from: b */
    String[] mo953b();

    /* JADX INFO: renamed from: c */
    void mo954c(C0117m c0117m, AbstractC0113i.c cVar);

    WebViewProviderBoundaryInterface createWebView(WebView webView);

    StaticsBoundaryInterface getStatics();

    WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter();
}
