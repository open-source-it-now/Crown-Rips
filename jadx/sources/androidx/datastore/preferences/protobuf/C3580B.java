package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3580B implements InterfaceC3603Z {

    /* JADX INFO: renamed from: b */
    private static final InterfaceC3587I f14075b = new a();

    /* JADX INFO: renamed from: a */
    private final InterfaceC3587I f14076a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC3587I {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3587I
        /* JADX INFO: renamed from: a */
        public InterfaceC3586H mo14806a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3587I
        /* JADX INFO: renamed from: b */
        public boolean mo14807b(Class cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.B$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f14077a;

        static {
            int[] iArr = new int[EnumC3597T.values().length];
            f14077a = iArr;
            try {
                iArr[EnumC3597T.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.B$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements InterfaceC3587I {

        /* JADX INFO: renamed from: a */
        private InterfaceC3587I[] f14078a;

        c(InterfaceC3587I... interfaceC3587IArr) {
            this.f14078a = interfaceC3587IArr;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3587I
        /* JADX INFO: renamed from: a */
        public InterfaceC3586H mo14806a(Class cls) {
            for (InterfaceC3587I interfaceC3587I : this.f14078a) {
                if (interfaceC3587I.mo14807b(cls)) {
                    return interfaceC3587I.mo14806a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3587I
        /* JADX INFO: renamed from: b */
        public boolean mo14807b(Class cls) {
            for (InterfaceC3587I interfaceC3587I : this.f14078a) {
                if (interfaceC3587I.mo14807b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C3580B() {
        this(m14801c());
    }

    /* JADX INFO: renamed from: b */
    private static boolean m14800b(InterfaceC3586H interfaceC3586H) {
        return b.f14077a[interfaceC3586H.mo14839c().ordinal()] != 1;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC3587I m14801c() {
        return new c(C3634s.m15541c(), m14802d());
    }

    /* JADX INFO: renamed from: d */
    private static InterfaceC3587I m14802d() {
        if (C3598U.f14121d) {
            return f14075b;
        }
        try {
            return (InterfaceC3587I) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f14075b;
        }
    }

    /* JADX INFO: renamed from: e */
    private static InterfaceC3602Y m14803e(Class cls, InterfaceC3586H interfaceC3586H) {
        if (m14804f(cls)) {
            return C3591M.m14864N(cls, interfaceC3586H, AbstractC3595Q.m14926b(), AbstractC3579A.m14798b(), AbstractC3605a0.m14997K(), m14800b(interfaceC3586H) ? AbstractC3631p.m15513b() : null, AbstractC3585G.m14835b());
        }
        InterfaceC3593O interfaceC3593OM14925a = AbstractC3595Q.m14925a();
        AbstractC3629n abstractC3629nM15512a = null;
        InterfaceC3640y interfaceC3640yM14797a = AbstractC3579A.m14797a();
        AbstractC3615f0 abstractC3615f0M14996J = AbstractC3605a0.m14996J();
        if (m14800b(interfaceC3586H)) {
            abstractC3629nM15512a = AbstractC3631p.m15512a();
        }
        return C3591M.m14864N(cls, interfaceC3586H, interfaceC3593OM14925a, interfaceC3640yM14797a, abstractC3615f0M14996J, abstractC3629nM15512a, AbstractC3585G.m14834a());
    }

    /* JADX INFO: renamed from: f */
    private static boolean m14804f(Class cls) {
        return C3598U.f14121d || AbstractC3635t.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3603Z
    /* JADX INFO: renamed from: a */
    public InterfaceC3602Y mo14805a(Class cls) {
        AbstractC3605a0.m14993G(cls);
        InterfaceC3586H interfaceC3586HMo14806a = this.f14076a.mo14806a(cls);
        if (interfaceC3586HMo14806a.mo14837a()) {
            return m14804f(cls) ? C3592N.m14921l(AbstractC3605a0.m14997K(), AbstractC3631p.m15513b(), interfaceC3586HMo14806a.mo14838b()) : C3592N.m14921l(AbstractC3605a0.m14996J(), AbstractC3631p.m15512a(), interfaceC3586HMo14806a.mo14838b());
        }
        return m14803e(cls, interfaceC3586HMo14806a);
    }

    private C3580B(InterfaceC3587I interfaceC3587I) {
        this.f14076a = (InterfaceC3587I) AbstractC3636u.m15581b(interfaceC3587I, "messageInfoFactory");
    }
}
