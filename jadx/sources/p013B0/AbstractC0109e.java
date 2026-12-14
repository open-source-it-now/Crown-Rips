package p013B0;

import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import p025C0.AbstractC0245a;
import p025C0.AbstractC0248d;
import p025C0.AbstractC0260p;
import p025C0.AbstractC0261q;
import p025C0.C0258n;
import p025C0.C0259o;

/* JADX INFO: renamed from: B0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0109e {
    /* JADX INFO: renamed from: a */
    private static C0258n m482a(WebSettings webSettings) {
        try {
            return AbstractC0261q.m981c().m960a(webSettings);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e10;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e10);
            return new C0259o();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m483b(WebSettings webSettings, int i10) {
        AbstractC0245a.i iVar = AbstractC0260p.f971T;
        if (iVar.mo963b()) {
            AbstractC0248d.m967a(webSettings, i10);
        } else {
            if (!iVar.mo964c()) {
                throw AbstractC0260p.m976a();
            }
            m482a(webSettings).mo973a(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m484c(WebSettings webSettings, int i10) {
        if (!AbstractC0260p.f973U.mo964c()) {
            throw AbstractC0260p.m976a();
        }
        m482a(webSettings).mo974b(i10);
    }

    /* JADX INFO: renamed from: d */
    public static void m485d(WebSettings webSettings, boolean z10) {
        if (!AbstractC0260p.f940D0.mo964c()) {
            throw AbstractC0260p.m976a();
        }
        m482a(webSettings).mo975c(z10);
    }
}
