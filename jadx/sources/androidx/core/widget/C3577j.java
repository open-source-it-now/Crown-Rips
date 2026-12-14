package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import p156N.C1628d;
import p156N.InterfaceC1595G;

/* JADX INFO: renamed from: androidx.core.widget.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3577j implements InterfaceC1595G {
    /* JADX INFO: renamed from: b */
    private static CharSequence m14795b(Context context, ClipData.Item item, int i10) {
        if ((i10 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    /* JADX INFO: renamed from: c */
    private static void m14796c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // p156N.InterfaceC1595G
    /* JADX INFO: renamed from: a */
    public C1628d mo5998a(View view, C1628d c1628d) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c1628d);
        }
        if (c1628d.m6251d() == 2) {
            return c1628d;
        }
        ClipData clipDataM6249b = c1628d.m6249b();
        int iM6250c = c1628d.m6250c();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z10 = false;
        for (int i10 = 0; i10 < clipDataM6249b.getItemCount(); i10++) {
            CharSequence charSequenceM14795b = m14795b(context, clipDataM6249b.getItemAt(i10), iM6250c);
            if (charSequenceM14795b != null) {
                if (z10) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceM14795b);
                } else {
                    m14796c(editable, charSequenceM14795b);
                    z10 = true;
                }
            }
        }
        return null;
    }
}
