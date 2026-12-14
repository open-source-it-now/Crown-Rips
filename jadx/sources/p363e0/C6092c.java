package p363e0;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.C3650e;

/* JADX INFO: renamed from: e0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C6092c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    private final TextView f23045a;

    /* JADX INFO: renamed from: b */
    private final a f23046b;

    /* JADX INFO: renamed from: e0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean m25830a(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
            return C3650e.m15638f(inputConnection, editable, i10, i11, z10);
        }

        /* JADX INFO: renamed from: b */
        public void m25831b(EditorInfo editorInfo) {
            if (C3650e.m15641i()) {
                C3650e.m15637c().m15656v(editorInfo);
            }
        }
    }

    C6092c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    /* JADX INFO: renamed from: a */
    private Editable m25829a() {
        return this.f23045a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        return this.f23046b.m25830a(this, m25829a(), i10, i11, false) || super.deleteSurroundingText(i10, i11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        return this.f23046b.m25830a(this, m25829a(), i10, i11, true) || super.deleteSurroundingTextInCodePoints(i10, i11);
    }

    C6092c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, a aVar) {
        super(inputConnection, false);
        this.f23045a = textView;
        this.f23046b = aVar;
        aVar.m25831b(editorInfo);
    }
}
