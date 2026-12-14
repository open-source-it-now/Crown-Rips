package p351d1;

import android.graphics.PointF;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5967B implements InterfaceC5979N {

    /* JADX INFO: renamed from: a */
    public static final C5967B f22765a = new C5967B();

    private C5967B() {
    }

    @Override // p351d1.InterfaceC5979N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo25432a(AbstractC6100c abstractC6100c, float f10) {
        AbstractC6100c.b bVarMo25867i = abstractC6100c.mo25867i();
        if (bVarMo25867i == AbstractC6100c.b.BEGIN_ARRAY) {
            return AbstractC5998s.m25498e(abstractC6100c, f10);
        }
        if (bVarMo25867i == AbstractC6100c.b.BEGIN_OBJECT) {
            return AbstractC5998s.m25498e(abstractC6100c, f10);
        }
        if (bVarMo25867i == AbstractC6100c.b.NUMBER) {
            PointF pointF = new PointF(((float) abstractC6100c.nextDouble()) * f10, ((float) abstractC6100c.nextDouble()) * f10);
            while (abstractC6100c.hasNext()) {
                abstractC6100c.mo25865O();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarMo25867i);
    }
}
