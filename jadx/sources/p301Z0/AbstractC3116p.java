package p301Z0;

import java.util.Arrays;
import java.util.List;
import p391g1.C6643a;

/* JADX INFO: renamed from: Z0.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3116p implements InterfaceC3115o {

    /* JADX INFO: renamed from: a */
    final List f11136a;

    AbstractC3116p(List list) {
        this.f11136a = list;
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: k */
    public boolean mo12122k() {
        return this.f11136a.isEmpty() || (this.f11136a.size() == 1 && ((C6643a) this.f11136a.get(0)).m29053i());
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: m */
    public List mo12124m() {
        return this.f11136a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f11136a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f11136a.toArray()));
        }
        return sb2.toString();
    }
}
