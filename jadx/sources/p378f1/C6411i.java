package p378f1;

/* JADX INFO: renamed from: f1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6411i {

    /* JADX INFO: renamed from: a */
    private float f24705a;

    /* JADX INFO: renamed from: b */
    private int f24706b;

    /* JADX INFO: renamed from: a */
    public void m27335a(float f10) {
        float f11 = this.f24705a + f10;
        this.f24705a = f11;
        int i10 = this.f24706b + 1;
        this.f24706b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f24705a = f11 / 2.0f;
            this.f24706b = i10 / 2;
        }
    }
}
