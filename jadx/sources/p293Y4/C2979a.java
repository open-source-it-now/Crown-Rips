package p293Y4;

import android.content.Context;
import android.graphics.Color;
import com.facebook.imageutils.JfifUtil;
import p024C.AbstractC0225d;
import p173O4.AbstractC1785a;
import p269W4.AbstractC2753a;
import p355d5.AbstractC6010b;

/* JADX INFO: renamed from: Y4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2979a {

    /* JADX INFO: renamed from: f */
    private static final int f10612f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    private final boolean f10613a;

    /* JADX INFO: renamed from: b */
    private final int f10614b;

    /* JADX INFO: renamed from: c */
    private final int f10615c;

    /* JADX INFO: renamed from: d */
    private final int f10616d;

    /* JADX INFO: renamed from: e */
    private final float f10617e;

    public C2979a(Context context) {
        this(AbstractC6010b.m25544b(context, AbstractC1785a.f5917i, false), AbstractC2753a.m10684b(context, AbstractC1785a.f5916h, 0), AbstractC2753a.m10684b(context, AbstractC1785a.f5915g, 0), AbstractC2753a.m10684b(context, AbstractC1785a.f5913e, 0), context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: e */
    private boolean m11501e(int i10) {
        return AbstractC0225d.m887k(i10, JfifUtil.MARKER_FIRST_BYTE) == this.f10616d;
    }

    /* JADX INFO: renamed from: a */
    public float m11502a(float f10) {
        float f11 = this.f10617e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* JADX INFO: renamed from: b */
    public int m11503b(int i10, float f10) {
        int i11;
        float fM11502a = m11502a(f10);
        int iAlpha = Color.alpha(i10);
        int iM10692j = AbstractC2753a.m10692j(AbstractC0225d.m887k(i10, JfifUtil.MARKER_FIRST_BYTE), this.f10614b, fM11502a);
        if (fM11502a > 0.0f && (i11 = this.f10615c) != 0) {
            iM10692j = AbstractC2753a.m10691i(iM10692j, AbstractC0225d.m887k(i11, f10612f));
        }
        return AbstractC0225d.m887k(iM10692j, iAlpha);
    }

    /* JADX INFO: renamed from: c */
    public int m11504c(int i10, float f10) {
        return (this.f10613a && m11501e(i10)) ? m11503b(i10, f10) : i10;
    }

    /* JADX INFO: renamed from: d */
    public boolean m11505d() {
        return this.f10613a;
    }

    public C2979a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f10613a = z10;
        this.f10614b = i10;
        this.f10615c = i11;
        this.f10616d = i12;
        this.f10617e = f10;
    }
}
