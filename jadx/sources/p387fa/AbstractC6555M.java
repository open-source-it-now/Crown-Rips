package p387fa;

/* JADX INFO: renamed from: fa.M */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6555M {
    /* JADX INFO: renamed from: a */
    static AbstractC6543G m28879a(AbstractC6543G abstractC6543G) {
        return m28880b(abstractC6543G, 128);
    }

    /* JADX INFO: renamed from: b */
    static AbstractC6543G m28880b(AbstractC6543G abstractC6543G, int i10) {
        if (abstractC6543G.m28861H(i10)) {
            return abstractC6543G;
        }
        throw new IllegalStateException("Expected " + m28881c(i10) + " tag but found " + m28882d(abstractC6543G));
    }

    /* JADX INFO: renamed from: c */
    public static String m28881c(int i10) {
        if (i10 == 64) {
            return "APPLICATION";
        }
        if (i10 != 128) {
            return i10 != 192 ? "UNIVERSAL" : "PRIVATE";
        }
        return "CONTEXT";
    }

    /* JADX INFO: renamed from: d */
    public static String m28882d(AbstractC6543G abstractC6543G) {
        return m28881c(abstractC6543G.m28859E());
    }

    /* JADX INFO: renamed from: e */
    public static String m28883e(int i10, int i11) {
        StringBuilder sb2;
        String str;
        if (i10 == 64) {
            sb2 = new StringBuilder();
            str = "[APPLICATION ";
        } else if (i10 == 128) {
            sb2 = new StringBuilder();
            str = "[CONTEXT ";
        } else if (i10 != 192) {
            sb2 = new StringBuilder();
            str = "[UNIVERSAL ";
        } else {
            sb2 = new StringBuilder();
            str = "[PRIVATE ";
        }
        sb2.append(str);
        sb2.append(i11);
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static String m28884f(AbstractC6543G abstractC6543G) {
        return m28883e(abstractC6543G.m28859E(), abstractC6543G.m28860G());
    }
}
