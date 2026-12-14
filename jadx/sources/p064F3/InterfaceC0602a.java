package p064F3;

import android.view.View;
import com.facebook.react.uimanager.C4878z;
import com.facebook.yoga.EnumC5097n;

/* JADX INFO: renamed from: F3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0602a {

    /* JADX INFO: renamed from: a */
    public static final a f2035a = a.f2036a;

    /* JADX INFO: renamed from: F3.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f2036a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final float m2391a(int i10) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode == 0) {
                return Float.POSITIVE_INFINITY;
            }
            return size;
        }

        /* JADX INFO: renamed from: b */
        public final float m2392b(int i10) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode == 1073741824) {
                return size;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC5097n m2393c(float f10, float f11) {
            if (f10 == f11) {
                return EnumC5097n.EXACTLY;
            }
            return Float.isInfinite(f11) ? EnumC5097n.UNDEFINED : EnumC5097n.AT_MOST;
        }

        /* JADX INFO: renamed from: d */
        public final float m2394d(float f10, float f11) {
            if (f10 == f11) {
                return C4878z.f19384a.m21287b(f11);
            }
            if (Float.isInfinite(f11)) {
                return Float.POSITIVE_INFINITY;
            }
            return C4878z.f19384a.m21287b(f11);
        }
    }

    /* JADX INFO: renamed from: a */
    static float m2387a(int i10) {
        return f2035a.m2392b(i10);
    }

    /* JADX INFO: renamed from: b */
    static float m2388b(int i10) {
        return f2035a.m2391a(i10);
    }

    /* JADX INFO: renamed from: c */
    static EnumC5097n m2389c(float f10, float f11) {
        return f2035a.m2393c(f10, f11);
    }

    /* JADX INFO: renamed from: d */
    static float m2390d(float f10, float f11) {
        return f2035a.m2394d(f10, f11);
    }
}
