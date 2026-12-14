package p129K8;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p141L8.AbstractC1423t;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p153M8.InterfaceC1548h;
import p177O8.C1851O;
import p449k9.C7922f;
import p550s9.AbstractC9005e;
import p586v9.AbstractC9257f;

/* JADX INFO: renamed from: K8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1247a extends AbstractC9257f {

    /* JADX INFO: renamed from: e */
    public static final a f4094e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C7922f f4095f;

    /* JADX INFO: renamed from: K8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C7922f m4672a() {
            return C1247a.f4095f;
        }

        private a() {
        }
    }

    static {
        C7922f c7922fM34180f = C7922f.m34180f("clone");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        f4095f = c7922fM34180f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1247a(InterfaceC0205n storageManager, InterfaceC1393e containingClass) {
        super(storageManager, containingClass);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
    }

    @Override // p586v9.AbstractC9257f
    /* JADX INFO: renamed from: j */
    protected List mo2777j() {
        C1851O c1851oM7176j1 = C1851O.m7176j1(m39729m(), InterfaceC1548h.f5150g.m5836b(), f4095f, InterfaceC1387b.a.DECLARATION, InterfaceC1400h0.f4611a);
        c1851oM7176j1.mo7178P0(null, m39729m().mo5207H0(), CollectionsKt.m34527m(), CollectionsKt.m34527m(), CollectionsKt.m34527m(), AbstractC9005e.m38595m(m39729m()).m3781i(), EnumC1364E.OPEN, AbstractC1423t.f4621c);
        return CollectionsKt.m34519e(c1851oM7176j1);
    }
}
