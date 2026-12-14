package p586v9;

/* JADX INFO: renamed from: v9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9254c {

    /* JADX INFO: renamed from: v9.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC9254c {

        /* JADX INFO: renamed from: a */
        public static final a f34782a = new a();

        /* JADX INFO: renamed from: b */
        private static final int f34783b;

        static {
            C9255d.a aVar = C9255d.f34785c;
            f34783b = (~(aVar.m39722i() | aVar.m39717d())) & aVar.m39715b();
        }

        private a() {
        }

        @Override // p586v9.AbstractC9254c
        /* JADX INFO: renamed from: a */
        public int mo39698a() {
            return f34783b;
        }
    }

    /* JADX INFO: renamed from: v9.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC9254c {

        /* JADX INFO: renamed from: a */
        public static final b f34784a = new b();

        private b() {
        }

        @Override // p586v9.AbstractC9254c
        /* JADX INFO: renamed from: a */
        public int mo39698a() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo39698a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
