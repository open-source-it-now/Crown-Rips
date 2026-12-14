package p213R8;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4010B;
import p449k9.C7919c;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2175G extends AbstractC2197u implements InterfaceC4010B {

    /* JADX INFO: renamed from: a */
    private final AbstractC2173E f7345a;

    /* JADX INFO: renamed from: b */
    private final Annotation[] f7346b;

    /* JADX INFO: renamed from: c */
    private final String f7347c;

    /* JADX INFO: renamed from: d */
    private final boolean f7348d;

    public C2175G(AbstractC2173E type, Annotation[] reflectAnnotations, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reflectAnnotations, "reflectAnnotations");
        this.f7345a = type;
        this.f7346b = reflectAnnotations;
        this.f7347c = str;
        this.f7348d = z10;
    }

    @Override // p336b9.InterfaceC4010B
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public AbstractC2173E getType() {
        return this.f7345a;
    }

    @Override // p336b9.InterfaceC4010B
    /* JADX INFO: renamed from: a */
    public boolean mo8247a() {
        return this.f7348d;
    }

    @Override // p336b9.InterfaceC4010B
    public C7922f getName() {
        String str = this.f7347c;
        if (str != null) {
            return C7922f.m34179e(str);
        }
        return null;
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C2175G.class.getName());
        sb2.append(": ");
        sb2.append(mo8247a() ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(getType());
        return sb2.toString();
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public C2183g mo8235c(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return AbstractC2187k.m8293a(this.f7346b, fqName);
    }

    @Override // p336b9.InterfaceC4016d
    public List getAnnotations() {
        return AbstractC2187k.m8294b(this.f7346b);
    }
}
