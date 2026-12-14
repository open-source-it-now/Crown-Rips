package p409h8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6755m {

    /* JADX INFO: renamed from: a */
    private final String f26747a;

    /* JADX INFO: renamed from: b */
    private final EnumC6764v f26748b;

    /* JADX INFO: renamed from: c */
    private final C6750h[] f26749c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6758p f26750d;

    /* JADX INFO: renamed from: e */
    private final int f26751e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6756n f26752f;

    /* JADX INFO: renamed from: g */
    private final boolean f26753g;

    /* JADX INFO: renamed from: h */
    private final boolean f26754h;

    /* JADX INFO: renamed from: i */
    private final boolean f26755i;

    public C6755m(String name, EnumC6764v visibility, C6750h[] annotations, InterfaceC6758p type, int i10, InterfaceC6756n accessor, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(accessor, "accessor");
        this.f26747a = name;
        this.f26748b = visibility;
        this.f26749c = annotations;
        this.f26750d = type;
        this.f26751e = i10;
        this.f26752f = accessor;
        this.f26753g = z10;
        this.f26754h = z11;
        this.f26755i = z12;
    }

    /* JADX INFO: renamed from: a */
    public final Object m29595a(Object obj) {
        return this.f26752f.mo26627a(obj, this.f26751e);
    }

    /* JADX INFO: renamed from: b */
    public final C6750h[] m29596b() {
        return this.f26749c;
    }

    /* JADX INFO: renamed from: c */
    public final String m29597c() {
        return this.f26747a;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC6758p m29598d() {
        return this.f26750d;
    }

    /* JADX INFO: renamed from: e */
    public final void m29599e(Object obj, Object obj2) {
        this.f26752f.mo26628b(obj, this.f26751e, obj2);
    }
}
