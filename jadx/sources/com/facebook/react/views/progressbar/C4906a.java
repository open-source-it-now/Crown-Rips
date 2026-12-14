package com.facebook.react.views.progressbar;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.progressbar.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4906a extends FrameLayout {

    /* JADX INFO: renamed from: f */
    private static final a f19483f = new a(null);

    /* JADX INFO: renamed from: a */
    private Integer f19484a;

    /* JADX INFO: renamed from: b */
    private boolean f19485b;

    /* JADX INFO: renamed from: c */
    private boolean f19486c;

    /* JADX INFO: renamed from: d */
    private double f19487d;

    /* JADX INFO: renamed from: e */
    private ProgressBar f19488e;

    /* JADX INFO: renamed from: com.facebook.react.views.progressbar.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4906a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f19485b = true;
        this.f19486c = true;
    }

    private final void setColor(ProgressBar progressBar) {
        Drawable indeterminateDrawable = progressBar.isIndeterminate() ? progressBar.getIndeterminateDrawable() : progressBar.getProgressDrawable();
        if (indeterminateDrawable == null) {
            return;
        }
        Integer num = this.f19484a;
        if (num != null) {
            indeterminateDrawable.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        } else {
            indeterminateDrawable.clearColorFilter();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m21354a() {
        ProgressBar progressBar = this.f19488e;
        if (progressBar == null) {
            throw new JSApplicationIllegalArgumentException("setStyle() not called");
        }
        progressBar.setIndeterminate(this.f19485b);
        setColor(progressBar);
        progressBar.setProgress((int) (this.f19487d * ((double) 1000)));
        progressBar.setVisibility(this.f19486c ? 0 : 4);
    }

    public final boolean getAnimating$ReactAndroid_release() {
        return this.f19486c;
    }

    public final Integer getColor$ReactAndroid_release() {
        return this.f19484a;
    }

    public final boolean getIndeterminate$ReactAndroid_release() {
        return this.f19485b;
    }

    public final double getProgress$ReactAndroid_release() {
        return this.f19487d;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        String str = (String) getTag(AbstractC4683k.f18813y);
        if (str != null) {
            info.setViewIdResourceName(str);
        }
    }

    public final void setAnimating$ReactAndroid_release(boolean z10) {
        this.f19486c = z10;
    }

    public final void setColor$ReactAndroid_release(Integer num) {
        this.f19484a = num;
    }

    public final void setIndeterminate$ReactAndroid_release(boolean z10) {
        this.f19485b = z10;
    }

    public final void setProgress$ReactAndroid_release(double d10) {
        this.f19487d = d10;
    }

    public final void setStyle$ReactAndroid_release(String str) {
        ReactProgressBarViewManager.Companion c4905a = ReactProgressBarViewManager.INSTANCE;
        ProgressBar progressBarM21352a = c4905a.m21352a(getContext(), c4905a.m21353b(str));
        progressBarM21352a.setMax(1000);
        this.f19488e = progressBarM21352a;
        removeAllViews();
        addView(this.f19488e, new ViewGroup.LayoutParams(-1, -1));
    }
}
