package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import p156N.AbstractC1618W;
import p156N.C1628d;

/* JADX INFO: renamed from: androidx.appcompat.widget.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3449w {

    /* JADX INFO: renamed from: androidx.appcompat.widget.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        /* JADX INFO: renamed from: a */
        static boolean m13815a(DragEvent dragEvent, TextView textView, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                AbstractC1618W.m6085Y(textView, new C1628d.a(dragEvent.getClipData(), 3).m6253a());
                return true;
            } finally {
                textView.endBatchEdit();
            }
        }

        /* JADX INFO: renamed from: b */
        static boolean m13816b(DragEvent dragEvent, View view, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            AbstractC1618W.m6085Y(view, new C1628d.a(dragEvent.getClipData(), 3).m6253a());
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m13812a(View view, DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && AbstractC1618W.m6137z(view) != null) {
            Activity activityM13814c = m13814c(view);
            if (activityM13814c == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? a.m13815a(dragEvent, (TextView) view, activityM13814c) : a.m13816b(dragEvent, view, activityM13814c);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    static boolean m13813b(TextView textView, int i10) {
        if (Build.VERSION.SDK_INT >= 31 || AbstractC1618W.m6137z(textView) == null || !(i10 == 16908322 || i10 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            AbstractC1618W.m6085Y(textView, new C1628d.a(primaryClip, 1).m6255c(i10 != 16908322 ? 1 : 0).m6253a());
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    static Activity m13814c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
