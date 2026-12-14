package p546s5;

/* JADX INFO: renamed from: s5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8974c {

    /* JADX INFO: renamed from: s5.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class a extends AbstractC8974c {
        a() {
        }
    }

    /* JADX INFO: renamed from: s5.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends a {

        /* JADX INFO: renamed from: a */
        private final char f33711a;

        b(char c10) {
            this.f33711a = c10;
        }

        @Override // p546s5.AbstractC8974c
        /* JADX INFO: renamed from: d */
        public boolean mo38470d(char c10) {
            return c10 == this.f33711a;
        }

        public String toString() {
            String strM38468f = AbstractC8974c.m38468f(this.f33711a);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM38468f).length() + 18);
            sb2.append("CharMatcher.is('");
            sb2.append(strM38468f);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: s5.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class c extends a {

        /* JADX INFO: renamed from: a */
        private final String f33712a;

        c(String str) {
            this.f33712a = (String) AbstractC8985n.m38504j(str);
        }

        public final String toString() {
            return this.f33712a;
        }
    }

    /* JADX INFO: renamed from: s5.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends c {

        /* JADX INFO: renamed from: b */
        static final d f33713b = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // p546s5.AbstractC8974c
        /* JADX INFO: renamed from: b */
        public int mo38469b(CharSequence charSequence, int i10) {
            AbstractC8985n.m38507m(i10, charSequence.length());
            return -1;
        }

        @Override // p546s5.AbstractC8974c
        /* JADX INFO: renamed from: d */
        public boolean mo38470d(char c10) {
            return false;
        }
    }

    protected AbstractC8974c() {
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC8974c m38466c(char c10) {
        return new b(c10);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC8974c m38467e() {
        return d.f33713b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static String m38468f(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* JADX INFO: renamed from: b */
    public int mo38469b(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        AbstractC8985n.m38507m(i10, length);
        while (i10 < length) {
            if (mo38470d(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo38470d(char c10);
}
