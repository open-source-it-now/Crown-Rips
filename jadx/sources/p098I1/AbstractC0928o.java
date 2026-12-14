package p098I1;

/* JADX INFO: renamed from: I1.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0928o {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0927n f2925a = new b();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0927n f2926b = new c();

    /* JADX INFO: renamed from: c */
    public static final InterfaceC0927n f2927c = new d();

    /* JADX INFO: renamed from: I1.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC0927n {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f2928a;

        a(Object obj) {
            this.f2928a = obj;
        }

        @Override // p098I1.InterfaceC0927n
        public Object get() {
            return this.f2928a;
        }
    }

    /* JADX INFO: renamed from: I1.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC0927n {
        b() {
        }

        @Override // p098I1.InterfaceC0927n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: I1.o$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements InterfaceC0927n {
        c() {
        }

        @Override // p098I1.InterfaceC0927n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: I1.o$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements InterfaceC0927n {
        d() {
        }

        @Override // p098I1.InterfaceC0927n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String get() {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0927n m3510a(Object obj) {
        return new a(obj);
    }
}
