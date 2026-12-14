package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.AbstractC3765z;
import androidx.lifecycle.C3720C;
import androidx.lifecycle.C3725G;
import androidx.lifecycle.C3727I;
import androidx.lifecycle.C3754o;
import androidx.lifecycle.InterfaceC3728J;
import androidx.lifecycle.InterfaceC3744e;
import androidx.savedstate.C3874a;
import p440k0.AbstractC7814a;
import p440k0.C7817d;
import p552t0.C9021c;
import p552t0.InterfaceC9022d;

/* JADX INFO: renamed from: androidx.fragment.app.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3687I implements InterfaceC3744e, InterfaceC9022d, InterfaceC3728J {

    /* JADX INFO: renamed from: a */
    private final Fragment f14620a;

    /* JADX INFO: renamed from: b */
    private final C3727I f14621b;

    /* JADX INFO: renamed from: c */
    private C3725G.b f14622c;

    /* JADX INFO: renamed from: d */
    private C3754o f14623d = null;

    /* JADX INFO: renamed from: e */
    private C9021c f14624e = null;

    C3687I(Fragment fragment, C3727I c3727i) {
        this.f14620a = fragment;
        this.f14621b = c3727i;
    }

    /* JADX INFO: renamed from: a */
    void m15868a(AbstractC3745f.a aVar) {
        this.f14623d.m16284i(aVar);
    }

    /* JADX INFO: renamed from: b */
    void m15869b() {
        if (this.f14623d == null) {
            this.f14623d = new C3754o(this);
            C9021c c9021cM38663a = C9021c.m38663a(this);
            this.f14624e = c9021cM38663a;
            c9021cM38663a.m38665c();
        }
    }

    /* JADX INFO: renamed from: c */
    boolean m15870c() {
        return this.f14623d != null;
    }

    /* JADX INFO: renamed from: d */
    void m15871d(Bundle bundle) {
        this.f14624e.m38666d(bundle);
    }

    /* JADX INFO: renamed from: e */
    void m15872e(Bundle bundle) {
        this.f14624e.m38667e(bundle);
    }

    /* JADX INFO: renamed from: f */
    void m15873f(AbstractC3745f.b bVar) {
        this.f14623d.m16285n(bVar);
    }

    @Override // androidx.lifecycle.InterfaceC3744e
    public AbstractC7814a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f14620a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C7817d c7817d = new C7817d();
        if (application != null) {
            c7817d.m33957c(C3725G.a.f14867h, application);
        }
        c7817d.m33957c(AbstractC3765z.f14967a, this.f14620a);
        c7817d.m33957c(AbstractC3765z.f14968b, this);
        if (this.f14620a.getArguments() != null) {
            c7817d.m33957c(AbstractC3765z.f14969c, this.f14620a.getArguments());
        }
        return c7817d;
    }

    @Override // androidx.lifecycle.InterfaceC3744e
    public C3725G.b getDefaultViewModelProviderFactory() {
        Application application;
        C3725G.b defaultViewModelProviderFactory = this.f14620a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f14620a.mDefaultFactory)) {
            this.f14622c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f14622c == null) {
            Context applicationContext = this.f14620a.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f14620a;
            this.f14622c = new C3720C(application, fragment, fragment.getArguments());
        }
        return this.f14622c;
    }

    @Override // androidx.lifecycle.InterfaceC3752m
    public AbstractC3745f getLifecycle() {
        m15869b();
        return this.f14623d;
    }

    @Override // p552t0.InterfaceC9022d
    public C3874a getSavedStateRegistry() {
        m15869b();
        return this.f14624e.m38664b();
    }

    @Override // androidx.lifecycle.InterfaceC3728J
    public C3727I getViewModelStore() {
        m15869b();
        return this.f14621b;
    }
}
