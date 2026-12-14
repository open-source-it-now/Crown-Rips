package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import p350d0.C5961a;

/* JADX INFO: renamed from: androidx.emoji2.text.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3660o {

    /* JADX INFO: renamed from: d */
    private static final ThreadLocal f14488d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    private final int f14489a;

    /* JADX INFO: renamed from: b */
    private final C3658m f14490b;

    /* JADX INFO: renamed from: c */
    private volatile int f14491c = 0;

    C3660o(C3658m c3658m, int i10) {
        this.f14490b = c3658m;
        this.f14489a = i10;
    }

    /* JADX INFO: renamed from: g */
    private C5961a m15731g() {
        ThreadLocal threadLocal = f14488d;
        C5961a c5961a = (C5961a) threadLocal.get();
        if (c5961a == null) {
            c5961a = new C5961a();
            threadLocal.set(c5961a);
        }
        this.f14490b.m15711d().m25423j(c5961a, this.f14489a);
        return c5961a;
    }

    /* JADX INFO: renamed from: a */
    public void m15732a(Canvas canvas, float f10, float f11, Paint paint) {
        Typeface typefaceM15714g = this.f14490b.m15714g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceM15714g);
        canvas.drawText(this.f14490b.m15710c(), this.f14489a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    /* JADX INFO: renamed from: b */
    public int m15733b(int i10) {
        return m15731g().m25412h(i10);
    }

    /* JADX INFO: renamed from: c */
    public int m15734c() {
        return m15731g().m25413i();
    }

    /* JADX INFO: renamed from: d */
    public int m15735d() {
        return this.f14491c & 3;
    }

    /* JADX INFO: renamed from: e */
    public int m15736e() {
        return m15731g().m25415k();
    }

    /* JADX INFO: renamed from: f */
    public int m15737f() {
        return m15731g().m25416l();
    }

    /* JADX INFO: renamed from: h */
    public short m15738h() {
        return m15731g().m25417m();
    }

    /* JADX INFO: renamed from: i */
    public int m15739i() {
        return m15731g().m25418n();
    }

    /* JADX INFO: renamed from: j */
    public boolean m15740j() {
        return m15731g().m25414j();
    }

    /* JADX INFO: renamed from: k */
    public boolean m15741k() {
        return (this.f14491c & 4) > 0;
    }

    /* JADX INFO: renamed from: l */
    public void m15742l(boolean z10) {
        int iM15735d = m15735d();
        if (z10) {
            this.f14491c = iM15735d | 4;
        } else {
            this.f14491c = iM15735d;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m15743m(boolean z10) {
        int i10 = this.f14491c & 4;
        this.f14491c = z10 ? i10 | 2 : i10 | 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(m15737f()));
        sb2.append(", codepoints:");
        int iM15734c = m15734c();
        for (int i10 = 0; i10 < iM15734c; i10++) {
            sb2.append(Integer.toHexString(m15733b(i10)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
