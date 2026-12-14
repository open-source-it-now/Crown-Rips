package p393g3;

import com.facebook.C4322M;
import p366e3.C6149s;
import p404h3.C6709e;
import p417i3.C6837c;
import p430j3.C7754a;
import p443k3.C7843e;
import p457l3.C8160a;

/* JADX INFO: renamed from: g3.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6658g {

    /* JADX INFO: renamed from: a */
    public static final C6658g f25997a = new C6658g();

    private C6658g() {
    }

    /* JADX INFO: renamed from: d */
    public static final void m29167d() {
        if (C4322M.m19018q()) {
            C6149s.m26307a(C6149s.b.CrashReport, new C6149s.a() { // from class: g3.d
                @Override // p366e3.C6149s.a
                /* JADX INFO: renamed from: a */
                public final void mo18966a(boolean z10) {
                    C6658g.m29168e(z10);
                }
            });
            C6149s.m26307a(C6149s.b.ErrorReport, new C6149s.a() { // from class: g3.e
                @Override // p366e3.C6149s.a
                /* JADX INFO: renamed from: a */
                public final void mo18966a(boolean z10) {
                    C6658g.m29169f(z10);
                }
            });
            C6149s.m26307a(C6149s.b.AnrReport, new C6149s.a() { // from class: g3.f
                @Override // p366e3.C6149s.a
                /* JADX INFO: renamed from: a */
                public final void mo18966a(boolean z10) {
                    C6658g.m29170g(z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m29168e(boolean z10) {
        if (z10) {
            C6837c.f27092b.m29913c();
            if (C6149s.m26313g(C6149s.b.CrashShield)) {
                C6653b.m29144b();
                C7754a.m33775a();
            }
            if (C6149s.m26313g(C6149s.b.ThreadCheck)) {
                C8160a.m35169a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m29169f(boolean z10) {
        if (z10) {
            C7843e.m34057d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m29170g(boolean z10) {
        if (z10) {
            C6709e.m29461c();
        }
    }
}
