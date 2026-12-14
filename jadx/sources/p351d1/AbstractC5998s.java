package p351d1;

import android.graphics.Color;
import android.graphics.PointF;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.List;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5998s {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22815a = AbstractC6100c.a.m25877a("x", "y");

    /* JADX INFO: renamed from: d1.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22816a;

        static {
            int[] iArr = new int[AbstractC6100c.b.values().length];
            f22816a = iArr;
            try {
                iArr[AbstractC6100c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22816a[AbstractC6100c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22816a[AbstractC6100c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static PointF m25494a(AbstractC6100c abstractC6100c, float f10) {
        abstractC6100c.mo25875z();
        float fNextDouble = (float) abstractC6100c.nextDouble();
        float fNextDouble2 = (float) abstractC6100c.nextDouble();
        while (abstractC6100c.mo25867i() != AbstractC6100c.b.END_ARRAY) {
            abstractC6100c.mo25865O();
        }
        abstractC6100c.mo25874w();
        return new PointF(fNextDouble * f10, fNextDouble2 * f10);
    }

    /* JADX INFO: renamed from: b */
    private static PointF m25495b(AbstractC6100c abstractC6100c, float f10) {
        float fNextDouble = (float) abstractC6100c.nextDouble();
        float fNextDouble2 = (float) abstractC6100c.nextDouble();
        while (abstractC6100c.hasNext()) {
            abstractC6100c.mo25865O();
        }
        return new PointF(fNextDouble * f10, fNextDouble2 * f10);
    }

    /* JADX INFO: renamed from: c */
    private static PointF m25496c(AbstractC6100c abstractC6100c, float f10) {
        abstractC6100c.mo25873u();
        float fM25500g = 0.0f;
        float fM25500g2 = 0.0f;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22815a);
            if (iMo25869o == 0) {
                fM25500g = m25500g(abstractC6100c);
            } else if (iMo25869o != 1) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                fM25500g2 = m25500g(abstractC6100c);
            }
        }
        abstractC6100c.mo25871q();
        return new PointF(fM25500g * f10, fM25500g2 * f10);
    }

    /* JADX INFO: renamed from: d */
    static int m25497d(AbstractC6100c abstractC6100c) {
        abstractC6100c.mo25875z();
        int iNextDouble = (int) (abstractC6100c.nextDouble() * 255.0d);
        int iNextDouble2 = (int) (abstractC6100c.nextDouble() * 255.0d);
        int iNextDouble3 = (int) (abstractC6100c.nextDouble() * 255.0d);
        while (abstractC6100c.hasNext()) {
            abstractC6100c.mo25865O();
        }
        abstractC6100c.mo25874w();
        return Color.argb(JfifUtil.MARKER_FIRST_BYTE, iNextDouble, iNextDouble2, iNextDouble3);
    }

    /* JADX INFO: renamed from: e */
    static PointF m25498e(AbstractC6100c abstractC6100c, float f10) {
        int i10 = a.f22816a[abstractC6100c.mo25867i().ordinal()];
        if (i10 == 1) {
            return m25495b(abstractC6100c, f10);
        }
        if (i10 == 2) {
            return m25494a(abstractC6100c, f10);
        }
        if (i10 == 3) {
            return m25496c(abstractC6100c, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + abstractC6100c.mo25867i());
    }

    /* JADX INFO: renamed from: f */
    static List m25499f(AbstractC6100c abstractC6100c, float f10) {
        ArrayList arrayList = new ArrayList();
        abstractC6100c.mo25875z();
        while (abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_ARRAY) {
            abstractC6100c.mo25875z();
            arrayList.add(m25498e(abstractC6100c, f10));
            abstractC6100c.mo25874w();
        }
        abstractC6100c.mo25874w();
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    static float m25500g(AbstractC6100c abstractC6100c) {
        AbstractC6100c.b bVarMo25867i = abstractC6100c.mo25867i();
        int i10 = a.f22816a[bVarMo25867i.ordinal()];
        if (i10 == 1) {
            return (float) abstractC6100c.nextDouble();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarMo25867i);
        }
        abstractC6100c.mo25875z();
        float fNextDouble = (float) abstractC6100c.nextDouble();
        while (abstractC6100c.hasNext()) {
            abstractC6100c.mo25865O();
        }
        abstractC6100c.mo25874w();
        return fNextDouble;
    }
}
