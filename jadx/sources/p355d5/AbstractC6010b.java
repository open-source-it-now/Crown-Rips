package p355d5;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1787c;

/* JADX INFO: renamed from: d5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6010b {
    /* JADX INFO: renamed from: a */
    public static TypedValue m25543a(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25544b(Context context, int i10, boolean z10) {
        TypedValue typedValueM25543a = m25543a(context, i10);
        if (typedValueM25543a == null || typedValueM25543a.type != 18) {
            return z10;
        }
        return typedValueM25543a.data != 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m25545c(Context context, int i10, int i11) {
        TypedValue typedValueM25543a = m25543a(context, i10);
        return (int) ((typedValueM25543a == null || typedValueM25543a.type != 5) ? context.getResources().getDimension(i11) : typedValueM25543a.getDimension(context.getResources().getDisplayMetrics()));
    }

    /* JADX INFO: renamed from: d */
    public static int m25546d(Context context, int i10, int i11) {
        TypedValue typedValueM25543a = m25543a(context, i10);
        return (typedValueM25543a == null || typedValueM25543a.type != 16) ? i11 : typedValueM25543a.data;
    }

    /* JADX INFO: renamed from: e */
    public static int m25547e(Context context) {
        return m25545c(context, AbstractC1785a.f5927s, AbstractC1787c.f5961U);
    }

    /* JADX INFO: renamed from: f */
    public static int m25548f(Context context, int i10, String str) {
        return m25549g(context, i10, str).data;
    }

    /* JADX INFO: renamed from: g */
    public static TypedValue m25549g(Context context, int i10, String str) {
        TypedValue typedValueM25543a = m25543a(context, i10);
        if (typedValueM25543a != null) {
            return typedValueM25543a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i10)));
    }

    /* JADX INFO: renamed from: h */
    public static TypedValue m25550h(View view, int i10) {
        return m25549g(view.getContext(), i10, view.getClass().getCanonicalName());
    }
}
