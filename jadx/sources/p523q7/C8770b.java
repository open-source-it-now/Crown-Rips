package p523q7;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.InterfaceC6298b;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p462l8.AbstractC8202g;
import p535r7.C8884d;

/* JADX INFO: renamed from: q7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8770b {

    /* JADX INFO: renamed from: a */
    private final C8884d f32840a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8764W f32841b;

    /* JADX INFO: renamed from: c */
    private final Lazy f32842c;

    public C8770b(C8884d typeDescriptor, InterfaceC8764W interfaceC8764W) {
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.f32840a = typeDescriptor;
        this.f32841b = interfaceC8764W;
        this.f32842c = AbstractC8202g.m35228a(new Function0() { // from class: q7.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8770b.m37548d(this.f32838a);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m37547c(C8770b c8770b, Object obj, C2676d c2676d, boolean z10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            c2676d = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return c8770b.m37550b(obj, c2676d, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC6298b m37548d(C8770b c8770b) {
        InterfaceC6298b interfaceC6298bMo37518a;
        InterfaceC8764W interfaceC8764W = c8770b.f32841b;
        return (interfaceC8764W == null || (interfaceC6298bMo37518a = interfaceC8764W.mo37518a(c8770b.f32840a)) == null) ? C8765X.f32817a.mo37518a(c8770b.f32840a) : interfaceC6298bMo37518a;
    }

    /* JADX INFO: renamed from: e */
    private final InterfaceC6298b m37549e() {
        return (InterfaceC6298b) this.f32842c.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final Object m37550b(Object obj, C2676d c2676d, boolean z10) {
        return (z10 || !m37549e().mo26961b() || (obj instanceof Dynamic)) ? m37549e().mo26960a(obj, c2676d, z10) : obj;
    }

    /* JADX INFO: renamed from: f */
    public final ExpectedType m37551f() {
        return m37549e().mo26963c();
    }

    /* JADX INFO: renamed from: g */
    public final C8884d m37552g() {
        return this.f32840a;
    }

    public /* synthetic */ C8770b(C8884d c8884d, InterfaceC8764W interfaceC8764W, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c8884d, (i10 & 2) != 0 ? null : interfaceC8764W);
    }
}
