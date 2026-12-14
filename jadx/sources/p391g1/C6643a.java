package p391g1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import p217S0.C2277k;

/* JADX INFO: renamed from: g1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6643a {

    /* JADX INFO: renamed from: a */
    private final C2277k f25905a;

    /* JADX INFO: renamed from: b */
    public final Object f25906b;

    /* JADX INFO: renamed from: c */
    public Object f25907c;

    /* JADX INFO: renamed from: d */
    public final Interpolator f25908d;

    /* JADX INFO: renamed from: e */
    public final Interpolator f25909e;

    /* JADX INFO: renamed from: f */
    public final Interpolator f25910f;

    /* JADX INFO: renamed from: g */
    public final float f25911g;

    /* JADX INFO: renamed from: h */
    public Float f25912h;

    /* JADX INFO: renamed from: i */
    private float f25913i;

    /* JADX INFO: renamed from: j */
    private float f25914j;

    /* JADX INFO: renamed from: k */
    private int f25915k;

    /* JADX INFO: renamed from: l */
    private int f25916l;

    /* JADX INFO: renamed from: m */
    private float f25917m;

    /* JADX INFO: renamed from: n */
    private float f25918n;

    /* JADX INFO: renamed from: o */
    public PointF f25919o;

    /* JADX INFO: renamed from: p */
    public PointF f25920p;

    public C6643a(C2277k c2277k, Object obj, Object obj2, Interpolator interpolator, float f10, Float f11) {
        this.f25913i = -3987645.8f;
        this.f25914j = -3987645.8f;
        this.f25915k = 784923401;
        this.f25916l = 784923401;
        this.f25917m = Float.MIN_VALUE;
        this.f25918n = Float.MIN_VALUE;
        this.f25919o = null;
        this.f25920p = null;
        this.f25905a = c2277k;
        this.f25906b = obj;
        this.f25907c = obj2;
        this.f25908d = interpolator;
        this.f25909e = null;
        this.f25910f = null;
        this.f25911g = f10;
        this.f25912h = f11;
    }

    /* JADX INFO: renamed from: a */
    public boolean m29045a(float f10) {
        return f10 >= m29050f() && f10 < m29047c();
    }

    /* JADX INFO: renamed from: b */
    public C6643a m29046b(Object obj, Object obj2) {
        return new C6643a(obj, obj2);
    }

    /* JADX INFO: renamed from: c */
    public float m29047c() {
        if (this.f25905a == null) {
            return 1.0f;
        }
        if (this.f25918n == Float.MIN_VALUE) {
            if (this.f25912h == null) {
                this.f25918n = 1.0f;
            } else {
                float fM29050f = m29050f();
                this.f25918n = (float) (((double) fM29050f) + (((double) (this.f25912h.floatValue() - this.f25911g)) / ((double) this.f25905a.m8894e())));
            }
        }
        return this.f25918n;
    }

    /* JADX INFO: renamed from: d */
    public float m29048d() {
        if (this.f25914j == -3987645.8f) {
            this.f25914j = ((Float) this.f25907c).floatValue();
        }
        return this.f25914j;
    }

    /* JADX INFO: renamed from: e */
    public int m29049e() {
        if (this.f25916l == 784923401) {
            this.f25916l = ((Integer) this.f25907c).intValue();
        }
        return this.f25916l;
    }

    /* JADX INFO: renamed from: f */
    public float m29050f() {
        C2277k c2277k = this.f25905a;
        if (c2277k == null) {
            return 0.0f;
        }
        if (this.f25917m == Float.MIN_VALUE) {
            this.f25917m = (this.f25911g - c2277k.m8905p()) / this.f25905a.m8894e();
        }
        return this.f25917m;
    }

    /* JADX INFO: renamed from: g */
    public float m29051g() {
        if (this.f25913i == -3987645.8f) {
            this.f25913i = ((Float) this.f25906b).floatValue();
        }
        return this.f25913i;
    }

    /* JADX INFO: renamed from: h */
    public int m29052h() {
        if (this.f25915k == 784923401) {
            this.f25915k = ((Integer) this.f25906b).intValue();
        }
        return this.f25915k;
    }

    /* JADX INFO: renamed from: i */
    public boolean m29053i() {
        return this.f25908d == null && this.f25909e == null && this.f25910f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f25906b + ", endValue=" + this.f25907c + ", startFrame=" + this.f25911g + ", endFrame=" + this.f25912h + ", interpolator=" + this.f25908d + '}';
    }

    public C6643a(C2277k c2277k, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.f25913i = -3987645.8f;
        this.f25914j = -3987645.8f;
        this.f25915k = 784923401;
        this.f25916l = 784923401;
        this.f25917m = Float.MIN_VALUE;
        this.f25918n = Float.MIN_VALUE;
        this.f25919o = null;
        this.f25920p = null;
        this.f25905a = c2277k;
        this.f25906b = obj;
        this.f25907c = obj2;
        this.f25908d = null;
        this.f25909e = interpolator;
        this.f25910f = interpolator2;
        this.f25911g = f10;
        this.f25912h = f11;
    }

    protected C6643a(C2277k c2277k, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f25913i = -3987645.8f;
        this.f25914j = -3987645.8f;
        this.f25915k = 784923401;
        this.f25916l = 784923401;
        this.f25917m = Float.MIN_VALUE;
        this.f25918n = Float.MIN_VALUE;
        this.f25919o = null;
        this.f25920p = null;
        this.f25905a = c2277k;
        this.f25906b = obj;
        this.f25907c = obj2;
        this.f25908d = interpolator;
        this.f25909e = interpolator2;
        this.f25910f = interpolator3;
        this.f25911g = f10;
        this.f25912h = f11;
    }

    public C6643a(Object obj) {
        this.f25913i = -3987645.8f;
        this.f25914j = -3987645.8f;
        this.f25915k = 784923401;
        this.f25916l = 784923401;
        this.f25917m = Float.MIN_VALUE;
        this.f25918n = Float.MIN_VALUE;
        this.f25919o = null;
        this.f25920p = null;
        this.f25905a = null;
        this.f25906b = obj;
        this.f25907c = obj;
        this.f25908d = null;
        this.f25909e = null;
        this.f25910f = null;
        this.f25911g = Float.MIN_VALUE;
        this.f25912h = Float.valueOf(Float.MAX_VALUE);
    }

    private C6643a(Object obj, Object obj2) {
        this.f25913i = -3987645.8f;
        this.f25914j = -3987645.8f;
        this.f25915k = 784923401;
        this.f25916l = 784923401;
        this.f25917m = Float.MIN_VALUE;
        this.f25918n = Float.MIN_VALUE;
        this.f25919o = null;
        this.f25920p = null;
        this.f25905a = null;
        this.f25906b = obj;
        this.f25907c = obj2;
        this.f25908d = null;
        this.f25909e = null;
        this.f25910f = null;
        this.f25911g = Float.MIN_VALUE;
        this.f25912h = Float.valueOf(Float.MAX_VALUE);
    }
}
