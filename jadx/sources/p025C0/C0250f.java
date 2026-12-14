package p025C0;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p013B0.AbstractC0113i;
import p013B0.C0117m;
import p013B0.InterfaceC0116l;

/* JADX INFO: renamed from: C0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0250f implements InterfaceC0263s {

    /* JADX INFO: renamed from: a */
    private static final String[] f922a = new String[0];

    @Override // p025C0.InterfaceC0263s
    /* JADX INFO: renamed from: a */
    public void mo952a(C0117m c0117m, InterfaceC0116l interfaceC0116l) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p025C0.InterfaceC0263s
    /* JADX INFO: renamed from: b */
    public String[] mo953b() {
        return f922a;
    }

    @Override // p025C0.InterfaceC0263s
    /* JADX INFO: renamed from: c */
    public void mo954c(C0117m c0117m, AbstractC0113i.c cVar) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p025C0.InterfaceC0263s
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p025C0.InterfaceC0263s
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p025C0.InterfaceC0263s
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
