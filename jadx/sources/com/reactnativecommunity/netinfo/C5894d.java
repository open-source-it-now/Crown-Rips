package com.reactnativecommunity.netinfo;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: renamed from: com.reactnativecommunity.netinfo.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5894d implements C5891a.a {

    /* JADX INFO: renamed from: a */
    private final AbstractC5893c f22573a;

    /* JADX INFO: renamed from: b */
    private final C5891a f22574b;

    /* JADX INFO: renamed from: c */
    private int f22575c = 0;

    public C5894d(ReactApplicationContext reactApplicationContext) {
        this.f22573a = new C5899i(reactApplicationContext);
        this.f22574b = new C5891a(reactApplicationContext, this);
    }

    @Override // com.reactnativecommunity.netinfo.C5891a.a
    /* JADX INFO: renamed from: a */
    public void mo25182a(boolean z10) {
        this.f22573a.m25191i(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m25194b(String str) {
        this.f22575c++;
        this.f22573a.f22568e = true;
    }

    /* JADX INFO: renamed from: c */
    public void m25195c(String str, Promise promise) {
        this.f22573a.m25187d(str, promise);
    }

    /* JADX INFO: renamed from: d */
    public void m25196d() {
        this.f22573a.mo25189g();
        this.f22574b.m25180g();
    }

    /* JADX INFO: renamed from: e */
    public void m25197e() {
        this.f22574b.m25181k();
        this.f22573a.mo25192j();
        this.f22573a.f22568e = false;
    }

    /* JADX INFO: renamed from: f */
    public void m25198f() {
        m25197e();
    }

    /* JADX INFO: renamed from: g */
    public void m25199g(double d10) {
        int i10 = (int) (((double) this.f22575c) - d10);
        this.f22575c = i10;
        if (i10 == 0) {
            this.f22573a.f22568e = false;
        }
    }
}
