package p269W4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.facebook.imageutils.JfifUtil;
import p024C.AbstractC0225d;
import p355d5.AbstractC6010b;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: W4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2753a {
    /* JADX INFO: renamed from: a */
    public static int m10683a(int i10, int i11) {
        return AbstractC0225d.m887k(i10, (Color.alpha(i10) * i11) / JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: b */
    public static int m10684b(Context context, int i10, int i11) {
        Integer numM10688f = m10688f(context, i10);
        return numM10688f != null ? numM10688f.intValue() : i11;
    }

    /* JADX INFO: renamed from: c */
    public static int m10685c(Context context, int i10, String str) {
        return m10694l(context, AbstractC6010b.m25549g(context, i10, str));
    }

    /* JADX INFO: renamed from: d */
    public static int m10686d(View view, int i10) {
        return m10694l(view.getContext(), AbstractC6010b.m25550h(view, i10));
    }

    /* JADX INFO: renamed from: e */
    public static int m10687e(View view, int i10, int i11) {
        return m10684b(view.getContext(), i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public static Integer m10688f(Context context, int i10) {
        TypedValue typedValueM25543a = AbstractC6010b.m25543a(context, i10);
        if (typedValueM25543a != null) {
            return Integer.valueOf(m10694l(context, typedValueM25543a));
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m10689g(Context context, int i10) {
        TypedValue typedValueM25543a = AbstractC6010b.m25543a(context, i10);
        if (typedValueM25543a == null) {
            return null;
        }
        int i11 = typedValueM25543a.resourceId;
        if (i11 != 0) {
            return AbstractC9471b.m40256e(context, i11);
        }
        int i12 = typedValueM25543a.data;
        if (i12 != 0) {
            return ColorStateList.valueOf(i12);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m10690h(int i10) {
        return i10 != 0 && AbstractC0225d.m880d(i10) > 0.5d;
    }

    /* JADX INFO: renamed from: i */
    public static int m10691i(int i10, int i11) {
        return AbstractC0225d.m883g(i11, i10);
    }

    /* JADX INFO: renamed from: j */
    public static int m10692j(int i10, int i11, float f10) {
        return m10691i(i10, AbstractC0225d.m887k(i11, Math.round(Color.alpha(i11) * f10)));
    }

    /* JADX INFO: renamed from: k */
    public static int m10693k(View view, int i10, int i11, float f10) {
        return m10692j(m10686d(view, i10), m10686d(view, i11), f10);
    }

    /* JADX INFO: renamed from: l */
    private static int m10694l(Context context, TypedValue typedValue) {
        int i10 = typedValue.resourceId;
        return i10 != 0 ? AbstractC9471b.m40255d(context, i10) : typedValue.data;
    }
}
