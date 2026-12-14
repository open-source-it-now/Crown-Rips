package androidx.emoji2.text;

import android.text.TextPaint;
import p024C.AbstractC0227f;

/* JADX INFO: renamed from: androidx.emoji2.text.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3649d implements C3650e.e {

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f14403b = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    private final TextPaint f14404a;

    C3649d() {
        TextPaint textPaint = new TextPaint();
        this.f14404a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* JADX INFO: renamed from: b */
    private static StringBuilder m15633b() {
        ThreadLocal threadLocal = f14403b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.C3650e.e
    /* JADX INFO: renamed from: a */
    public boolean mo15634a(CharSequence charSequence, int i10, int i11, int i12) {
        StringBuilder sbM15633b = m15633b();
        sbM15633b.setLength(0);
        while (i10 < i11) {
            sbM15633b.append(charSequence.charAt(i10));
            i10++;
        }
        return AbstractC0227f.m894a(this.f14404a, sbM15633b.toString());
    }
}
