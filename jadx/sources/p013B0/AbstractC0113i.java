package p013B0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p025C0.AbstractC0246b;
import p025C0.AbstractC0260p;
import p025C0.AbstractC0261q;
import p025C0.C0262r;
import p025C0.InterfaceC0263s;

/* JADX INFO: renamed from: B0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0113i {

    /* JADX INFO: renamed from: a */
    private static final Uri f458a = Uri.parse("*");

    /* JADX INFO: renamed from: b */
    private static final Uri f459b = Uri.parse("");

    /* JADX INFO: renamed from: c */
    private static final WeakHashMap f460c = new WeakHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC0118n {
        @Override // p013B0.InterfaceC0118n
        /* JADX INFO: renamed from: a */
        public List mo497a() {
            return null;
        }

        @Override // p013B0.InterfaceC0118n
        public Long getMaxTimePerTaskInUiThreadMillis() {
            return null;
        }

        @Override // p013B0.InterfaceC0118n
        public Long getTotalTimeInUiThreadMillis() {
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: B0.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo498a(WebView webView, C0107c c0107c, Uri uri, boolean z10, AbstractC0105a abstractC0105a);
    }

    /* JADX INFO: renamed from: B0.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo486a(InterfaceC0118n interfaceC0118n);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m488b(C0117m c0117m, final InterfaceC0116l interfaceC0116l, Context context) {
        AbstractC0261q.m983e();
        if (AbstractC0260p.f1014q0.mo964c()) {
            m493g().mo952a(c0117m, interfaceC0116l);
            return;
        }
        if (AbstractC0260p.f1016r0.mo964c()) {
            InterfaceC0263s interfaceC0263sM493g = m493g();
            Objects.requireNonNull(interfaceC0116l);
            interfaceC0263sM493g.mo954c(c0117m, new c() { // from class: B0.g
                @Override // p013B0.AbstractC0113i.c
                /* JADX INFO: renamed from: a */
                public final void mo486a(InterfaceC0118n interfaceC0118n) {
                    interfaceC0116l.onResult(interfaceC0118n);
                }
            });
        } else {
            if (c0117m.m503d()) {
                WebSettings.getDefaultUserAgent(context.getApplicationContext());
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: B0.h
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC0116l.onResult(new AbstractC0113i.a());
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0106b m489c(WebView webView, String str, Set set) {
        if (AbstractC0260p.f977W.mo964c()) {
            return m494h(webView).m984a(str, (String[]) set.toArray(new String[0]));
        }
        throw AbstractC0260p.m976a();
    }

    /* JADX INFO: renamed from: d */
    public static void m490d(WebView webView, String str, Set set, b bVar) {
        if (!AbstractC0260p.f975V.mo964c()) {
            throw AbstractC0260p.m976a();
        }
        m494h(webView).m985b(str, (String[]) set.toArray(new String[0]), bVar);
    }

    /* JADX INFO: renamed from: e */
    private static WebViewProviderBoundaryInterface m491e(WebView webView) {
        return m493g().createWebView(webView);
    }

    /* JADX INFO: renamed from: f */
    public static PackageInfo m492f() {
        return AbstractC0246b.m965a();
    }

    /* JADX INFO: renamed from: g */
    private static InterfaceC0263s m493g() {
        return AbstractC0261q.m982d();
    }

    /* JADX INFO: renamed from: h */
    private static C0262r m494h(WebView webView) {
        if (!AbstractC0260p.f938C0.mo964c()) {
            return new C0262r(m491e(webView));
        }
        WeakHashMap weakHashMap = f460c;
        C0262r c0262r = (C0262r) weakHashMap.get(webView);
        if (c0262r != null) {
            return c0262r;
        }
        C0262r c0262r2 = new C0262r(m491e(webView));
        weakHashMap.put(webView, c0262r2);
        return c0262r2;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m495i() {
        if (AbstractC0260p.f969S.mo964c()) {
            return m493g().getStatics().isMultiProcessEnabled();
        }
        throw AbstractC0260p.m976a();
    }

    /* JADX INFO: renamed from: j */
    public static void m496j(final Context context, final C0117m c0117m, final InterfaceC0116l interfaceC0116l) {
        c0117m.m501b().execute(new Runnable() { // from class: B0.f
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0113i.m488b(c0117m, interfaceC0116l, context);
            }
        });
    }
}
