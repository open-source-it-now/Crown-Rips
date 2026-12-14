package p378f1;

import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: renamed from: f1.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6417o {
    /* JADX INFO: renamed from: a */
    public static void m27367a(Matrix matrix, float f10, float f11, float f12, float f13, float f14) {
        if (f12 != 0.0f) {
            matrix.preRotate(f12);
        }
        if (f11 != 0.0f) {
            m27370d(matrix, f14);
        }
        if (f10 != 0.0f) {
            m27369c(matrix, f13);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m27368b(Matrix matrix, PointF pointF, PointF pointF2, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        matrix.reset();
        if (pointF2 != null) {
            float f17 = pointF2.x;
            if (f17 != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f17, pointF2.y);
            }
        }
        if (f14 != 0.0f) {
            matrix.preRotate(f14);
        }
        if (f13 != 0.0f) {
            m27370d(matrix, f16);
        }
        if (f12 != 0.0f) {
            m27369c(matrix, f15);
        }
        if (f10 != 1.0f || f11 != 1.0f) {
            matrix.preScale(f10, f11);
        }
        if (pointF != null) {
            float f18 = pointF.x;
            if (f18 == 0.0f && pointF.y == 0.0f) {
                return;
            }
            matrix.preTranslate(-f18, -pointF.y);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m27369c(Matrix matrix, float f10) {
        matrix.preScale(1.0f, f10);
    }

    /* JADX INFO: renamed from: d */
    private static void m27370d(Matrix matrix, float f10) {
        matrix.preScale(f10, 1.0f);
    }
}
