package p028C3;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.react.AbstractC4682j;
import com.facebook.react.AbstractC4775o;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.uimanager.C4842e;
import com.facebook.react.uimanager.C4878z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p024C.C0226e;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p156N.InterfaceC1593F;

/* JADX INFO: renamed from: C3.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0297n {

    /* JADX INFO: renamed from: i */
    public static final a f1160i = new a(null);

    /* JADX INFO: renamed from: j */
    private static final int f1161j = Color.parseColor("#6C6C6C");

    /* JADX INFO: renamed from: k */
    private static final float f1162k = 12.0f;

    /* JADX INFO: renamed from: l */
    private static final float f1163l = 10.0f;

    /* JADX INFO: renamed from: m */
    private static final float f1164m = 15.0f;

    /* JADX INFO: renamed from: n */
    private static final Typeface f1165n = Typeface.create("sans-serif", 1);

    /* JADX INFO: renamed from: a */
    private final Context f1166a;

    /* JADX INFO: renamed from: b */
    private final Function0 f1167b;

    /* JADX INFO: renamed from: c */
    private final Dialog f1168c;

    /* JADX INFO: renamed from: d */
    private TextView f1169d;

    /* JADX INFO: renamed from: e */
    private TextView f1170e;

    /* JADX INFO: renamed from: f */
    private TextView f1171f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f1172g;

    /* JADX INFO: renamed from: h */
    private TextView f1173h;

    /* JADX INFO: renamed from: C3.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: C3.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends ColorDrawable {
        b() {
            super(0);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) C0297n.this.m1132i(10.0f);
        }
    }

    public C0297n(Context context, Function0 onButtonPress) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onButtonPress, "onButtonPress");
        this.f1166a = context;
        this.f1167b = onButtonPress;
        C4842e.m21125g(context);
        this.f1168c = m1130g();
    }

    /* JADX INFO: renamed from: d */
    private final Dialog m1127d(float f10, final float f11) {
        View decorView;
        final Dialog dialog = new Dialog(this.f1166a, AbstractC4775o.f19023a);
        dialog.requestWindowFeature(1);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        dialog.setCancelable(false);
        Window window3 = dialog.getWindow();
        if (window3 != null) {
            WindowManager.LayoutParams attributes = window3.getAttributes();
            if (attributes != null) {
                attributes.width = -2;
                attributes.height = -2;
                attributes.gravity = 8388661;
                attributes.x = (int) f10;
                attributes.y = (int) f11;
            } else {
                attributes = null;
            }
            window3.setAttributes(attributes);
        }
        Window window4 = dialog.getWindow();
        if (window4 != null && (decorView = window4.getDecorView()) != null) {
            AbstractC1618W.m6128u0(decorView, new InterfaceC1593F() { // from class: C3.m
                @Override // p156N.InterfaceC1593F
                /* JADX INFO: renamed from: a */
                public final C1669x0 mo1123a(View view, C1669x0 c1669x0) {
                    return C0297n.m1128e(f11, dialog, view, c1669x0);
                }
            });
        }
        return dialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final C1669x0 m1128e(float f10, Dialog dialog, View view, C1669x0 windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        C0226e c0226eM6400f = windowInsets.m6400f(C1669x0.o.m6462h());
        Intrinsics.checkNotNullExpressionValue(c0226eM6400f, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.m34620e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.y = c0226eM6400f.f887b + ((int) f10);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setAttributes(layoutParams2);
        }
        return C1669x0.f5461b;
    }

    /* JADX INFO: renamed from: f */
    private final LinearLayout m1129f() {
        LinearLayout linearLayout = new LinearLayout(this.f1166a);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int iM1132i = (int) m1132i(14.0f);
        int iM1132i2 = (int) m1132i(7.0f);
        linearLayout.setPadding(iM1132i, iM1132i2, iM1132i, iM1132i2);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadius(m1132i(14.5f));
        gradientDrawable.setAlpha(102);
        gradientDrawable.setStroke((int) m1132i(1.0f), f1161j);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setShowDividers(2);
        linearLayout.setDividerDrawable(new b());
        return linearLayout;
    }

    /* JADX INFO: renamed from: g */
    private final Dialog m1130g() {
        TextView textView = new TextView(this.f1166a);
        textView.setWidth((int) m1132i(12.0f));
        textView.setHeight((int) m1132i(12.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-65536);
        textView.setBackground(gradientDrawable);
        this.f1169d = textView;
        LinearLayout linearLayout = new LinearLayout(this.f1166a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding((int) m1132i(2.0f), 0, 0, 0);
        TextView textView2 = new TextView(this.f1166a);
        float f10 = f1162k;
        textView2.setTextSize(f10);
        textView2.setTextColor(-1);
        Typeface typeface = f1165n;
        textView2.setTypeface(typeface);
        this.f1170e = textView2;
        TextView textView3 = new TextView(this.f1166a);
        textView3.setTextSize(f1163l);
        textView3.setTextColor(-1);
        textView3.setTypeface(typeface);
        this.f1171f = textView3;
        TextView textView4 = this.f1170e;
        WindowManager.LayoutParams layoutParams = null;
        if (textView4 == null) {
            Intrinsics.m34635t("statusLabel");
            textView4 = null;
        }
        linearLayout.addView(textView4);
        TextView textView5 = this.f1171f;
        if (textView5 == null) {
            Intrinsics.m34635t("tooltipLabel");
            textView5 = null;
        }
        linearLayout.addView(textView5);
        LinearLayout linearLayout2 = new LinearLayout(this.f1166a);
        linearLayout2.setPadding((int) m1132i(8.0f), 0, 0, 0);
        linearLayout2.setVisibility(8);
        this.f1172g = linearLayout2;
        TextView textView6 = new TextView(this.f1166a);
        textView6.setTextSize(f10);
        textView6.setTextColor(-1);
        textView6.setTypeface(typeface);
        Drawable drawable = textView6.getContext().getDrawable(AbstractC4682j.f18777a);
        if (drawable != null) {
            float f11 = f1164m;
            drawable.setBounds(0, 1, (int) m1132i(f11), ((int) m1132i(f11)) + 1);
        } else {
            drawable = null;
        }
        textView6.setCompoundDrawables(drawable, null, null, null);
        textView6.setCompoundDrawablePadding((int) m1132i(6.0f));
        this.f1173h = textView6;
        LinearLayout linearLayout3 = this.f1172g;
        if (linearLayout3 == null) {
            Intrinsics.m34635t("issuesContainer");
            linearLayout3 = null;
        }
        TextView textView7 = this.f1173h;
        if (textView7 == null) {
            Intrinsics.m34635t("issueCountLabel");
            textView7 = null;
        }
        linearLayout3.addView(textView7);
        LinearLayout linearLayoutM1129f = m1129f();
        linearLayoutM1129f.setOnClickListener(new View.OnClickListener() { // from class: C3.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0297n.m1131h(this.f1157a, view);
            }
        });
        TextView textView8 = this.f1169d;
        if (textView8 == null) {
            Intrinsics.m34635t("statusIndicator");
            textView8 = null;
        }
        linearLayoutM1129f.addView(textView8);
        linearLayoutM1129f.addView(linearLayout);
        LinearLayout linearLayout4 = this.f1172g;
        if (linearLayout4 == null) {
            Intrinsics.m34635t("issuesContainer");
            linearLayout4 = null;
        }
        linearLayoutM1129f.addView(linearLayout4);
        Dialog dialogM1127d = m1127d(m1132i(12.0f), m1132i(12.0f));
        dialogM1127d.setContentView(linearLayoutM1129f);
        Window window = dialogM1127d.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.flags |= 8;
                layoutParams = attributes;
            }
            window.setAttributes(layoutParams);
        }
        return dialogM1127d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m1131h(C0297n c0297n, View view) {
        c0297n.f1167b.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final float m1132i(float f10) {
        return C4878z.m21281i(f10);
    }

    /* JADX INFO: renamed from: j */
    public final void m1133j() {
        this.f1168c.hide();
    }

    /* JADX INFO: renamed from: k */
    public final void m1134k() {
        this.f1168c.show();
    }

    /* JADX INFO: renamed from: l */
    public final void m1135l(int i10) {
        TextView textView = this.f1173h;
        LinearLayout linearLayout = null;
        if (textView == null) {
            Intrinsics.m34635t("issueCountLabel");
            textView = null;
        }
        textView.setText(String.valueOf(i10));
        LinearLayout linearLayout2 = this.f1172g;
        if (linearLayout2 == null) {
            Intrinsics.m34635t("issuesContainer");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(i10 == 0 ? 8 : 0);
    }

    /* JADX INFO: renamed from: m */
    public final void m1136m(TracingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == TracingState.ENABLED_IN_CDP_MODE) {
            this.f1168c.hide();
            return;
        }
        TextView textView = null;
        if (state == TracingState.ENABLED_IN_BACKGROUND_MODE) {
            TextView textView2 = this.f1169d;
            if (textView2 == null) {
                Intrinsics.m34635t("statusIndicator");
                textView2 = null;
            }
            Drawable background = textView2.getBackground();
            Intrinsics.m34620e(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(-65536);
            TextView textView3 = this.f1170e;
            if (textView3 == null) {
                Intrinsics.m34635t("statusLabel");
                textView3 = null;
            }
            textView3.setText("Profiling Active");
            TextView textView4 = this.f1171f;
            if (textView4 == null) {
                Intrinsics.m34635t("tooltipLabel");
            } else {
                textView = textView4;
            }
            textView.setText(this.f1166a.getPackageManager().hasSystemFeature("android.hardware.touchscreen") ? "Tap to open" : "Press ☰ to open");
        } else {
            TextView textView5 = this.f1169d;
            if (textView5 == null) {
                Intrinsics.m34635t("statusIndicator");
                textView5 = null;
            }
            Drawable background2 = textView5.getBackground();
            Intrinsics.m34620e(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background2).setColor(-7829368);
            TextView textView6 = this.f1170e;
            if (textView6 == null) {
                Intrinsics.m34635t("statusLabel");
                textView6 = null;
            }
            textView6.setText("Profiling Stopped");
            TextView textView7 = this.f1171f;
            if (textView7 == null) {
                Intrinsics.m34635t("tooltipLabel");
            } else {
                textView = textView7;
            }
            textView.setText(this.f1166a.getPackageManager().hasSystemFeature("android.hardware.touchscreen") ? "Tap to restart" : "Press ☰ to restart");
        }
        this.f1168c.show();
    }
}
