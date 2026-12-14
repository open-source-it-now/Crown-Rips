package p359d9;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p010A9.EnumC0079r;
import p010A9.InterfaceC0080s;
import p141L8.InterfaceC1402i0;
import p386f9.C6518m;
import p410h9.AbstractC6771f;
import p410h9.InterfaceC6769d;
import p423i9.AbstractC6878a;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p474m9.AbstractC8296i;
import p561t9.C9061d;
import p624y9.C9464y;

/* JADX INFO: renamed from: d9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6074r implements InterfaceC0080s {

    /* JADX INFO: renamed from: b */
    private final C9061d f22998b;

    /* JADX INFO: renamed from: c */
    private final C9061d f22999c;

    /* JADX INFO: renamed from: d */
    private final C9464y f23000d;

    /* JADX INFO: renamed from: e */
    private final boolean f23001e;

    /* JADX INFO: renamed from: f */
    private final EnumC0079r f23002f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC6080x f23003g;

    /* JADX INFO: renamed from: h */
    private final String f23004h;

    public C6074r(C9061d className, C9061d c9061d, C6518m packageProto, InterfaceC6769d nameResolver, C9464y c9464y, boolean z10, EnumC0079r abiStability, InterfaceC6080x interfaceC6080x) {
        String string;
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(packageProto, "packageProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        this.f22998b = className;
        this.f22999c = c9061d;
        this.f23000d = c9464y;
        this.f23001e = z10;
        this.f23002f = abiStability;
        this.f23003g = interfaceC6080x;
        AbstractC8296i.f packageModuleName = AbstractC6878a.f27202m;
        Intrinsics.checkNotNullExpressionValue(packageModuleName, "packageModuleName");
        Integer num = (Integer) AbstractC6771f.m29646a(packageProto, packageModuleName);
        this.f23004h = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // p141L8.InterfaceC1400h0
    /* JADX INFO: renamed from: a */
    public InterfaceC1402i0 mo5219a() {
        InterfaceC1402i0 NO_SOURCE_FILE = InterfaceC1402i0.f4612a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // p010A9.InterfaceC0080s
    /* JADX INFO: renamed from: c */
    public String mo283c() {
        return "Class '" + m25765d().m34135a().m34147a() + '\'';
    }

    /* JADX INFO: renamed from: d */
    public final C7918b m25765d() {
        C7919c c7919cM38821g = m25766e().m38821g();
        Intrinsics.checkNotNullExpressionValue(c7919cM38821g, "getPackageFqName(...)");
        return new C7918b(c7919cM38821g, m25769h());
    }

    /* JADX INFO: renamed from: e */
    public C9061d m25766e() {
        return this.f22998b;
    }

    /* JADX INFO: renamed from: f */
    public C9061d m25767f() {
        return this.f22999c;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC6080x m25768g() {
        return this.f23003g;
    }

    /* JADX INFO: renamed from: h */
    public final C7922f m25769h() {
        String strM38820f = m25766e().m38820f();
        Intrinsics.checkNotNullExpressionValue(strM38820f, "getInternalName(...)");
        C7922f c7922fM34180f = C7922f.m34180f(StringsKt.m34873U0(strM38820f, '/', null, 2, null));
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return c7922fM34180f;
    }

    public String toString() {
        return C6074r.class.getSimpleName() + ": " + m25766e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6074r(InterfaceC6080x kotlinClass, C6518m packageProto, InterfaceC6769d nameResolver, C9464y c9464y, boolean z10, EnumC0079r abiStability) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        Intrinsics.checkNotNullParameter(packageProto, "packageProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        C9061d c9061dM38815b = C9061d.m38815b(kotlinClass.mo8084g());
        Intrinsics.checkNotNullExpressionValue(c9061dM38815b, "byClassId(...)");
        String strM26559e = kotlinClass.mo8082d().m26559e();
        C9061d c9061dM38817d = null;
        if (strM26559e != null && strM26559e.length() > 0) {
            c9061dM38817d = C9061d.m38817d(strM26559e);
        }
        this(c9061dM38815b, c9061dM38817d, packageProto, nameResolver, c9464y, z10, abiStability, kotlinClass);
    }
}
