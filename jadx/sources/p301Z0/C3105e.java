package p301Z0;

import java.util.List;
import p253V0.AbstractC2617a;
import p253V0.C2626j;
import p253V0.C2627k;
import p391g1.C6643a;

/* JADX INFO: renamed from: Z0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3105e implements InterfaceC3115o {

    /* JADX INFO: renamed from: a */
    private final List f11109a;

    public C3105e(List list) {
        this.f11109a = list;
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: k */
    public boolean mo12122k() {
        return this.f11109a.size() == 1 && ((C6643a) this.f11109a.get(0)).m29053i();
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: l */
    public AbstractC2617a mo12123l() {
        return ((C6643a) this.f11109a.get(0)).m29053i() ? new C2627k(this.f11109a) : new C2626j(this.f11109a);
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: m */
    public List mo12124m() {
        return this.f11109a;
    }
}
