package p177O8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0344E0;
import p046D9.AbstractC0473g;
import p141L8.InterfaceC1393e;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: O8.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1886z implements InterfaceC1393e {

    /* JADX INFO: renamed from: a */
    public static final a f6768a = new a(null);

    /* JADX INFO: renamed from: O8.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC9262k m7349a(InterfaceC1393e interfaceC1393e, AbstractC0344E0 typeSubstitution, AbstractC0473g kotlinTypeRefiner) {
            InterfaceC9262k interfaceC9262kMo2231x;
            Intrinsics.checkNotNullParameter(interfaceC1393e, "<this>");
            Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            AbstractC1886z abstractC1886z = interfaceC1393e instanceof AbstractC1886z ? (AbstractC1886z) interfaceC1393e : null;
            if (abstractC1886z != null && (interfaceC9262kMo2231x = abstractC1886z.mo2231x(typeSubstitution, kotlinTypeRefiner)) != null) {
                return interfaceC9262kMo2231x;
            }
            InterfaceC9262k interfaceC9262kMo5208w = interfaceC1393e.mo5208w(typeSubstitution);
            Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo5208w, "getMemberScope(...)");
            return interfaceC9262kMo5208w;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC9262k m7350b(InterfaceC1393e interfaceC1393e, AbstractC0473g kotlinTypeRefiner) {
            InterfaceC9262k interfaceC9262kMo223H;
            Intrinsics.checkNotNullParameter(interfaceC1393e, "<this>");
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            AbstractC1886z abstractC1886z = interfaceC1393e instanceof AbstractC1886z ? (AbstractC1886z) interfaceC1393e : null;
            if (abstractC1886z != null && (interfaceC9262kMo223H = abstractC1886z.mo223H(kotlinTypeRefiner)) != null) {
                return interfaceC9262kMo223H;
            }
            InterfaceC9262k interfaceC9262kMo5206B0 = interfaceC1393e.mo5206B0();
            Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo5206B0, "getUnsubstitutedMemberScope(...)");
            return interfaceC9262kMo5206B0;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: H */
    protected abstract InterfaceC9262k mo223H(AbstractC0473g abstractC0473g);

    /* JADX INFO: renamed from: x */
    protected abstract InterfaceC9262k mo2231x(AbstractC0344E0 abstractC0344E0, AbstractC0473g abstractC0473g);
}
