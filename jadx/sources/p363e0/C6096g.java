package p363e0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.C3650e;
import com.google.android.gms.common.api.Api;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: e0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C6096g implements TextWatcher {

    /* JADX INFO: renamed from: a */
    private final EditText f23058a;

    /* JADX INFO: renamed from: b */
    private final boolean f23059b;

    /* JADX INFO: renamed from: c */
    private C3650e.f f23060c;

    /* JADX INFO: renamed from: d */
    private int f23061d = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: e */
    private int f23062e = 0;

    /* JADX INFO: renamed from: f */
    private boolean f23063f = true;

    /* JADX INFO: renamed from: e0.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends C3650e.f {

        /* JADX INFO: renamed from: a */
        private final Reference f23064a;

        a(EditText editText) {
            this.f23064a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.C3650e.f
        /* JADX INFO: renamed from: b */
        public void mo13648b() {
            super.mo13648b();
            C6096g.m25856b((EditText) this.f23064a.get(), 1);
        }
    }

    C6096g(EditText editText, boolean z10) {
        this.f23058a = editText;
        this.f23059b = z10;
    }

    /* JADX INFO: renamed from: a */
    private C3650e.f m25855a() {
        if (this.f23060c == null) {
            this.f23060c = new a(this.f23058a);
        }
        return this.f23060c;
    }

    /* JADX INFO: renamed from: b */
    static void m25856b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C3650e.m15637c().m15650p(editableText);
            C6093d.m25833b(editableText, selectionStart, selectionEnd);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m25857d() {
        if (this.f23063f) {
            return (this.f23059b || C3650e.m15641i()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m25858c(boolean z10) {
        if (this.f23063f != z10) {
            if (this.f23060c != null) {
                C3650e.m15637c().m15655u(this.f23060c);
            }
            this.f23063f = z10;
            if (z10) {
                m25856b(this.f23058a, C3650e.m15637c().m15645e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f23058a.isInEditMode() || m25857d() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM15645e = C3650e.m15637c().m15645e();
        if (iM15645e != 0) {
            if (iM15645e == 1) {
                C3650e.m15637c().m15653s((Spannable) charSequence, i10, i10 + i12, this.f23061d, this.f23062e);
                return;
            } else if (iM15645e != 3) {
                return;
            }
        }
        C3650e.m15637c().m15654t(m25855a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
