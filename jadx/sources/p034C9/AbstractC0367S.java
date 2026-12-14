package p034C9;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p046D9.AbstractC0473g;
import p046D9.C0486t;
import p082G9.InterfaceC0830i;
import p153M8.InterfaceC1541a;
import p153M8.InterfaceC1548h;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.S */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0367S implements InterfaceC1541a, InterfaceC0830i {

    /* JADX INFO: renamed from: a */
    private int f1352a;

    public /* synthetic */ AbstractC0367S(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: I0 */
    private final int m1401I0() {
        return AbstractC0371W.m1420a(this) ? super.hashCode() : (((mo1242L0().hashCode() * 31) + mo1240J0().hashCode()) * 31) + (mo1243M0() ? 1 : 0);
    }

    /* JADX INFO: renamed from: J0 */
    public abstract List mo1240J0();

    /* JADX INFO: renamed from: K0 */
    public abstract C0410r0 mo1241K0();

    /* JADX INFO: renamed from: L0 */
    public abstract InterfaceC0418v0 mo1242L0();

    /* JADX INFO: renamed from: M0 */
    public abstract boolean mo1243M0();

    /* JADX INFO: renamed from: N0 */
    public abstract AbstractC0367S mo1244N0(AbstractC0473g abstractC0473g);

    /* JADX INFO: renamed from: O0 */
    public abstract AbstractC0360M0 mo1379O0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0367S)) {
            return false;
        }
        AbstractC0367S abstractC0367S = (AbstractC0367S) obj;
        return mo1243M0() == abstractC0367S.mo1243M0() && C0486t.f1586a.m1979a(mo1379O0(), abstractC0367S.mo1379O0());
    }

    @Override // p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        return AbstractC0413t.m1566a(mo1241K0());
    }

    public final int hashCode() {
        int i10 = this.f1352a;
        if (i10 != 0) {
            return i10;
        }
        int iM1401I0 = m1401I0();
        this.f1352a = iM1401I0;
        return iM1401I0;
    }

    /* JADX INFO: renamed from: p */
    public abstract InterfaceC9262k mo1249p();

    private AbstractC0367S() {
    }
}
