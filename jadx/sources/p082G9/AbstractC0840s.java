package p082G9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.EnumC0362N0;
import p462l8.C8206k;

/* JADX INFO: renamed from: G9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0840s {

    /* JADX INFO: renamed from: G9.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2711a;

        static {
            int[] iArr = new int[EnumC0362N0.values().length];
            try {
                iArr[EnumC0362N0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0362N0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0362N0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2711a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC0843v m3281a(EnumC0362N0 enumC0362N0) {
        Intrinsics.checkNotNullParameter(enumC0362N0, "<this>");
        int i10 = a.f2711a[enumC0362N0.ordinal()];
        if (i10 == 1) {
            return EnumC0843v.INV;
        }
        if (i10 == 2) {
            return EnumC0843v.IN;
        }
        if (i10 == 3) {
            return EnumC0843v.OUT;
        }
        throw new C8206k();
    }
}
