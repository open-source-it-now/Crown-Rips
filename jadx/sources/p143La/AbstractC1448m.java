package p143La;

/* JADX INFO: renamed from: La.m */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1448m {
    /* JADX INFO: renamed from: a */
    public static int[] m5359a(int i10) {
        int i11 = (i10 + 4095) >> 13;
        return new int[]{i11, i10 - (i11 << 13)};
    }
}
