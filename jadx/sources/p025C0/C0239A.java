package p025C0;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p013B0.AbstractC0113i;
import p013B0.C0117m;
import p013B0.C0119o;
import p013B0.InterfaceC0116l;
import p013B0.InterfaceC0118n;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0239A implements InterfaceC0263s {

    /* JADX INFO: renamed from: a */
    final WebViewProviderFactoryBoundaryInterface f900a;

    public C0239A(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f900a = webViewProviderFactoryBoundaryInterface;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m947e(final InterfaceC0116l interfaceC0116l, Consumer consumer) {
        final C0243E c0243e = new C0243E(consumer);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: C0.z
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC0116l.onResult(c0243e);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m948f(final InterfaceC0116l interfaceC0116l, Consumer consumer) {
        final C0119o c0119oM957b = C0242D.m957b(consumer);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: C0.x
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC0116l.onError(c0119oM957b);
            }
        });
    }

    @Override // p025C0.InterfaceC0263s
    /* JADX INFO: renamed from: a */
    public void mo952a(final C0117m c0117m, final InterfaceC0116l interfaceC0116l) {
        WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface = this.f900a;
        Objects.requireNonNull(c0117m);
        webViewProviderFactoryBoundaryInterface.startUpWebView(new Consumer() { // from class: C0.t
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                c0117m.m500a((BiConsumer) obj);
            }
        }, new Consumer() { // from class: C0.u
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C0239A.m947e(interfaceC0116l, (Consumer) obj);
            }
        }, new Consumer() { // from class: C0.v
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C0239A.m948f(interfaceC0116l, (Consumer) obj);
            }
        });
    }

    @Override // p025C0.InterfaceC0263s
    /* JADX INFO: renamed from: b */
    public String[] mo953b() {
        return this.f900a.getSupportedFeatures();
    }

    @Override // p025C0.InterfaceC0263s
    /* JADX INFO: renamed from: c */
    public void mo954c(C0117m c0117m, final AbstractC0113i.c cVar) {
        this.f900a.startUpWebView(AbstractC9469a.m40247c(new C0241C(c0117m)), AbstractC9469a.m40247c(new C0240B(new AbstractC0113i.c() { // from class: C0.w
            @Override // p013B0.AbstractC0113i.c
            /* JADX INFO: renamed from: a */
            public final void mo486a(InterfaceC0118n interfaceC0118n) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: C0.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.mo486a(interfaceC0118n);
                    }
                });
            }
        })));
    }

    @Override // p025C0.InterfaceC0263s
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) AbstractC9469a.m40245a(WebViewProviderBoundaryInterface.class, this.f900a.createWebView(webView));
    }

    @Override // p025C0.InterfaceC0263s
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) AbstractC9469a.m40245a(StaticsBoundaryInterface.class, this.f900a.getStatics());
    }

    @Override // p025C0.InterfaceC0263s
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) AbstractC9469a.m40245a(WebkitToCompatConverterBoundaryInterface.class, this.f900a.getWebkitToCompatConverter());
    }
}
