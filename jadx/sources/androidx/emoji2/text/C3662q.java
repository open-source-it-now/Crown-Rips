package androidx.emoji2.text;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p132L.AbstractC1278b;

/* JADX INFO: renamed from: androidx.emoji2.text.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3662q implements Spannable {

    /* JADX INFO: renamed from: a */
    private boolean f14494a = false;

    /* JADX INFO: renamed from: b */
    private Spannable f14495b;

    /* JADX INFO: renamed from: androidx.emoji2.text.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static IntStream m15750a(CharSequence charSequence) {
            return charSequence.chars();
        }

        /* JADX INFO: renamed from: b */
        static IntStream m15751b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo15752a(CharSequence charSequence);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.q$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.C3662q.b
        /* JADX INFO: renamed from: a */
        boolean mo15752a(CharSequence charSequence) {
            return (charSequence instanceof PrecomputedText) || (charSequence instanceof AbstractC1278b);
        }
    }

    C3662q(Spannable spannable) {
        this.f14495b = spannable;
    }

    /* JADX INFO: renamed from: a */
    private void m15747a() {
        Spannable spannable = this.f14495b;
        if (!this.f14494a && m15748c().mo15752a(spannable)) {
            this.f14495b = new SpannableString(spannable);
        }
        this.f14494a = true;
    }

    /* JADX INFO: renamed from: c */
    static b m15748c() {
        return new c();
    }

    /* JADX INFO: renamed from: b */
    Spannable m15749b() {
        return this.f14495b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f14495b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.m15750a(this.f14495b);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.m15751b(this.f14495b);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f14495b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f14495b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f14495b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i10, int i11, Class cls) {
        return this.f14495b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f14495b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f14495b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        m15747a();
        this.f14495b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        m15747a();
        this.f14495b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f14495b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f14495b.toString();
    }

    C3662q(CharSequence charSequence) {
        this.f14495b = new SpannableString(charSequence);
    }
}
