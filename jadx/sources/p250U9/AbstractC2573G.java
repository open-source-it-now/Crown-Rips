package p250U9;

/* JADX INFO: renamed from: U9.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC2573G {

    /* JADX INFO: renamed from: a */
    private static final int f9147a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static final int m10010a() {
        return f9147a;
    }

    /* JADX INFO: renamed from: b */
    public static final String m10011b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
