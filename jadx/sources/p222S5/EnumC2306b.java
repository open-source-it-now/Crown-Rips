package p222S5;

/* JADX INFO: renamed from: S5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC2306b {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* JADX INFO: renamed from: a */
    private final int[] f7909a;

    /* JADX INFO: renamed from: b */
    private final int f7910b;

    EnumC2306b(int[] iArr, int i10) {
        this.f7909a = iArr;
        this.f7910b = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m9032a() {
        return this.f7910b;
    }

    /* JADX INFO: renamed from: b */
    public int m9033b(C2307c c2307c) {
        char c10;
        int iM9039f = c2307c.m9039f();
        if (iM9039f <= 9) {
            c10 = 0;
        } else {
            c10 = iM9039f <= 26 ? (char) 1 : (char) 2;
        }
        return this.f7909a[c10];
    }
}
