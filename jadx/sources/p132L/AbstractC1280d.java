package p132L;

import java.util.Locale;

/* JADX INFO: renamed from: L.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1280d {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1279c f4238a = new e(null, false);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1279c f4239b = new e(null, true);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1279c f4240c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1279c f4241d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC1279c f4242e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC1279c f4243f;

    /* JADX INFO: renamed from: L.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements c {

        /* JADX INFO: renamed from: b */
        static final a f4244b = new a(true);

        /* JADX INFO: renamed from: a */
        private final boolean f4245a;

        private a(boolean z10) {
            this.f4245a = z10;
        }

        @Override // p132L.AbstractC1280d.c
        /* JADX INFO: renamed from: a */
        public int mo4819a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iM4817a = AbstractC1280d.m4817a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iM4817a != 0) {
                    if (iM4817a != 1) {
                        continue;
                    } else if (!this.f4245a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.f4245a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f4245a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: renamed from: L.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements c {

        /* JADX INFO: renamed from: a */
        static final b f4246a = new b();

        private b() {
        }

        @Override // p132L.AbstractC1280d.c
        /* JADX INFO: renamed from: a */
        public int mo4819a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iM4818b = 2;
            while (i10 < i12 && iM4818b == 2) {
                iM4818b = AbstractC1280d.m4818b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iM4818b;
        }
    }

    /* JADX INFO: renamed from: L.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface c {
        /* JADX INFO: renamed from: a */
        int mo4819a(CharSequence charSequence, int i10, int i11);
    }

    /* JADX INFO: renamed from: L.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class d implements InterfaceC1279c {

        /* JADX INFO: renamed from: a */
        private final c f4247a;

        d(c cVar) {
            this.f4247a = cVar;
        }

        /* JADX INFO: renamed from: b */
        private boolean m4820b(CharSequence charSequence, int i10, int i11) {
            int iMo4819a = this.f4247a.mo4819a(charSequence, i10, i11);
            if (iMo4819a == 0) {
                return true;
            }
            if (iMo4819a != 1) {
                return mo4821a();
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        protected abstract boolean mo4821a();

        @Override // p132L.InterfaceC1279c
        public boolean isRtl(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f4247a == null ? mo4821a() : m4820b(charSequence, i10, i11);
        }
    }

    /* JADX INFO: renamed from: L.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e extends d {

        /* JADX INFO: renamed from: b */
        private final boolean f4248b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f4248b = z10;
        }

        @Override // p132L.AbstractC1280d.d
        /* JADX INFO: renamed from: a */
        protected boolean mo4821a() {
            return this.f4248b;
        }
    }

    /* JADX INFO: renamed from: L.d$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class f extends d {

        /* JADX INFO: renamed from: b */
        static final f f4249b = new f();

        f() {
            super(null);
        }

        @Override // p132L.AbstractC1280d.d
        /* JADX INFO: renamed from: a */
        protected boolean mo4821a() {
            return AbstractC1281e.m4822a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f4246a;
        f4240c = new e(bVar, false);
        f4241d = new e(bVar, true);
        f4242e = new e(a.f4244b, false);
        f4243f = f.f4249b;
    }

    /* JADX INFO: renamed from: a */
    static int m4817a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    static int m4818b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
