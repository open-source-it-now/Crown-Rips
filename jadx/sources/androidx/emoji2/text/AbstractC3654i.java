package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: androidx.emoji2.text.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3654i extends ReplacementSpan {

    /* JADX INFO: renamed from: b */
    private final C3660o f14459b;

    /* JADX INFO: renamed from: a */
    private final Paint.FontMetricsInt f14458a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c */
    private short f14460c = -1;

    /* JADX INFO: renamed from: d */
    private short f14461d = -1;

    /* JADX INFO: renamed from: e */
    private float f14462e = 1.0f;

    AbstractC3654i(C3660o c3660o) {
        AbstractC1455f.m5378h(c3660o, "rasterizer cannot be null");
        this.f14459b = c3660o;
    }

    /* JADX INFO: renamed from: a */
    public final C3660o m15689a() {
        return this.f14459b;
    }

    /* JADX INFO: renamed from: b */
    final int m15690b() {
        return this.f14460c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f14458a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f14458a;
        this.f14462e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f14459b.m15736e();
        this.f14461d = (short) (this.f14459b.m15736e() * this.f14462e);
        short sM15739i = (short) (this.f14459b.m15739i() * this.f14462e);
        this.f14460c = sM15739i;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f14458a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sM15739i;
    }
}
