package p015B2;

/* JADX INFO: renamed from: B2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0132c {
    /* JADX INFO: renamed from: a */
    public static boolean m532a(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    /* JADX INFO: renamed from: b */
    public static boolean m533b(char c10) {
        if (c10 < 'a' || c10 > 'z') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m534c(char c10) {
        return m533b(c10) || m532a(c10);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m535d(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        int i14;
        if (i11 >= charSequence.length() || (i14 = (i11 - i10) + 1) < i12 || i14 > i13) {
            return false;
        }
        while (i10 <= i11) {
            if (!m534c(charSequence.charAt(i10))) {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m536e(CharSequence charSequence, int i10, int i11) {
        return m535d(charSequence, i10, i11, 3, 8);
    }
}
