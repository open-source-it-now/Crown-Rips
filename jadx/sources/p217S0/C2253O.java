package p217S0;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: S0.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2253O {

    /* JADX INFO: renamed from: a */
    private final int f7649a;

    /* JADX INFO: renamed from: b */
    private final int f7650b;

    /* JADX INFO: renamed from: c */
    private final String f7651c;

    /* JADX INFO: renamed from: d */
    private final String f7652d;

    /* JADX INFO: renamed from: e */
    private final String f7653e;

    /* JADX INFO: renamed from: f */
    private Bitmap f7654f;

    public C2253O(int i10, int i11, String str, String str2, String str3) {
        this.f7649a = i10;
        this.f7650b = i11;
        this.f7651c = str;
        this.f7652d = str2;
        this.f7653e = str3;
    }

    /* JADX INFO: renamed from: a */
    public C2253O m8805a(float f10) {
        C2253O c2253o = new C2253O((int) (this.f7649a * f10), (int) (this.f7650b * f10), this.f7651c, this.f7652d, this.f7653e);
        Bitmap bitmap = this.f7654f;
        if (bitmap != null) {
            c2253o.m8811g(Bitmap.createScaledBitmap(bitmap, c2253o.f7649a, c2253o.f7650b, true));
        }
        return c2253o;
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m8806b() {
        return this.f7654f;
    }

    /* JADX INFO: renamed from: c */
    public String m8807c() {
        return this.f7652d;
    }

    /* JADX INFO: renamed from: d */
    public int m8808d() {
        return this.f7650b;
    }

    /* JADX INFO: renamed from: e */
    public String m8809e() {
        return this.f7651c;
    }

    /* JADX INFO: renamed from: f */
    public int m8810f() {
        return this.f7649a;
    }

    /* JADX INFO: renamed from: g */
    public void m8811g(Bitmap bitmap) {
        this.f7654f = bitmap;
    }
}
