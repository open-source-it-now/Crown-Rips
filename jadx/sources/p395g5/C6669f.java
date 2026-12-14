package p395g5;

/* JADX INFO: renamed from: g5.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6669f extends AbstractC6668e {

    /* JADX INFO: renamed from: a */
    float f26004a = -1.0f;

    @Override // p395g5.AbstractC6668e
    /* JADX INFO: renamed from: a */
    public void mo29195a(C6677n c6677n, float f10, float f11, float f12) {
        float f13 = f12 * f11;
        c6677n.m29371o(0.0f, f13, 180.0f, 180.0f - f10);
        double d10 = f13;
        c6677n.m29369m((float) (Math.sin(Math.toRadians(f10)) * d10), (float) (Math.sin(Math.toRadians(90.0f - f10)) * d10));
    }
}
