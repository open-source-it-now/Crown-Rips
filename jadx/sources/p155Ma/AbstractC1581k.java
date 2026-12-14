package p155Ma;

/* JADX INFO: renamed from: Ma.k */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1581k {
    /* JADX INFO: renamed from: a */
    public static short m5954a(short s10) {
        return (short) (s10 - ((short) (((short) ((((short) 20159) * s10) >> 26)) * 3329)));
    }

    /* JADX INFO: renamed from: b */
    public static short m5955b(short s10) {
        short s11 = (short) (s10 - 3329);
        return (short) (s11 + ((s11 >> 15) & 3329));
    }

    /* JADX INFO: renamed from: c */
    public static short m5956c(int i10) {
        return (short) ((i10 - (((short) (62209 * i10)) * 3329)) >> 16);
    }
}
