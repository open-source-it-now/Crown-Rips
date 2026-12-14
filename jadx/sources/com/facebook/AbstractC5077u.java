package com.facebook;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.activity.result.InterfaceC3315d;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import p050E1.AbstractC0504a;
import p050E1.AbstractC0509f;
import p366e3.C6106B;
import p415i1.C6797P;
import p430j3.C7754a;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: com.facebook.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5077u extends Button {

    /* JADX INFO: renamed from: a */
    private final String f20187a;

    /* JADX INFO: renamed from: b */
    private final String f20188b;

    /* JADX INFO: renamed from: c */
    private View.OnClickListener f20189c;

    /* JADX INFO: renamed from: d */
    private View.OnClickListener f20190d;

    /* JADX INFO: renamed from: e */
    private boolean f20191e;

    /* JADX INFO: renamed from: f */
    private int f20192f;

    /* JADX INFO: renamed from: i */
    private int f20193i;

    /* JADX INFO: renamed from: n */
    private C6106B f20194n;

    /* JADX INFO: renamed from: o */
    private final int f20195o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC5077u(Context context, AttributeSet attributeSet, int i10, int i11, String analyticsButtonCreatedEventName, String analyticsButtonTappedEventName) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyticsButtonCreatedEventName, "analyticsButtonCreatedEventName");
        Intrinsics.checkNotNullParameter(analyticsButtonTappedEventName, "analyticsButtonTappedEventName");
        i11 = i11 == 0 ? getDefaultStyleResource() : i11;
        mo19906c(context, attributeSet, i10, i11 == 0 ? AbstractC0509f.f1664c : i11);
        this.f20187a = analyticsButtonCreatedEventName;
        this.f20188b = analyticsButtonTappedEventName;
        setClickable(true);
        setFocusable(true);
    }

    /* JADX INFO: renamed from: g */
    private final void m22216g(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (isInEditMode()) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.background}, i10, i11);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        setBackgroundResource(resourceId);
                    } else {
                        setBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
                    }
                } else {
                    setBackgroundColor(AbstractC9471b.m40255d(context, AbstractC0504a.f1642a));
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m22217h(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.drawableLeft, R.attr.drawableTop, R.attr.drawableRight, R.attr.drawableBottom, R.attr.drawablePadding}, i10, i11);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
            try {
                setCompoundDrawablesWithIntrinsicBounds(typedArrayObtainStyledAttributes.getResourceId(0, 0), typedArrayObtainStyledAttributes.getResourceId(1, 0), typedArrayObtainStyledAttributes.getResourceId(2, 0), typedArrayObtainStyledAttributes.getResourceId(3, 0));
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
                typedArrayObtainStyledAttributes.recycle();
                setCompoundDrawablePadding(dimensionPixelSize);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m22218i(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom}, i10, i11);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
            try {
                setPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m22219j(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textColor}, i10, i11);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
            try {
                setTextColor(typedArrayObtainStyledAttributes.getColorStateList(0));
                typedArrayObtainStyledAttributes.recycle();
                TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.gravity}, i10, i11);
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
                try {
                    int i12 = typedArrayObtainStyledAttributes2.getInt(0, 17);
                    typedArrayObtainStyledAttributes2.recycle();
                    setGravity(i12);
                    TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize, R.attr.textStyle, R.attr.text}, i10, i11);
                    Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes3, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
                    try {
                        setTextSize(0, typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0));
                        setTypeface(Typeface.create(getTypeface(), 1));
                        String string = typedArrayObtainStyledAttributes3.getString(2);
                        typedArrayObtainStyledAttributes3.recycle();
                        setText(string);
                    } catch (Throwable th) {
                        typedArrayObtainStyledAttributes3.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th2;
                }
            } catch (Throwable th3) {
                typedArrayObtainStyledAttributes.recycle();
                throw th3;
            }
        } catch (Throwable th4) {
            C7754a.m33776b(th4, this);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m22220k() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            super.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractC5077u.m22221l(this.f20186a, view);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m22221l(AbstractC5077u this$0, View view) {
        if (C7754a.m33777c(AbstractC5077u.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.m22224e(this$0.getContext());
            View.OnClickListener onClickListener = this$0.f20190d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            View.OnClickListener onClickListener2 = this$0.f20189c;
            if (onClickListener2 != null) {
                onClickListener2.onClick(view);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, AbstractC5077u.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b */
    public void m22222b(View view) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            View.OnClickListener onClickListener = this.f20189c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: c */
    protected void mo19906c(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            m22216g(context, attributeSet, i10, i11);
            m22217h(context, attributeSet, i10, i11);
            m22218i(context, attributeSet, i10, i11);
            m22219j(context, attributeSet, i10, i11);
            m22220k();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: d */
    protected void m22223d(Context context) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6797P.f26979b.m29727a(context, null).m29722f(this.f20187a);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: e */
    protected void m22224e(Context context) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6797P.f26979b.m29727a(context, null).m29722f(this.f20188b);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: f */
    protected int m22225f(String str) {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return (int) Math.ceil(getPaint().measureText(str));
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    protected Activity getActivity() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Context context = getContext();
            while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (context instanceof Activity) {
                return (Activity) context;
            }
            throw new C5106z("Unable to get Activity.");
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    protected final String getAnalyticsButtonCreatedEventName() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f20187a;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    protected final String getAnalyticsButtonTappedEventName() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f20188b;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    public final InterfaceC3315d getAndroidxActivityResultRegistryOwner() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            ComponentCallbacks2 activity = getActivity();
            if (activity instanceof InterfaceC3315d) {
                return (InterfaceC3315d) activity;
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return this.f20191e ? this.f20192f : super.getCompoundPaddingLeft();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return this.f20191e ? this.f20193i : super.getCompoundPaddingRight();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    protected abstract int getDefaultRequestCode();

    protected int getDefaultStyleResource() {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return this.f20195o;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    public final Fragment getFragment() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            C6106B c6106b = this.f20194n;
            if (c6106b != null) {
                return c6106b.m25921c();
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    public final android.app.Fragment getNativeFragment() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            C6106B c6106b = this.f20194n;
            if (c6106b != null) {
                return c6106b.m25920b();
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    public int getRequestCode() {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return getDefaultRequestCode();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (isInEditMode()) {
                return;
            }
            m22223d(getContext());
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if ((getGravity() & 1) != 0) {
                int compoundPaddingLeft = getCompoundPaddingLeft();
                int compoundPaddingRight = getCompoundPaddingRight();
                int iMin = Math.min((((getWidth() - (getCompoundDrawablePadding() + compoundPaddingLeft)) - compoundPaddingRight) - m22225f(getText().toString())) / 2, (compoundPaddingLeft - getPaddingLeft()) / 2);
                this.f20192f = compoundPaddingLeft - iMin;
                this.f20193i = compoundPaddingRight + iMin;
                this.f20191e = true;
            }
            super.onDraw(canvas);
            this.f20191e = false;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    public final void setFragment(android.app.Fragment fragment) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.f20194n = new C6106B(fragment);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    protected void setInternalOnClickListener(View.OnClickListener onClickListener) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            this.f20190d = onClickListener;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            this.f20189c = onClickListener;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    public final void setFragment(Fragment fragment) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.f20194n = new C6106B(fragment);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
