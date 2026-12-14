package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import p156N.ViewTreeObserverOnPreDrawListenerC1599I;
import p377f0.AbstractC6400a;
import p377f0.AbstractC6401b;

/* JADX INFO: renamed from: androidx.fragment.app.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3702k {
    /* JADX INFO: renamed from: a */
    private static int m15960a(Fragment fragment, boolean z10, boolean z11) {
        if (z11) {
            return z10 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        }
        return z10 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    /* JADX INFO: renamed from: b */
    static a m15961b(Context context, Fragment fragment, boolean z10, boolean z11) {
        Animator animatorLoadAnimator;
        int nextTransition = fragment.getNextTransition();
        int iM15960a = m15960a(fragment, z10, z11);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(AbstractC6401b.f24668c) != null) {
            fragment.mContainer.setTag(AbstractC6401b.f24668c, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z10, iM15960a);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z10, iM15960a);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (iM15960a == 0 && nextTransition != 0) {
            iM15960a = m15963d(context, nextTransition, z10);
        }
        if (iM15960a != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM15960a));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM15960a);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM15960a);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e11) {
                        if (zEquals) {
                            throw e11;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM15960a);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM15960a);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static int m15962c(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: d */
    private static int m15963d(Context context, int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? AbstractC6400a.f24664e : AbstractC6400a.f24665f;
        }
        if (i10 == 8194) {
            return z10 ? AbstractC6400a.f24660a : AbstractC6400a.f24661b;
        }
        if (i10 == 8197) {
            return z10 ? m15962c(context, R.attr.activityCloseEnterAnimation) : m15962c(context, R.attr.activityCloseExitAnimation);
        }
        if (i10 == 4099) {
            return z10 ? AbstractC6400a.f24662c : AbstractC6400a.f24663d;
        }
        if (i10 != 4100) {
            return -1;
        }
        return z10 ? m15962c(context, R.attr.activityOpenEnterAnimation) : m15962c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        public final Animation f14733a;

        /* JADX INFO: renamed from: b */
        public final Animator f14734b;

        a(Animation animation) {
            this.f14733a = animation;
            this.f14734b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f14733a = null;
            this.f14734b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a */
        private final ViewGroup f14735a;

        /* JADX INFO: renamed from: b */
        private final View f14736b;

        /* JADX INFO: renamed from: c */
        private boolean f14737c;

        /* JADX INFO: renamed from: d */
        private boolean f14738d;

        /* JADX INFO: renamed from: e */
        private boolean f14739e;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f14739e = true;
            this.f14735a = viewGroup;
            this.f14736b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation) {
            this.f14739e = true;
            if (this.f14737c) {
                return !this.f14738d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f14737c = true;
                ViewTreeObserverOnPreDrawListenerC1599I.m6002a(this.f14735a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f14737c || !this.f14739e) {
                this.f14735a.endViewTransition(this.f14736b);
                this.f14738d = true;
            } else {
                this.f14739e = false;
                this.f14735a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f14739e = true;
            if (this.f14737c) {
                return !this.f14738d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f14737c = true;
                ViewTreeObserverOnPreDrawListenerC1599I.m6002a(this.f14735a, this);
            }
            return true;
        }
    }
}
