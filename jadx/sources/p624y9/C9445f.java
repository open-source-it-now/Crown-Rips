package p624y9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p153M8.InterfaceC1543c;
import p386f9.C6507b;
import p386f9.C6520o;
import p410h9.AbstractC6771f;
import p410h9.InterfaceC6769d;
import p525q9.AbstractC8814g;
import p611x9.AbstractC9357a;

/* JADX INFO: renamed from: y9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9445f extends AbstractC9440a implements InterfaceC9444e {

    /* JADX INFO: renamed from: b */
    private final C9446g f35366b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9445f(InterfaceC1367H module, C1372M notFoundClasses, AbstractC9357a protocol) {
        super(protocol);
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.f35366b = new C9446g(module, notFoundClasses);
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public InterfaceC1543c mo25691g(C6507b proto, InterfaceC6769d nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        return this.f35366b.m40169a(proto, nameResolver);
    }

    @Override // p624y9.InterfaceC9444e
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC8814g mo25675d(AbstractC9428N container, C6520o proto, AbstractC0367S expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return null;
    }

    @Override // p624y9.InterfaceC9444e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC8814g mo25674b(AbstractC9428N container, C6520o proto, AbstractC0367S expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        C6507b.b.c cVar = (C6507b.b.c) AbstractC6771f.m29646a(proto, m40153m().m39888b());
        if (cVar == null) {
            return null;
        }
        return this.f35366b.m40170f(expectedType, cVar, container.m40109b());
    }
}
