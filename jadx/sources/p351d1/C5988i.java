package p351d1;

import android.graphics.PointF;
import p289Y0.C2901b;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5988i implements InterfaceC5979N {

    /* JADX INFO: renamed from: a */
    public static final C5988i f22790a = new C5988i();

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22791b = AbstractC6100c.a.m25877a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private C5988i() {
    }

    @Override // p351d1.InterfaceC5979N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2901b mo25432a(AbstractC6100c abstractC6100c, float f10) {
        C2901b.a aVar = C2901b.a.CENTER;
        abstractC6100c.mo25873u();
        C2901b.a aVar2 = aVar;
        String strMo25864I = null;
        String strMo25864I2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        int iNextInt = 0;
        int iM25497d = 0;
        int iM25497d2 = 0;
        boolean zMo25866g = true;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22791b)) {
                case 0:
                    strMo25864I = abstractC6100c.mo25864I();
                    break;
                case 1:
                    strMo25864I2 = abstractC6100c.mo25864I();
                    break;
                case 2:
                    fNextDouble = (float) abstractC6100c.nextDouble();
                    break;
                case 3:
                    int iNextInt2 = abstractC6100c.nextInt();
                    aVar2 = C2901b.a.CENTER;
                    if (iNextInt2 <= aVar2.ordinal() && iNextInt2 >= 0) {
                        aVar2 = C2901b.a.values()[iNextInt2];
                    }
                    break;
                case 4:
                    iNextInt = abstractC6100c.nextInt();
                    break;
                case 5:
                    fNextDouble2 = (float) abstractC6100c.nextDouble();
                    break;
                case 6:
                    fNextDouble3 = (float) abstractC6100c.nextDouble();
                    break;
                case 7:
                    iM25497d = AbstractC5998s.m25497d(abstractC6100c);
                    break;
                case 8:
                    iM25497d2 = AbstractC5998s.m25497d(abstractC6100c);
                    break;
                case 9:
                    fNextDouble4 = (float) abstractC6100c.nextDouble();
                    break;
                case 10:
                    zMo25866g = abstractC6100c.mo25866g();
                    break;
                case 11:
                    abstractC6100c.mo25875z();
                    PointF pointF3 = new PointF(((float) abstractC6100c.nextDouble()) * f10, ((float) abstractC6100c.nextDouble()) * f10);
                    abstractC6100c.mo25874w();
                    pointF = pointF3;
                    break;
                case 12:
                    abstractC6100c.mo25875z();
                    PointF pointF4 = new PointF(((float) abstractC6100c.nextDouble()) * f10, ((float) abstractC6100c.nextDouble()) * f10);
                    abstractC6100c.mo25874w();
                    pointF2 = pointF4;
                    break;
                default:
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                    break;
            }
        }
        abstractC6100c.mo25871q();
        return new C2901b(strMo25864I, strMo25864I2, fNextDouble, aVar2, iNextInt, fNextDouble2, fNextDouble3, iM25497d, iM25497d2, fNextDouble4, zMo25866g, pointF, pointF2);
    }
}
