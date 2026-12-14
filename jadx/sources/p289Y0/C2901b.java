package p289Y0;

import android.graphics.PointF;

/* JADX INFO: renamed from: Y0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2901b {

    /* JADX INFO: renamed from: a */
    public String f10390a;

    /* JADX INFO: renamed from: b */
    public String f10391b;

    /* JADX INFO: renamed from: c */
    public float f10392c;

    /* JADX INFO: renamed from: d */
    public a f10393d;

    /* JADX INFO: renamed from: e */
    public int f10394e;

    /* JADX INFO: renamed from: f */
    public float f10395f;

    /* JADX INFO: renamed from: g */
    public float f10396g;

    /* JADX INFO: renamed from: h */
    public int f10397h;

    /* JADX INFO: renamed from: i */
    public int f10398i;

    /* JADX INFO: renamed from: j */
    public float f10399j;

    /* JADX INFO: renamed from: k */
    public boolean f10400k;

    /* JADX INFO: renamed from: l */
    public PointF f10401l;

    /* JADX INFO: renamed from: m */
    public PointF f10402m;

    /* JADX INFO: renamed from: Y0.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public C2901b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        m11351a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    /* JADX INFO: renamed from: a */
    public void m11351a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.f10390a = str;
        this.f10391b = str2;
        this.f10392c = f10;
        this.f10393d = aVar;
        this.f10394e = i10;
        this.f10395f = f11;
        this.f10396g = f12;
        this.f10397h = i11;
        this.f10398i = i12;
        this.f10399j = f13;
        this.f10400k = z10;
        this.f10401l = pointF;
        this.f10402m = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f10390a.hashCode() * 31) + this.f10391b.hashCode()) * 31) + this.f10392c)) * 31) + this.f10393d.ordinal()) * 31) + this.f10394e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f10395f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f10397h;
    }

    public C2901b() {
    }
}
