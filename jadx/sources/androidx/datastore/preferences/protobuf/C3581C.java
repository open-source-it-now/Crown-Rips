package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3581C {

    /* JADX INFO: renamed from: a */
    private final a f14079a;

    /* JADX INFO: renamed from: b */
    private final Object f14080b;

    /* JADX INFO: renamed from: c */
    private final Object f14081c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.C$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC3625k0.b f14082a;

        /* JADX INFO: renamed from: b */
        public final Object f14083b;

        /* JADX INFO: renamed from: c */
        public final AbstractC3625k0.b f14084c;

        /* JADX INFO: renamed from: d */
        public final Object f14085d;

        public a(AbstractC3625k0.b bVar, Object obj, AbstractC3625k0.b bVar2, Object obj2) {
            this.f14082a = bVar;
            this.f14083b = obj;
            this.f14084c = bVar2;
            this.f14085d = obj2;
        }
    }

    private C3581C(AbstractC3625k0.b bVar, Object obj, AbstractC3625k0.b bVar2, Object obj2) {
        this.f14079a = new a(bVar, obj, bVar2, obj2);
        this.f14080b = obj;
        this.f14081c = obj2;
    }

    /* JADX INFO: renamed from: b */
    static int m14808b(a aVar, Object obj, Object obj2) {
        return C3632q.m15515b(aVar.f14082a, 1, obj) + C3632q.m15515b(aVar.f14084c, 2, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static C3581C m14809d(AbstractC3625k0.b bVar, Object obj, AbstractC3625k0.b bVar2, Object obj2) {
        return new C3581C(bVar, obj, bVar2, obj2);
    }

    /* JADX INFO: renamed from: e */
    static void m14810e(AbstractC3620i abstractC3620i, a aVar, Object obj, Object obj2) {
        C3632q.m15525u(abstractC3620i, aVar.f14082a, 1, obj);
        C3632q.m15525u(abstractC3620i, aVar.f14084c, 2, obj2);
    }

    /* JADX INFO: renamed from: a */
    public int m14811a(int i10, Object obj, Object obj2) {
        return AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(m14808b(this.f14079a, obj, obj2));
    }

    /* JADX INFO: renamed from: c */
    a m14812c() {
        return this.f14079a;
    }
}
