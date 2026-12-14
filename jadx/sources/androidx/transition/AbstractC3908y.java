package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* JADX INFO: renamed from: androidx.transition.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3908y {

    /* JADX INFO: renamed from: a */
    private static final AbstractC3909z f15895a = new C3882D();

    /* JADX INFO: renamed from: b */
    static final Property f15896b = new a(Float.class, "translationAlpha");

    /* JADX INFO: renamed from: c */
    static final Property f15897c = new b(Rect.class, "clipBounds");

    /* JADX INFO: renamed from: androidx.transition.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(AbstractC3908y.m17667b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            AbstractC3908y.m17670e(view, f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.transition.y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m17666a(View view) {
        f15895a.m17678a(view);
    }

    /* JADX INFO: renamed from: b */
    static float m17667b(View view) {
        return f15895a.mo17531b(view);
    }

    /* JADX INFO: renamed from: c */
    static void m17668c(View view) {
        f15895a.m17679c(view);
    }

    /* JADX INFO: renamed from: d */
    static void m17669d(View view, int i10, int i11, int i12, int i13) {
        f15895a.mo17532d(view, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: e */
    static void m17670e(View view, float f10) {
        f15895a.mo17533e(view, f10);
    }

    /* JADX INFO: renamed from: f */
    static void m17671f(View view, int i10) {
        f15895a.mo17534f(view, i10);
    }

    /* JADX INFO: renamed from: g */
    static void m17672g(View view, Matrix matrix) {
        f15895a.mo17535g(view, matrix);
    }

    /* JADX INFO: renamed from: h */
    static void m17673h(View view, Matrix matrix) {
        f15895a.mo17536h(view, matrix);
    }
}
