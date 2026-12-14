package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import p377f0.AbstractC6402c;
import p390g0.C6631c;

/* JADX INFO: renamed from: androidx.fragment.app.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class LayoutInflaterFactory2C3707p implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a */
    final AbstractC3714w f14747a;

    LayoutInflaterFactory2C3707p(AbstractC3714w abstractC3714w) {
        this.f14747a = abstractC3714w;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        C3665C c3665cM16119w;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f14747a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6402c.f24669a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(AbstractC6402c.f24670b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC6402c.f24671c, -1);
        String string = typedArrayObtainStyledAttributes.getString(AbstractC6402c.f24672d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !AbstractC3705n.m15979b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM16097i0 = resourceId != -1 ? this.f14747a.m16097i0(resourceId) : null;
        if (fragmentM16097i0 == null && string != null) {
            fragmentM16097i0 = this.f14747a.m16099j0(string);
        }
        if (fragmentM16097i0 == null && id != -1) {
            fragmentM16097i0 = this.f14747a.m16097i0(id);
        }
        if (fragmentM16097i0 == null) {
            fragmentM16097i0 = this.f14747a.m16116t0().mo15982a(context.getClassLoader(), attributeValue);
            fragmentM16097i0.mFromLayout = true;
            fragmentM16097i0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentM16097i0.mContainerId = id;
            fragmentM16097i0.mTag = string;
            fragmentM16097i0.mInLayout = true;
            AbstractC3714w abstractC3714w = this.f14747a;
            fragmentM16097i0.mFragmentManager = abstractC3714w;
            fragmentM16097i0.mHost = abstractC3714w.m16118v0();
            fragmentM16097i0.onInflate(this.f14747a.m16118v0().m15984f(), attributeSet, fragmentM16097i0.mSavedFragmentState);
            c3665cM16119w = this.f14747a.m16098j(fragmentM16097i0);
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM16097i0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM16097i0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentM16097i0.mInLayout = true;
            AbstractC3714w abstractC3714w2 = this.f14747a;
            fragmentM16097i0.mFragmentManager = abstractC3714w2;
            fragmentM16097i0.mHost = abstractC3714w2.m16118v0();
            fragmentM16097i0.onInflate(this.f14747a.m16118v0().m15984f(), attributeSet, fragmentM16097i0.mSavedFragmentState);
            c3665cM16119w = this.f14747a.m16119w(fragmentM16097i0);
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM16097i0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        C6631c.m29030g(fragmentM16097i0, viewGroup);
        fragmentM16097i0.mContainer = viewGroup;
        c3665cM16119w.m15770m();
        c3665cM16119w.m15768j();
        View view2 = fragmentM16097i0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM16097i0.mView.getTag() == null) {
            fragmentM16097i0.mView.setTag(string);
        }
        fragmentM16097i0.mView.addOnAttachStateChangeListener(new a(c3665cM16119w));
        return fragmentM16097i0.mView;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C3665C f14748a;

        a(C3665C c3665c) {
            this.f14748a = c3665c;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentM15769k = this.f14748a.m15769k();
            this.f14748a.m15770m();
            AbstractC3689K.m15878n((ViewGroup) fragmentM15769k.mView.getParent(), LayoutInflaterFactory2C3707p.this.f14747a).m15887j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
