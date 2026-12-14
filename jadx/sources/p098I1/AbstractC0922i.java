package p098I1;

import java.util.Arrays;

/* JADX INFO: renamed from: I1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0922i {

    /* JADX INFO: renamed from: I1.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f2918a;

        /* JADX INFO: renamed from: b */
        private final C9522a f2919b;

        /* JADX INFO: renamed from: c */
        private C9522a f2920c;

        /* JADX INFO: renamed from: d */
        private boolean f2921d;

        /* JADX INFO: renamed from: I1.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static final class C9522a {

            /* JADX INFO: renamed from: a */
            String f2922a;

            /* JADX INFO: renamed from: b */
            Object f2923b;

            /* JADX INFO: renamed from: c */
            C9522a f2924c;

            private C9522a() {
            }
        }

        /* JADX INFO: renamed from: d */
        private C9522a m3491d() {
            C9522a c9522a = new C9522a();
            this.f2920c.f2924c = c9522a;
            this.f2920c = c9522a;
            return c9522a;
        }

        /* JADX INFO: renamed from: e */
        private a m3492e(String str, Object obj) {
            C9522a c9522aM3491d = m3491d();
            c9522aM3491d.f2923b = obj;
            c9522aM3491d.f2922a = (String) AbstractC0924k.m3502g(str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m3493a(String str, int i10) {
            return m3492e(str, String.valueOf(i10));
        }

        /* JADX INFO: renamed from: b */
        public a m3494b(String str, Object obj) {
            return m3492e(str, obj);
        }

        /* JADX INFO: renamed from: c */
        public a m3495c(String str, boolean z10) {
            return m3492e(str, String.valueOf(z10));
        }

        public String toString() {
            boolean z10 = this.f2921d;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f2918a);
            sb2.append('{');
            String str = "";
            for (C9522a c9522a = this.f2919b.f2924c; c9522a != null; c9522a = c9522a.f2924c) {
                Object obj = c9522a.f2923b;
                if (!z10 || obj != null) {
                    sb2.append(str);
                    String str2 = c9522a.f2922a;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        private a(String str) {
            C9522a c9522a = new C9522a();
            this.f2919b = c9522a;
            this.f2920c = c9522a;
            this.f2921d = false;
            this.f2918a = (String) AbstractC0924k.m3502g(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3489a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static a m3490b(Object obj) {
        return new a(obj.getClass().getSimpleName());
    }
}
