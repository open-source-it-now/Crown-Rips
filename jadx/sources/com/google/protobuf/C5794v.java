package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5794v implements InterfaceC5761T {

    /* JADX INFO: renamed from: b */
    private static final InterfaceC5745C f22402b = new a();

    /* JADX INFO: renamed from: a */
    private final InterfaceC5745C f22403a;

    /* JADX INFO: renamed from: com.google.protobuf.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC5745C {
        a() {
        }

        @Override // com.google.protobuf.InterfaceC5745C
        /* JADX INFO: renamed from: a */
        public InterfaceC5744B mo24491a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.InterfaceC5745C
        /* JADX INFO: renamed from: b */
        public boolean mo24492b(Class cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.v$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22404a;

        static {
            int[] iArr = new int[EnumC5755M.values().length];
            f22404a = iArr;
            try {
                iArr[EnumC5755M.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.v$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements InterfaceC5745C {

        /* JADX INFO: renamed from: a */
        private InterfaceC5745C[] f22405a;

        c(InterfaceC5745C... interfaceC5745CArr) {
            this.f22405a = interfaceC5745CArr;
        }

        @Override // com.google.protobuf.InterfaceC5745C
        /* JADX INFO: renamed from: a */
        public InterfaceC5744B mo24491a(Class cls) {
            for (InterfaceC5745C interfaceC5745C : this.f22405a) {
                if (interfaceC5745C.mo24492b(cls)) {
                    return interfaceC5745C.mo24491a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.protobuf.InterfaceC5745C
        /* JADX INFO: renamed from: b */
        public boolean mo24492b(Class cls) {
            for (InterfaceC5745C interfaceC5745C : this.f22405a) {
                if (interfaceC5745C.mo24492b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C5794v() {
        this(m24992c());
    }

    /* JADX INFO: renamed from: b */
    private static boolean m24991b(InterfaceC5744B interfaceC5744B) {
        return b.f22404a[interfaceC5744B.mo24490c().ordinal()] != 1;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC5745C m24992c() {
        return new c(C5787o.m24922c(), m24993d());
    }

    /* JADX INFO: renamed from: d */
    private static InterfaceC5745C m24993d() {
        try {
            return (InterfaceC5745C) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f22402b;
        }
    }

    /* JADX INFO: renamed from: e */
    private static InterfaceC5760S m24994e(Class cls, InterfaceC5744B interfaceC5744B) {
        if (AbstractC5788p.class.isAssignableFrom(cls)) {
            return m24991b(interfaceC5744B) ? C5749G.m24507F(cls, interfaceC5744B, AbstractC5753K.m24562b(), AbstractC5793u.m24984b(), AbstractC5762U.m24628l(), AbstractC5785m.m24916b(), AbstractC5743A.m24486b()) : C5749G.m24507F(cls, interfaceC5744B, AbstractC5753K.m24562b(), AbstractC5793u.m24984b(), AbstractC5762U.m24628l(), null, AbstractC5743A.m24486b());
        }
        return m24991b(interfaceC5744B) ? C5749G.m24507F(cls, interfaceC5744B, AbstractC5753K.m24561a(), AbstractC5793u.m24983a(), AbstractC5762U.m24627k(), AbstractC5785m.m24915a(), AbstractC5743A.m24485a()) : C5749G.m24507F(cls, interfaceC5744B, AbstractC5753K.m24561a(), AbstractC5793u.m24983a(), AbstractC5762U.m24627k(), null, AbstractC5743A.m24485a());
    }

    @Override // com.google.protobuf.InterfaceC5761T
    /* JADX INFO: renamed from: a */
    public InterfaceC5760S mo24616a(Class cls) {
        AbstractC5762U.m24624h(cls);
        InterfaceC5744B interfaceC5744BMo24491a = this.f22403a.mo24491a(cls);
        if (interfaceC5744BMo24491a.mo24488a()) {
            return AbstractC5788p.class.isAssignableFrom(cls) ? C5750H.m24558i(AbstractC5762U.m24628l(), AbstractC5785m.m24916b(), interfaceC5744BMo24491a.mo24489b()) : C5750H.m24558i(AbstractC5762U.m24627k(), AbstractC5785m.m24915a(), interfaceC5744BMo24491a.mo24489b());
        }
        return m24994e(cls, interfaceC5744BMo24491a);
    }

    private C5794v(InterfaceC5745C interfaceC5745C) {
        this.f22403a = (InterfaceC5745C) AbstractC5789q.m24955b(interfaceC5745C, "messageInfoFactory");
    }
}
