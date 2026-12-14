package p294Y5;

import java.util.Collections;
import p282X5.C2824c;
import p282X5.C2825d;
import p282X5.C2828g;
import p333b6.C3993a;
import p396g6.InterfaceC6687f;

/* JADX INFO: renamed from: Y5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2982c implements C2825d.b, C2825d.a {

    /* JADX INFO: renamed from: a */
    private final C2824c f10629a;

    /* JADX INFO: renamed from: b */
    private long f10630b = -1;

    /* JADX INFO: renamed from: c */
    private final C2828g f10631c;

    /* JADX INFO: renamed from: d */
    private final String f10632d;

    public C2982c(C2824c c2824c, C2828g c2828g, String str) {
        this.f10629a = c2824c;
        this.f10631c = c2828g;
        this.f10632d = str;
    }

    /* JADX INFO: renamed from: c */
    private boolean m11521c() {
        long j10 = this.f10630b;
        if (j10 == -1) {
            return true;
        }
        return System.currentTimeMillis() > InterfaceC6687f.f26177a + j10;
    }

    /* JADX INFO: renamed from: d */
    private void m11522d() {
        this.f10629a.m11046c().mo12242a(Collections.singletonList(new C3993a(this.f10631c.m11062e(), this.f10631c.m11063f(), this.f10632d, this.f10631c.m11061d())));
        this.f10630b = System.currentTimeMillis();
    }

    @Override // p282X5.C2825d.b
    /* JADX INFO: renamed from: a */
    public void mo11051a() {
        this.f10630b = System.currentTimeMillis();
    }

    @Override // p282X5.C2825d.a
    /* JADX INFO: renamed from: b */
    public void mo11050b() {
        if (m11521c()) {
            m11522d();
        }
    }
}
