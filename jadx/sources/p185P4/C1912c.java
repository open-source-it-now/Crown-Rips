package p185P4;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import androidx.collection.C3503q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: P4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1912c {

    /* JADX INFO: renamed from: a */
    private final C3503q f6822a = new C3503q();

    /* JADX INFO: renamed from: b */
    private final C3503q f6823b = new C3503q();

    /* JADX INFO: renamed from: a */
    private static void m7388a(C1912c c1912c, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c1912c.m7392e(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c1912c.m7393f(objectAnimator.getPropertyName(), C1913d.m7394a(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1912c m7389b(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return m7390c(context, resourceId);
    }

    /* JADX INFO: renamed from: c */
    public static C1912c m7390c(Context context, int i10) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i10);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m7391d(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m7391d(arrayList);
        } catch (Exception e10) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i10), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static C1912c m7391d(List list) {
        C1912c c1912c = new C1912c();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            m7388a(c1912c, (Animator) list.get(i10));
        }
        return c1912c;
    }

    /* JADX INFO: renamed from: e */
    public void m7392e(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f6823b.put(str, propertyValuesHolderArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1912c) {
            return this.f6822a.equals(((C1912c) obj).f6822a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m7393f(String str, C1913d c1913d) {
        this.f6822a.put(str, c1913d);
    }

    public int hashCode() {
        return this.f6822a.hashCode();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f6822a + "}\n";
    }
}
