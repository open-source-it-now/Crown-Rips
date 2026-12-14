package p153M8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;

/* JADX INFO: renamed from: M8.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1556p implements InterfaceC1548h {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1548h f5163a;

    /* JADX INFO: renamed from: b */
    private final boolean f5164b;

    /* JADX INFO: renamed from: c */
    private final Function1 f5165c;

    public C1556p(InterfaceC1548h delegate, boolean z10, Function1 fqNameFilter) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
        this.f5163a = delegate;
        this.f5164b = z10;
        this.f5165c = fqNameFilter;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m5847a(InterfaceC1543c interfaceC1543c) {
        C7919c c7919cMo5825d = interfaceC1543c.mo5825d();
        return c7919cMo5825d != null && ((Boolean) this.f5165c.invoke(c7919cMo5825d)).booleanValue();
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: C0 */
    public boolean mo188C0(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (((Boolean) this.f5165c.invoke(fqName)).booleanValue()) {
            return this.f5163a.mo188C0(fqName);
        }
        return false;
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: c */
    public InterfaceC1543c mo189c(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (((Boolean) this.f5165c.invoke(fqName)).booleanValue()) {
            return this.f5163a.mo189c(fqName);
        }
        return null;
    }

    @Override // p153M8.InterfaceC1548h
    public boolean isEmpty() {
        boolean z10;
        InterfaceC1548h interfaceC1548h = this.f5163a;
        if (!(interfaceC1548h instanceof Collection) || !((Collection) interfaceC1548h).isEmpty()) {
            Iterator it = interfaceC1548h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (m5847a((InterfaceC1543c) it.next())) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (this.f5164b) {
            return !z10;
        }
        return z10;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        InterfaceC1548h interfaceC1548h = this.f5163a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : interfaceC1548h) {
            if (m5847a((InterfaceC1543c) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1556p(InterfaceC1548h delegate, Function1 fqNameFilter) {
        this(delegate, false, fqNameFilter);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
    }
}
