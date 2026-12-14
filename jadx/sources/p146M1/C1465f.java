package p146M1;

import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: M1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1465f {

    /* JADX INFO: renamed from: a */
    SoftReference f4718a = null;

    /* JADX INFO: renamed from: b */
    SoftReference f4719b = null;

    /* JADX INFO: renamed from: c */
    SoftReference f4720c = null;

    /* JADX INFO: renamed from: a */
    public void m5400a() {
        SoftReference softReference = this.f4718a;
        if (softReference != null) {
            softReference.clear();
            this.f4718a = null;
        }
        SoftReference softReference2 = this.f4719b;
        if (softReference2 != null) {
            softReference2.clear();
            this.f4719b = null;
        }
        SoftReference softReference3 = this.f4720c;
        if (softReference3 != null) {
            softReference3.clear();
            this.f4720c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public Object m5401b() {
        SoftReference softReference = this.f4718a;
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    /* JADX INFO: renamed from: c */
    public void m5402c(Object obj) {
        this.f4718a = new SoftReference(obj);
        this.f4719b = new SoftReference(obj);
        this.f4720c = new SoftReference(obj);
    }
}
