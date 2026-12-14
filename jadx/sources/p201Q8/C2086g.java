package p201Q8;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import p105I8.C0995o;
import p336b9.InterfaceC4019g;
import p359d9.InterfaceC6078v;
import p410h9.C6768c;
import p449k9.C7918b;
import p449k9.C7919c;
import p637z9.C9506a;
import p637z9.C9509d;

/* JADX INFO: renamed from: Q8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2086g implements InterfaceC6078v {

    /* JADX INFO: renamed from: a */
    private final ClassLoader f7216a;

    /* JADX INFO: renamed from: b */
    private final C9509d f7217b;

    public C2086g(ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f7216a = classLoader;
        this.f7217b = new C9509d();
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC6078v.a m8086d(String str) {
        C2085f c2085fM8085a;
        Class clsM8078a = AbstractC2084e.m8078a(this.f7216a, str);
        if (clsM8078a == null || (c2085fM8085a = C2085f.f7213c.m8085a(clsM8078a)) == null) {
            return null;
        }
        return new InterfaceC6078v.a.C9593a(c2085fM8085a, null, 2, null);
    }

    @Override // p359d9.InterfaceC6078v
    /* JADX INFO: renamed from: a */
    public InterfaceC6078v.a mo8087a(C7918b classId, C6768c metadataVersion) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return m8086d(AbstractC2087h.m8091b(classId));
    }

    @Override // p359d9.InterfaceC6078v
    /* JADX INFO: renamed from: b */
    public InterfaceC6078v.a mo8088b(InterfaceC4019g javaClass, C6768c metadataVersion) {
        String strM34147a;
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        C7919c c7919cMo8319d = javaClass.mo8319d();
        if (c7919cMo8319d == null || (strM34147a = c7919cMo8319d.m34147a()) == null) {
            return null;
        }
        return m8086d(strM34147a);
    }

    @Override // p624y9.InterfaceC9415A
    /* JADX INFO: renamed from: c */
    public InputStream mo8089c(C7919c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        if (packageFqName.m34154h(C0995o.f3137z)) {
            return this.f7217b.m40379a(C9506a.f35494r.m40375r(packageFqName));
        }
        return null;
    }
}
