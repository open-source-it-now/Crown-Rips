package p578v1;

import kotlin.collections.AbstractC7941I;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: renamed from: v1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9203a {

    /* JADX INFO: renamed from: d */
    public static final a f34560d = new a(null);

    /* JADX INFO: renamed from: a */
    private int[] f34561a;

    /* JADX INFO: renamed from: b */
    private int f34562b;

    /* JADX INFO: renamed from: c */
    private float[] f34563c;

    /* JADX INFO: renamed from: v1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final int m39520b(int[] iArr) {
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i10 = iArr[0];
            AbstractC7941I it = new IntRange(1, AbstractC7967j.m34452K(iArr)).iterator();
            while (it.hasNext()) {
                i10 *= iArr[it.nextInt()];
            }
            return i10;
        }

        private a() {
        }
    }

    public C9203a(int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.f34561a = shape;
        int iM39520b = f34560d.m39520b(shape);
        this.f34562b = iM39520b;
        this.f34563c = new float[iM39520b];
    }

    /* JADX INFO: renamed from: a */
    public final float[] m39515a() {
        return this.f34563c;
    }

    /* JADX INFO: renamed from: b */
    public final int m39516b(int i10) {
        return this.f34561a[i10];
    }

    /* JADX INFO: renamed from: c */
    public final int m39517c() {
        return this.f34561a.length;
    }

    /* JADX INFO: renamed from: d */
    public final void m39518d(int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.f34561a = shape;
        int iM39520b = f34560d.m39520b(shape);
        float[] fArr = new float[iM39520b];
        System.arraycopy(this.f34563c, 0, fArr, 0, Math.min(this.f34562b, iM39520b));
        this.f34563c = fArr;
        this.f34562b = iM39520b;
    }
}
