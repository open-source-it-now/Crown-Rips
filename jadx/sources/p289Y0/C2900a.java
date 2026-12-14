package p289Y0;

import android.graphics.PointF;

/* JADX INFO: renamed from: Y0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2900a {

    /* JADX INFO: renamed from: a */
    private final PointF f10387a;

    /* JADX INFO: renamed from: b */
    private final PointF f10388b;

    /* JADX INFO: renamed from: c */
    private final PointF f10389c;

    public C2900a() {
        this.f10387a = new PointF();
        this.f10388b = new PointF();
        this.f10389c = new PointF();
    }

    /* JADX INFO: renamed from: a */
    public PointF m11345a() {
        return this.f10387a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m11346b() {
        return this.f10388b;
    }

    /* JADX INFO: renamed from: c */
    public PointF m11347c() {
        return this.f10389c;
    }

    /* JADX INFO: renamed from: d */
    public void m11348d(float f10, float f11) {
        this.f10387a.set(f10, f11);
    }

    /* JADX INFO: renamed from: e */
    public void m11349e(float f10, float f11) {
        this.f10388b.set(f10, f11);
    }

    /* JADX INFO: renamed from: f */
    public void m11350f(float f10, float f11) {
        this.f10389c.set(f10, f11);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f10389c.x), Float.valueOf(this.f10389c.y), Float.valueOf(this.f10387a.x), Float.valueOf(this.f10387a.y), Float.valueOf(this.f10388b.x), Float.valueOf(this.f10388b.y));
    }

    public C2900a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f10387a = pointF;
        this.f10388b = pointF2;
        this.f10389c = pointF3;
    }
}
