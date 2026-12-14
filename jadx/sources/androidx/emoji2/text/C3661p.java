package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: androidx.emoji2.text.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3661p extends AbstractC3654i {

    /* JADX INFO: renamed from: i */
    private static Paint f14492i;

    /* JADX INFO: renamed from: f */
    private TextPaint f14493f;

    public C3661p(C3660o c3660o) {
        super(c3660o);
    }

    /* JADX INFO: renamed from: c */
    private TextPaint m15744c(CharSequence charSequence, int i10, int i11, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i10, i11, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f14493f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f14493f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static Paint m15745e() {
        if (f14492i == null) {
            TextPaint textPaint = new TextPaint();
            f14492i = textPaint;
            textPaint.setColor(C3650e.m15637c().m15644d());
            f14492i.setStyle(Paint.Style.FILL);
        }
        return f14492i;
    }

    /* JADX INFO: renamed from: d */
    void m15746d(Canvas canvas, TextPaint textPaint, float f10, float f11, float f12, float f13) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f10, f12, f11, f13, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        TextPaint textPaintM15744c = m15744c(charSequence, i10, i11, paint);
        if (textPaintM15744c != null && textPaintM15744c.bgColor != 0) {
            m15746d(canvas, textPaintM15744c, f10, f10 + m15690b(), i12, i14);
        }
        Paint paint2 = textPaintM15744c;
        if (C3650e.m15637c().m15646j()) {
            canvas.drawRect(f10, i12, f10 + m15690b(), i14, m15745e());
        }
        C3660o c3660oM15689a = m15689a();
        float f11 = i13;
        if (paint2 == null) {
            paint2 = paint;
        }
        c3660oM15689a.m15732a(canvas, f10, f11, paint2);
    }
}
