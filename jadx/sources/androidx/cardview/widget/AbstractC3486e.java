package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.cardview.widget.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3486e extends Drawable {

    /* JADX INFO: renamed from: a */
    private static final double f12992a = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    static float m14117a(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) f10) + ((1.0d - f12992a) * ((double) f11))) : f10;
    }

    /* JADX INFO: renamed from: b */
    static float m14118b(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) (f10 * 1.5f)) + ((1.0d - f12992a) * ((double) f11))) : f10 * 1.5f;
    }
}
