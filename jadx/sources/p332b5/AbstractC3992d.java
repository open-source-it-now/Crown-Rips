package p332b5;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import p024C.AbstractC0228g;
import p173O4.AbstractC1794j;
import p338c0.C4056l;
import p355d5.AbstractC6010b;

/* JADX INFO: renamed from: b5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3992d {
    /* JADX INFO: renamed from: a */
    private static float m18199a(String[] strArr, int i10) {
        float f10 = Float.parseFloat(strArr[i10]);
        if (f10 >= 0.0f && f10 <= 1.0f) {
            return f10;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f10);
    }

    /* JADX INFO: renamed from: b */
    private static String m18200b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* JADX INFO: renamed from: c */
    private static TimeInterpolator m18201c(String str) {
        if (!m18203e(str, "cubic-bezier")) {
            if (m18203e(str, "path")) {
                return new PathInterpolator(AbstractC0228g.m902e(m18200b(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] strArrSplit = m18200b(str, "cubic-bezier").split(",");
        if (strArrSplit.length == 4) {
            return new PathInterpolator(m18199a(strArrSplit, 0), m18199a(strArrSplit, 1), m18199a(strArrSplit, 2), m18199a(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m18202d(String str) {
        return m18203e(str, "cubic-bezier") || m18203e(str, "path");
    }

    /* JADX INFO: renamed from: e */
    private static boolean m18203e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("(");
        return str.startsWith(sb2.toString()) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: f */
    public static int m18204f(Context context, int i10, int i11) {
        return AbstractC6010b.m25546d(context, i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public static TimeInterpolator m18205g(Context context, int i10, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return m18202d(strValueOf) ? m18201c(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }

    /* JADX INFO: renamed from: h */
    public static C4056l m18206h(Context context, int i10, int i11) {
        TypedValue typedValueM25543a = AbstractC6010b.m25543a(context, i10);
        TypedArray typedArrayObtainStyledAttributes = typedValueM25543a == null ? context.obtainStyledAttributes(null, AbstractC1794j.f6186M2, 0, i11) : context.obtainStyledAttributes(typedValueM25543a.resourceId, AbstractC1794j.f6186M2);
        C4056l c4056l = new C4056l();
        try {
            float f10 = typedArrayObtainStyledAttributes.getFloat(AbstractC1794j.f6198O2, Float.MIN_VALUE);
            if (f10 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f11 = typedArrayObtainStyledAttributes.getFloat(AbstractC1794j.f6192N2, Float.MIN_VALUE);
            if (f11 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            c4056l.m18350h(f10);
            c4056l.m18348f(f11);
            typedArrayObtainStyledAttributes.recycle();
            return c4056l;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
