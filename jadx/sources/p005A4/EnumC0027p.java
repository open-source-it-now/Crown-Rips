package p005A4;

import android.util.SparseArray;

/* JADX INFO: renamed from: A4.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0027p {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: n */
    private static final SparseArray f221n;

    /* JADX INFO: renamed from: a */
    private final int f223a;

    static {
        EnumC0027p enumC0027p = DEFAULT;
        EnumC0027p enumC0027p2 = UNMETERED_ONLY;
        EnumC0027p enumC0027p3 = UNMETERED_OR_DAILY;
        EnumC0027p enumC0027p4 = FAST_IF_RADIO_AWAKE;
        EnumC0027p enumC0027p5 = NEVER;
        EnumC0027p enumC0027p6 = UNRECOGNIZED;
        SparseArray sparseArray = new SparseArray();
        f221n = sparseArray;
        sparseArray.put(0, enumC0027p);
        sparseArray.put(1, enumC0027p2);
        sparseArray.put(2, enumC0027p3);
        sparseArray.put(3, enumC0027p4);
        sparseArray.put(4, enumC0027p5);
        sparseArray.put(-1, enumC0027p6);
    }

    EnumC0027p(int i10) {
        this.f223a = i10;
    }
}
