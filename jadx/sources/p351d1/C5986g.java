package p351d1;

import android.graphics.Color;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5986g implements InterfaceC5979N {

    /* JADX INFO: renamed from: a */
    public static final C5986g f22788a = new C5986g();

    private C5986g() {
    }

    @Override // p351d1.InterfaceC5979N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo25432a(AbstractC6100c abstractC6100c, float f10) {
        boolean z10 = abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC6100c.mo25875z();
        }
        double dNextDouble = abstractC6100c.nextDouble();
        double dNextDouble2 = abstractC6100c.nextDouble();
        double dNextDouble3 = abstractC6100c.nextDouble();
        double dNextDouble4 = abstractC6100c.mo25867i() == AbstractC6100c.b.NUMBER ? abstractC6100c.nextDouble() : 1.0d;
        if (z10) {
            abstractC6100c.mo25874w();
        }
        if (dNextDouble <= 1.0d && dNextDouble2 <= 1.0d && dNextDouble3 <= 1.0d) {
            dNextDouble *= 255.0d;
            dNextDouble2 *= 255.0d;
            dNextDouble3 *= 255.0d;
            if (dNextDouble4 <= 1.0d) {
                dNextDouble4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dNextDouble4, (int) dNextDouble, (int) dNextDouble2, (int) dNextDouble3));
    }
}
