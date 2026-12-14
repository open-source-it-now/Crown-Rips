package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3911b {

    /* JADX INFO: renamed from: a */
    Animatable2.AnimationCallback f15910a;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends Animatable2.AnimationCallback {
        a() {
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            AbstractC3911b.this.mo9639b(drawable);
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            AbstractC3911b.this.mo9640c(drawable);
        }
    }

    /* JADX INFO: renamed from: a */
    Animatable2.AnimationCallback m17680a() {
        if (this.f15910a == null) {
            this.f15910a = new a();
        }
        return this.f15910a;
    }

    /* JADX INFO: renamed from: b */
    public void mo9639b(Drawable drawable) {
    }

    /* JADX INFO: renamed from: c */
    public void mo9640c(Drawable drawable) {
    }
}
