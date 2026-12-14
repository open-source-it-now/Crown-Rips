package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.widget.TextView;
import p132L.AbstractC1278b;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: androidx.core.widget.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3576i {

    /* JADX INFO: renamed from: androidx.core.widget.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m14787a(TextView textView, int i10) {
            textView.setBreakStrategy(i10);
        }

        /* JADX INFO: renamed from: b */
        static void m14788b(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        /* JADX INFO: renamed from: c */
        static void m14789c(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        /* JADX INFO: renamed from: d */
        static void m14790d(TextView textView, int i10) {
            textView.setHyphenationFrequency(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static PrecomputedText.Params m14791a(TextView textView) {
            return textView.getTextMetricsParams();
        }

        /* JADX INFO: renamed from: b */
        static void m14792b(TextView textView, int i10) {
            textView.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {
        /* JADX INFO: renamed from: a */
        public static void m14793a(TextView textView, int i10, float f10) {
            textView.setLineHeight(i10, f10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d implements ActionMode.Callback {
        /* JADX INFO: renamed from: a */
        abstract ActionMode.Callback m14794a();
    }

    /* JADX INFO: renamed from: a */
    public static int m14772a(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* JADX INFO: renamed from: b */
    public static int m14773b(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* JADX INFO: renamed from: c */
    private static int m14774c(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC1278b.a m14775d(TextView textView) {
        return new AbstractC1278b.a(b.m14791a(textView));
    }

    /* JADX INFO: renamed from: e */
    public static void m14776e(TextView textView, ColorStateList colorStateList) {
        AbstractC1455f.m5377g(textView);
        a.m14788b(textView, colorStateList);
    }

    /* JADX INFO: renamed from: f */
    public static void m14777f(TextView textView, PorterDuff.Mode mode) {
        AbstractC1455f.m5377g(textView);
        a.m14789c(textView, mode);
    }

    /* JADX INFO: renamed from: g */
    public static void m14778g(TextView textView, int i10) {
        AbstractC1455f.m5374d(i10);
        b.m14792b(textView, i10);
    }

    /* JADX INFO: renamed from: h */
    public static void m14779h(TextView textView, int i10) {
        AbstractC1455f.m5374d(i10);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i10 - i11);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m14780i(TextView textView, int i10) {
        AbstractC1455f.m5374d(i10);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i10 != fontMetricsInt) {
            textView.setLineSpacing(i10 - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m14781j(TextView textView, int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.m14793a(textView, i10, f10);
        } else {
            m14780i(textView, Math.round(TypedValue.applyDimension(i10, f10, textView.getResources().getDisplayMetrics())));
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m14782k(TextView textView, AbstractC1278b abstractC1278b) {
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public static void m14783l(TextView textView, int i10) {
        textView.setTextAppearance(i10);
    }

    /* JADX INFO: renamed from: m */
    public static void m14784m(TextView textView, AbstractC1278b.a aVar) {
        textView.setTextDirection(m14774c(aVar.m4815d()));
        textView.getPaint().set(aVar.m4816e());
        a.m14787a(textView, aVar.m4813b());
        a.m14790d(textView, aVar.m4814c());
    }

    /* JADX INFO: renamed from: n */
    public static ActionMode.Callback m14785n(ActionMode.Callback callback) {
        return callback instanceof d ? ((d) callback).m14794a() : callback;
    }

    /* JADX INFO: renamed from: o */
    public static ActionMode.Callback m14786o(TextView textView, ActionMode.Callback callback) {
        return callback;
    }
}
