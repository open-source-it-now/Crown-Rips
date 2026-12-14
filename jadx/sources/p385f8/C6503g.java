package p385f8;

import androidx.collection.C3487a;
import expo.modules.webview.DomWebView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6503g {

    /* JADX INFO: renamed from: a */
    public static final C6503g f25145a = new C6503g();

    /* JADX INFO: renamed from: b */
    private static final C3487a f25146b = new C3487a();

    /* JADX INFO: renamed from: c */
    private static int f25147c;

    private C6503g() {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m27646a(DomWebView webView) {
        int i10;
        Intrinsics.checkNotNullParameter(webView, "webView");
        i10 = f25147c;
        f25146b.put(Integer.valueOf(i10), new C6505i(new WeakReference(webView)));
        f25147c++;
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized DomWebView m27647b(int i10) {
        C6505i c6505i;
        WeakReference weakReferenceM27651a;
        c6505i = (C6505i) f25146b.get(Integer.valueOf(i10));
        return (c6505i == null || (weakReferenceM27651a = c6505i.m27651a()) == null) ? null : (DomWebView) weakReferenceM27651a.get();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized DomWebView m27648c(int i10) {
        C6505i c6505i;
        WeakReference weakReferenceM27651a;
        c6505i = (C6505i) f25146b.remove(Integer.valueOf(i10));
        return (c6505i == null || (weakReferenceM27651a = c6505i.m27651a()) == null) ? null : (DomWebView) weakReferenceM27651a.get();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m27649d() {
        f25146b.clear();
        f25147c = 0;
    }
}
