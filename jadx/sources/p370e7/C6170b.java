package p370e7;

import kotlin.jvm.internal.Intrinsics;
import p523q7.InterfaceC8764W;

/* JADX INFO: renamed from: e7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6170b {

    /* JADX INFO: renamed from: a */
    private final String f23540a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8764W f23541b;

    /* JADX INFO: renamed from: c */
    private AbstractC6175g f23542c;

    public C6170b(String name, InterfaceC8764W interfaceC8764W) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f23540a = name;
        this.f23541b = interfaceC8764W;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC6175g m26474a() {
        AbstractC6175g abstractC6175g = this.f23542c;
        if (abstractC6175g != null) {
            return abstractC6175g;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8764W m26475b() {
        return this.f23541b;
    }

    /* JADX INFO: renamed from: c */
    public final String m26476c() {
        return this.f23540a;
    }

    /* JADX INFO: renamed from: d */
    public final void m26477d(AbstractC6175g abstractC6175g) {
        this.f23542c = abstractC6175g;
    }
}
