package p363e0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.C3650e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: e0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C6093d implements InputFilter {

    /* JADX INFO: renamed from: a */
    private final TextView f23047a;

    /* JADX INFO: renamed from: b */
    private C3650e.f f23048b;

    /* JADX INFO: renamed from: e0.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends C3650e.f {

        /* JADX INFO: renamed from: a */
        private final Reference f23049a;

        /* JADX INFO: renamed from: b */
        private final Reference f23050b;

        a(TextView textView, C6093d c6093d) {
            this.f23049a = new WeakReference(textView);
            this.f23050b = new WeakReference(c6093d);
        }

        /* JADX INFO: renamed from: c */
        private boolean m25834c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.C3650e.f
        /* JADX INFO: renamed from: b */
        public void mo13648b() {
            CharSequence text;
            CharSequence charSequenceM15650p;
            super.mo13648b();
            TextView textView = (TextView) this.f23049a.get();
            if (m25834c(textView, (InputFilter) this.f23050b.get()) && textView.isAttachedToWindow() && text != (charSequenceM15650p = C3650e.m15637c().m15650p((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceM15650p);
                int selectionEnd = Selection.getSelectionEnd(charSequenceM15650p);
                textView.setText(charSequenceM15650p);
                if (charSequenceM15650p instanceof Spannable) {
                    C6093d.m25833b((Spannable) charSequenceM15650p, selectionStart, selectionEnd);
                }
            }
        }
    }

    C6093d(TextView textView) {
        this.f23047a = textView;
    }

    /* JADX INFO: renamed from: a */
    private C3650e.f m25832a() {
        if (this.f23048b == null) {
            this.f23048b = new a(this.f23047a, this);
        }
        return this.f23048b;
    }

    /* JADX INFO: renamed from: b */
    static void m25833b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r0 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (!this.f23047a.isInEditMode()) {
            int iM15645e = C3650e.m15637c().m15645e();
            if (iM15645e != 0) {
                if (iM15645e == 1) {
                    if ((i13 != 0 || i12 != 0 || spanned.length() != 0 || charSequence != this.f23047a.getText()) && charSequence != null) {
                        if (i10 != 0 || i11 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i10, i11);
                        }
                        return C3650e.m15637c().m15651q(charSequence, 0, charSequence.length());
                    }
                }
            }
            C3650e.m15637c().m15654t(m25832a());
            return charSequence;
        }
        return charSequence;
    }
}
