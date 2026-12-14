package p201Q8;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p213R8.C2170B;
import p213R8.C2193q;
import p249U8.InterfaceC2561u;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4033u;
import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: Q8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2083d implements InterfaceC2561u {

    /* JADX INFO: renamed from: a */
    private final ClassLoader f7212a;

    public C2083d(ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f7212a = classLoader;
    }

    @Override // p249U8.InterfaceC2561u
    /* JADX INFO: renamed from: a */
    public InterfaceC4019g mo8075a(InterfaceC2561u.a request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C7918b c7918bM9970a = request.m9970a();
        C7919c c7919cM34139f = c7918bM9970a.m34139f();
        String strD = StringsKt.m35008D(c7918bM9970a.m34140g().m34147a(), '.', '$', false, 4, null);
        if (!c7919cM34139f.m34149c()) {
            strD = c7919cM34139f.m34147a() + '.' + strD;
        }
        Class clsM8078a = AbstractC2084e.m8078a(this.f7212a, strD);
        if (clsM8078a != null) {
            return new C2193q(clsM8078a);
        }
        return null;
    }

    @Override // p249U8.InterfaceC2561u
    /* JADX INFO: renamed from: b */
    public Set mo8076b(C7919c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return null;
    }

    @Override // p249U8.InterfaceC2561u
    /* JADX INFO: renamed from: c */
    public InterfaceC4033u mo8077c(C7919c fqName, boolean z10) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return new C2170B(fqName);
    }
}
