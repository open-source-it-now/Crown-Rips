package p034C9;

import java.io.IOException;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt;
import p082G9.InterfaceC0832k;
import p082G9.InterfaceC0833l;
import p153M8.InterfaceC1543c;
import p486n9.AbstractC8369n;

/* JADX INFO: renamed from: C9.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0382d0 extends AbstractC0360M0 implements InterfaceC0832k, InterfaceC0833l {
    public AbstractC0382d0() {
        super(null);
    }

    /* JADX INFO: renamed from: S0 */
    public abstract AbstractC0382d0 mo1264S0(boolean z10);

    /* JADX INFO: renamed from: T0 */
    public abstract AbstractC0382d0 mo1265T0(C0410r0 c0410r0);

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            StringsKt.m35004m(sb2, "[", AbstractC8369n.m35958O(AbstractC8369n.f31653k, (InterfaceC1543c) it.next(), null, 2, null), "] ");
        }
        sb2.append(mo1242L0());
        if (!mo1240J0().isEmpty()) {
            CollectionsKt___CollectionsKt.m34294p0(mo1240J0(), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "<", (124 & 8) == 0 ? ">" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        if (mo1243M0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }
}
