package p030C5;

/* JADX INFO: renamed from: C5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0315d {

    /* JADX INFO: renamed from: a */
    private static final int f1229a = m1196a();

    /* JADX INFO: renamed from: a */
    private static int m1196a() {
        return m1199d(System.getProperty("java.version"));
    }

    /* JADX INFO: renamed from: b */
    private static int m1197b(String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb2.append(cCharAt);
            }
            return Integer.parseInt(sb2.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m1198c() {
        return f1229a;
    }

    /* JADX INFO: renamed from: d */
    static int m1199d(String str) {
        int iM1201f = m1201f(str);
        if (iM1201f == -1) {
            iM1201f = m1197b(str);
        }
        if (iM1201f == -1) {
            return 6;
        }
        return iM1201f;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m1200e() {
        return f1229a >= 9;
    }

    /* JADX INFO: renamed from: f */
    private static int m1201f(String str) {
        try {
            String[] strArrSplit = str.split("[._]");
            int i10 = Integer.parseInt(strArrSplit[0]);
            return (i10 != 1 || strArrSplit.length <= 1) ? i10 : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
