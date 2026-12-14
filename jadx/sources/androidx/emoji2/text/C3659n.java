package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: androidx.emoji2.text.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3659n extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a */
    private final Class f14484a;

    /* JADX INFO: renamed from: b */
    private final List f14485b;

    /* JADX INFO: renamed from: androidx.emoji2.text.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements TextWatcher, SpanWatcher {

        /* JADX INFO: renamed from: a */
        final Object f14486a;

        /* JADX INFO: renamed from: b */
        private final AtomicInteger f14487b = new AtomicInteger(0);

        a(Object obj) {
            this.f14486a = obj;
        }

        /* JADX INFO: renamed from: b */
        private boolean m15728b(Object obj) {
            return obj instanceof AbstractC3654i;
        }

        /* JADX INFO: renamed from: a */
        final void m15729a() {
            this.f14487b.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.f14486a).afterTextChanged(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ((TextWatcher) this.f14486a).beforeTextChanged(charSequence, i10, i11, i12);
        }

        /* JADX INFO: renamed from: c */
        final void m15730c() {
            this.f14487b.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i10, int i11) {
            if (this.f14487b.get() <= 0 || !m15728b(obj)) {
                ((SpanWatcher) this.f14486a).onSpanAdded(spannable, obj, i10, i11);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable spannable, Object obj, int i10, int i11, int i12, int i13) {
            if (this.f14487b.get() <= 0 || !m15728b(obj)) {
                ((SpanWatcher) this.f14486a).onSpanChanged(spannable, obj, i10, i11, i12, i13);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i10, int i11) {
            if (this.f14487b.get() <= 0 || !m15728b(obj)) {
                ((SpanWatcher) this.f14486a).onSpanRemoved(spannable, obj, i10, i11);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ((TextWatcher) this.f14486a).onTextChanged(charSequence, i10, i11, i12);
        }
    }

    C3659n(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f14485b = new ArrayList();
        AbstractC1455f.m5378h(cls, "watcherClass cannot be null");
        this.f14484a = cls;
    }

    /* JADX INFO: renamed from: b */
    private void m15719b() {
        for (int i10 = 0; i10 < this.f14485b.size(); i10++) {
            ((a) this.f14485b.get(i10)).m15729a();
        }
    }

    /* JADX INFO: renamed from: c */
    public static C3659n m15720c(Class cls, CharSequence charSequence) {
        return new C3659n(cls, charSequence);
    }

    /* JADX INFO: renamed from: e */
    private void m15721e() {
        for (int i10 = 0; i10 < this.f14485b.size(); i10++) {
            ((a) this.f14485b.get(i10)).onTextChanged(this, 0, length(), length());
        }
    }

    /* JADX INFO: renamed from: f */
    private a m15722f(Object obj) {
        for (int i10 = 0; i10 < this.f14485b.size(); i10++) {
            a aVar = (a) this.f14485b.get(i10);
            if (aVar.f14486a == obj) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private boolean m15723g(Class cls) {
        return this.f14484a == cls;
    }

    /* JADX INFO: renamed from: h */
    private boolean m15724h(Object obj) {
        return obj != null && m15723g(obj.getClass());
    }

    /* JADX INFO: renamed from: i */
    private void m15725i() {
        for (int i10 = 0; i10 < this.f14485b.size(); i10++) {
            ((a) this.f14485b.get(i10)).m15730c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15726a() {
        m15719b();
    }

    /* JADX INFO: renamed from: d */
    public void m15727d() {
        m15725i();
        m15721e();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        a aVarM15722f;
        if (m15724h(obj) && (aVarM15722f = m15722f(obj)) != null) {
            obj = aVarM15722f;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        a aVarM15722f;
        if (m15724h(obj) && (aVarM15722f = m15722f(obj)) != null) {
            obj = aVarM15722f;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        a aVarM15722f;
        if (m15724h(obj) && (aVarM15722f = m15722f(obj)) != null) {
            obj = aVarM15722f;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public Object[] getSpans(int i10, int i11, Class cls) {
        if (!m15723g(cls)) {
            return super.getSpans(i10, i11, cls);
        }
        a[] aVarArr = (a[]) super.getSpans(i10, i11, a.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, aVarArr.length);
        for (int i12 = 0; i12 < aVarArr.length; i12++) {
            objArr[i12] = aVarArr[i12].f14486a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        if (cls == null || m15723g(cls)) {
            cls = a.class;
        }
        return super.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        a aVarM15722f;
        if (m15724h(obj)) {
            aVarM15722f = m15722f(obj);
            if (aVarM15722f != null) {
                obj = aVarM15722f;
            }
        } else {
            aVarM15722f = null;
        }
        super.removeSpan(obj);
        if (aVarM15722f != null) {
            this.f14485b.remove(aVarM15722f);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (m15724h(obj)) {
            a aVar = new a(obj);
            this.f14485b.add(aVar);
            obj = aVar;
        }
        super.setSpan(obj, i10, i11, i12);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return new C3659n(this.f14484a, this, i10, i11);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder delete(int i10, int i11) {
        super.delete(i10, i11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i10, CharSequence charSequence) {
        super.insert(i10, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i10, int i11, CharSequence charSequence) {
        m15719b();
        super.replace(i10, i11, charSequence);
        m15725i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i10, CharSequence charSequence, int i11, int i12) {
        super.insert(i10, charSequence, i11, i12);
        return this;
    }

    C3659n(Class cls, CharSequence charSequence, int i10, int i11) {
        super(charSequence, i10, i11);
        this.f14485b = new ArrayList();
        AbstractC1455f.m5378h(cls, "watcherClass cannot be null");
        this.f14484a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i10, int i11, CharSequence charSequence, int i12, int i13) {
        m15719b();
        super.replace(i10, i11, charSequence, i12, i13);
        m15725i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(char c10) {
        super.append(c10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence, int i10, int i11) {
        super.append(charSequence, i10, i11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i10) {
        super.append(charSequence, obj, i10);
        return this;
    }
}
