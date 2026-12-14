package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: androidx.emoji2.text.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3653h {

    /* JADX INFO: renamed from: a */
    private final C3650e.j f14442a;

    /* JADX INFO: renamed from: b */
    private final C3658m f14443b;

    /* JADX INFO: renamed from: c */
    private C3650e.e f14444c;

    /* JADX INFO: renamed from: d */
    private final boolean f14445d;

    /* JADX INFO: renamed from: e */
    private final int[] f14446e;

    /* JADX INFO: renamed from: androidx.emoji2.text.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        /* JADX INFO: renamed from: a */
        static int m15676a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        /* JADX INFO: renamed from: b */
        static int m15677b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements c {

        /* JADX INFO: renamed from: a */
        public C3662q f14447a;

        /* JADX INFO: renamed from: b */
        private final C3650e.j f14448b;

        b(C3662q c3662q, C3650e.j jVar) {
            this.f14447a = c3662q;
            this.f14448b = jVar;
        }

        @Override // androidx.emoji2.text.C3653h.c
        /* JADX INFO: renamed from: a */
        public boolean mo15678a(CharSequence charSequence, int i10, int i11, C3660o c3660o) {
            if (c3660o.m15741k()) {
                return true;
            }
            if (this.f14447a == null) {
                this.f14447a = new C3662q(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f14447a.setSpan(this.f14448b.mo15663a(c3660o), i10, i11, 33);
            return true;
        }

        @Override // androidx.emoji2.text.C3653h.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3662q getResult() {
            return this.f14447a;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface c {
        /* JADX INFO: renamed from: a */
        boolean mo15678a(CharSequence charSequence, int i10, int i11, C3660o c3660o);

        Object getResult();
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.h$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e {

        /* JADX INFO: renamed from: a */
        private int f14450a = 1;

        /* JADX INFO: renamed from: b */
        private final C3658m.a f14451b;

        /* JADX INFO: renamed from: c */
        private C3658m.a f14452c;

        /* JADX INFO: renamed from: d */
        private C3658m.a f14453d;

        /* JADX INFO: renamed from: e */
        private int f14454e;

        /* JADX INFO: renamed from: f */
        private int f14455f;

        /* JADX INFO: renamed from: g */
        private final boolean f14456g;

        /* JADX INFO: renamed from: h */
        private final int[] f14457h;

        e(C3658m.a aVar, boolean z10, int[] iArr) {
            this.f14451b = aVar;
            this.f14452c = aVar;
            this.f14456g = z10;
            this.f14457h = iArr;
        }

        /* JADX INFO: renamed from: d */
        private static boolean m15681d(int i10) {
            return i10 == 65039;
        }

        /* JADX INFO: renamed from: f */
        private static boolean m15682f(int i10) {
            return i10 == 65038;
        }

        /* JADX INFO: renamed from: g */
        private int m15683g() {
            this.f14450a = 1;
            this.f14452c = this.f14451b;
            this.f14455f = 0;
            return 1;
        }

        /* JADX INFO: renamed from: h */
        private boolean m15684h() {
            if (this.f14452c.m15717b().m15740j() || m15681d(this.f14454e)) {
                return true;
            }
            if (this.f14456g) {
                if (this.f14457h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f14457h, this.f14452c.m15717b().m15733b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        int m15685a(int i10) {
            C3658m.a aVarM15716a = this.f14452c.m15716a(i10);
            int iM15683g = 2;
            if (this.f14450a != 2) {
                if (aVarM15716a == null) {
                    iM15683g = m15683g();
                } else {
                    this.f14450a = 2;
                    this.f14452c = aVarM15716a;
                    this.f14455f = 1;
                }
            } else if (aVarM15716a != null) {
                this.f14452c = aVarM15716a;
                this.f14455f++;
            } else if (m15682f(i10)) {
                iM15683g = m15683g();
            } else if (!m15681d(i10)) {
                if (this.f14452c.m15717b() != null) {
                    iM15683g = 3;
                    if (this.f14455f != 1 || m15684h()) {
                        this.f14453d = this.f14452c;
                        m15683g();
                    } else {
                        iM15683g = m15683g();
                    }
                } else {
                    iM15683g = m15683g();
                }
            }
            this.f14454e = i10;
            return iM15683g;
        }

        /* JADX INFO: renamed from: b */
        C3660o m15686b() {
            return this.f14452c.m15717b();
        }

        /* JADX INFO: renamed from: c */
        C3660o m15687c() {
            return this.f14453d.m15717b();
        }

        /* JADX INFO: renamed from: e */
        boolean m15688e() {
            if (this.f14450a != 2 || this.f14452c.m15717b() == null) {
                return false;
            }
            return this.f14455f > 1 || m15684h();
        }
    }

    C3653h(C3658m c3658m, C3650e.j jVar, C3650e.e eVar, boolean z10, int[] iArr, Set set) {
        this.f14442a = jVar;
        this.f14443b = c3658m;
        this.f14444c = eVar;
        this.f14445d = z10;
        this.f14446e = iArr;
        m15673g(set);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m15667a(Editable editable, KeyEvent keyEvent, boolean z10) {
        AbstractC3654i[] abstractC3654iArr;
        if (m15672f(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!m15671e(selectionStart, selectionEnd) && (abstractC3654iArr = (AbstractC3654i[]) editable.getSpans(selectionStart, selectionEnd, AbstractC3654i.class)) != null && abstractC3654iArr.length > 0) {
            for (AbstractC3654i abstractC3654i : abstractC3654iArr) {
                int spanStart = editable.getSpanStart(abstractC3654i);
                int spanEnd = editable.getSpanEnd(abstractC3654i);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    static boolean m15668b(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (m15671e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                iMax = a.m15676a(editable, selectionStart, Math.max(i10, 0));
                iMin = a.m15677b(editable, selectionEnd, Math.max(i11, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i10, 0);
                iMin = Math.min(selectionEnd + i11, editable.length());
            }
            AbstractC3654i[] abstractC3654iArr = (AbstractC3654i[]) editable.getSpans(iMax, iMin, AbstractC3654i.class);
            if (abstractC3654iArr != null && abstractC3654iArr.length > 0) {
                for (AbstractC3654i abstractC3654i : abstractC3654iArr) {
                    int spanStart = editable.getSpanStart(abstractC3654i);
                    int spanEnd = editable.getSpanEnd(abstractC3654i);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    static boolean m15669c(Editable editable, int i10, KeyEvent keyEvent) {
        boolean zM15667a;
        if (i10 != 67) {
            zM15667a = i10 != 112 ? false : m15667a(editable, keyEvent, true);
        } else {
            zM15667a = m15667a(editable, keyEvent, false);
        }
        if (!zM15667a) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m15670d(CharSequence charSequence, int i10, int i11, C3660o c3660o) {
        if (c3660o.m15735d() == 0) {
            c3660o.m15743m(this.f14444c.mo15634a(charSequence, i10, i11, c3660o.m15738h()));
        }
        return c3660o.m15735d() == 2;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m15671e(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m15672f(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX INFO: renamed from: g */
    private void m15673g(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m15674i(str, 0, str.length(), 1, true, new d(str));
        }
    }

    /* JADX INFO: renamed from: i */
    private Object m15674i(CharSequence charSequence, int i10, int i11, int i12, boolean z10, c cVar) {
        int iCharCount;
        e eVar = new e(this.f14443b.m15713f(), this.f14445d, this.f14446e);
        int i13 = 0;
        boolean zMo15678a = true;
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        loop0: while (true) {
            iCharCount = i10;
            while (true) {
                if (i10 >= i11 || i13 >= i12 || !zMo15678a) {
                    break loop0;
                }
                int iM15685a = eVar.m15685a(iCodePointAt);
                if (iM15685a == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i10 = iCharCount;
                } else if (iM15685a == 2) {
                    i10 += Character.charCount(iCodePointAt);
                    if (i10 < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, i10);
                    }
                } else if (iM15685a != 3) {
                }
            }
            if (z10 || !m15670d(charSequence, iCharCount, i10, eVar.m15687c())) {
                zMo15678a = cVar.mo15678a(charSequence, iCharCount, i10, eVar.m15687c());
                i13++;
            }
        }
        if (eVar.m15688e() && i13 < i12 && zMo15678a && (z10 || !m15670d(charSequence, iCharCount, i10, eVar.m15686b()))) {
            cVar.mo15678a(charSequence, iCharCount, i10, eVar.m15686b());
        }
        return cVar.getResult();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    CharSequence m15675h(CharSequence charSequence, int i10, int i11, int i12, boolean z10) throws Throwable {
        C3662q c3662q;
        CharSequence charSequence2;
        Throwable th;
        int i13;
        int i14;
        C3659n c3659n;
        AbstractC3654i[] abstractC3654iArr;
        int i15;
        int spanStart;
        boolean z11 = charSequence instanceof C3659n;
        if (z11) {
            ((C3659n) charSequence).m15726a();
        }
        if (z11) {
            c3662q = new C3662q((Spannable) charSequence);
            if (c3662q != null) {
                for (AbstractC3654i abstractC3654i : abstractC3654iArr) {
                    spanStart = c3662q.getSpanStart(abstractC3654i);
                    int spanEnd = c3662q.getSpanEnd(abstractC3654i);
                    if (spanStart != i11) {
                        c3662q.removeSpan(abstractC3654i);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14) {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
                c3659n = (C3659n) charSequence2;
                c3659n.m15727d();
            } else {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
                c3659n = (C3659n) charSequence2;
                c3659n.m15727d();
            }
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    c3662q = new C3662q((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z11) {
                        throw th;
                    }
                    ((C3659n) charSequence2).m15727d();
                    throw th;
                }
            } else {
                c3662q = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, AbstractC3654i.class) > i11) ? null : new C3662q(charSequence);
            }
            if (c3662q != null && (abstractC3654iArr = (AbstractC3654i[]) c3662q.getSpans(i10, i11, AbstractC3654i.class)) != null && abstractC3654iArr.length > 0) {
                while (i15 < r5) {
                    spanStart = c3662q.getSpanStart(abstractC3654i);
                    int spanEnd2 = c3662q.getSpanEnd(abstractC3654i);
                    if (spanStart != i11) {
                        c3662q.removeSpan(abstractC3654i);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd2, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14 && i13 < charSequence.length()) {
                if (i12 != Integer.MAX_VALUE && c3662q != null) {
                    i12 -= ((AbstractC3654i[]) c3662q.getSpans(0, c3662q.length(), AbstractC3654i.class)).length;
                }
                charSequence2 = charSequence;
                try {
                    C3662q c3662q2 = (C3662q) m15674i(charSequence2, i13, i14, i12, z10, new b(c3662q, this.f14442a));
                    if (c3662q2 == null) {
                        if (z11) {
                            c3659n = (C3659n) charSequence2;
                        }
                        return charSequence2;
                    }
                    Spannable spannableM15749b = c3662q2.m15749b();
                    if (z11) {
                        ((C3659n) charSequence2).m15727d();
                    }
                    return spannableM15749b;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z11) {
                        throw th;
                    }
                    ((C3659n) charSequence2).m15727d();
                    throw th;
                }
            }
            charSequence2 = charSequence;
            if (!z11) {
                return charSequence2;
            }
            c3659n = (C3659n) charSequence2;
            c3659n.m15727d();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z11) {
            throw th;
        }
        ((C3659n) charSequence2).m15727d();
        throw th;
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.h$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d implements c {

        /* JADX INFO: renamed from: a */
        private final String f14449a;

        d(String str) {
            this.f14449a = str;
        }

        @Override // androidx.emoji2.text.C3653h.c
        /* JADX INFO: renamed from: a */
        public boolean mo15678a(CharSequence charSequence, int i10, int i11, C3660o c3660o) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f14449a)) {
                return true;
            }
            c3660o.m15742l(true);
            return false;
        }

        @Override // androidx.emoji2.text.C3653h.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d getResult() {
            return this;
        }
    }
}
