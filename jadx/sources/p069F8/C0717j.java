package p069F8;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1434z;
import p177O8.AbstractC1875o;

/* JADX INFO: renamed from: F8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0717j extends AbstractC1875o {

    /* JADX INFO: renamed from: a */
    private final AbstractC0700d0 f2330a;

    public C0717j(AbstractC0700d0 container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f2330a = container;
    }

    @Override // p177O8.AbstractC1875o, p141L8.InterfaceC1413o
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC0639A mo2887i(InterfaceC1434z descriptor, Unit data) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(data, "data");
        return new C0715i0(this.f2330a, descriptor);
    }

    @Override // p141L8.InterfaceC1413o
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public AbstractC0639A mo2886e(InterfaceC1384Z descriptor, Unit data) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(data, "data");
        int i10 = (descriptor.mo2274b0() != null ? 1 : 0) + (descriptor.mo2279h0() != null ? 1 : 0);
        if (descriptor.mo2276f0()) {
            if (i10 == 0) {
                return new C0721k0(this.f2330a, descriptor);
            }
            if (i10 == 1) {
                return new C0726m0(this.f2330a, descriptor);
            }
            if (i10 == 2) {
                return new C0730o0(this.f2330a, descriptor);
            }
        } else {
            if (i10 == 0) {
                return new C0642B0(this.f2330a, descriptor);
            }
            if (i10 == 1) {
                return new C0648E0(this.f2330a, descriptor);
            }
            if (i10 == 2) {
                return new C0654H0(this.f2330a, descriptor);
            }
        }
        throw new C0687Y0("Unsupported property: " + descriptor);
    }
}
