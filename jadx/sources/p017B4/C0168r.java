package p017B4;

import p632z4.AbstractC9487d;
import p632z4.C9486c;
import p632z4.InterfaceC9490g;
import p632z4.InterfaceC9491h;
import p632z4.InterfaceC9493j;

/* JADX INFO: renamed from: B4.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0168r implements InterfaceC9491h {

    /* JADX INFO: renamed from: a */
    private final AbstractC0165o f614a;

    /* JADX INFO: renamed from: b */
    private final String f615b;

    /* JADX INFO: renamed from: c */
    private final C9486c f616c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC9490g f617d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0169s f618e;

    C0168r(AbstractC0165o abstractC0165o, String str, C9486c c9486c, InterfaceC9490g interfaceC9490g, InterfaceC0169s interfaceC0169s) {
        this.f614a = abstractC0165o;
        this.f615b = str;
        this.f616c = c9486c;
        this.f617d = interfaceC9490g;
        this.f618e = interfaceC0169s;
    }

    @Override // p632z4.InterfaceC9491h
    /* JADX INFO: renamed from: a */
    public void mo689a(AbstractC9487d abstractC9487d) {
        m690c(abstractC9487d, new InterfaceC9493j() { // from class: B4.q
            @Override // p632z4.InterfaceC9493j
            /* JADX INFO: renamed from: a */
            public final void mo687a(Exception exc) {
                C0168r.m688b(exc);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m690c(AbstractC9487d abstractC9487d, InterfaceC9493j interfaceC9493j) {
        this.f618e.mo691a(AbstractC0164n.m681a().mo648e(this.f614a).mo646c(abstractC9487d).mo649f(this.f615b).mo647d(this.f617d).mo645b(this.f616c).mo644a(), interfaceC9493j);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m688b(Exception exc) {
    }
}
