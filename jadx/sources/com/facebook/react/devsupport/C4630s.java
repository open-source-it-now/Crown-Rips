package com.facebook.react.devsupport;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4685m;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0143d;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.devsupport.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4630s implements InterfaceC0143d {

    /* JADX INFO: renamed from: d */
    public static final a f18636d = new a(null);

    /* JADX INFO: renamed from: e */
    private static boolean f18637e = true;

    /* JADX INFO: renamed from: a */
    private final InterfaceC4637v0 f18638a;

    /* JADX INFO: renamed from: b */
    private TextView f18639b;

    /* JADX INFO: renamed from: c */
    private PopupWindow f18640c;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C4630s(InterfaceC4637v0 reactInstanceDevHelper) {
        Intrinsics.checkNotNullParameter(reactInstanceDevHelper, "reactInstanceDevHelper");
        this.f18638a = reactInstanceDevHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m20400j(C4630s c4630s) {
        c4630s.m20401k();
    }

    /* JADX INFO: renamed from: k */
    private final void m20401k() {
        PopupWindow popupWindow = this.f18640c;
        if (popupWindow != null && popupWindow.isShowing()) {
            popupWindow.dismiss();
            this.f18640c = null;
            this.f18639b = null;
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m20402l(String str, Double d10, Double d11, boolean z10) {
        PopupWindow popupWindow = this.f18640c;
        if (popupWindow == null || !popupWindow.isShowing()) {
            Activity activityMo1099a = this.f18638a.mo1099a();
            if (activityMo1099a == null) {
                AbstractC1026a.m3959j("ReactNative", "Unable to display loading message because react activity isn't available");
                return;
            }
            try {
                Rect rect = new Rect();
                activityMo1099a.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                int i10 = rect.top;
                Object systemService = activityMo1099a.getSystemService("layout_inflater");
                Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View viewInflate = ((LayoutInflater) systemService).inflate(AbstractC4685m.f18817b, (ViewGroup) null);
                Intrinsics.m34620e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) viewInflate;
                TextView textView = (TextView) viewGroup.findViewById(AbstractC4683k.f18809u);
                textView.setText(str);
                Button button = (Button) viewGroup.findViewById(AbstractC4683k.f18803o);
                if (z10) {
                    button.setVisibility(0);
                } else {
                    button.setVisibility(8);
                }
                int iDoubleValue = d10 != null ? (int) d10.doubleValue() : -1;
                int iDoubleValue2 = d11 != null ? (int) d11.doubleValue() : Color.rgb(64, 64, 64);
                textView.setTextColor(iDoubleValue);
                viewGroup.setBackgroundColor(iDoubleValue2);
                if (z10) {
                    button.setTextColor(iDoubleValue);
                    int iRgb = Color.rgb((int) (((double) Color.red(iDoubleValue2)) * 0.7d), (int) (((double) Color.green(iDoubleValue2)) * 0.7d), (int) (((double) Color.blue(iDoubleValue2)) * 0.7d));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(iRgb);
                    gradientDrawable.setCornerRadius(15 * viewGroup.getResources().getDisplayMetrics().density);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.q
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C4630s.m20403m(this.f18630a, view);
                        }
                    });
                }
                viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C4630s.m20404n(this.f18634a, view);
                    }
                });
                PopupWindow popupWindow2 = new PopupWindow(viewGroup, -1, -2);
                popupWindow2.showAtLocation(activityMo1099a.getWindow().getDecorView(), 0, 0, i10);
                this.f18639b = textView;
                this.f18640c = popupWindow2;
            } catch (WindowManager.BadTokenException unused) {
                AbstractC1026a.m3959j("ReactNative", "Unable to display loading message because react activity isn't active, message: " + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m20403m(C4630s c4630s, View view) {
        c4630s.m20401k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m20404n(C4630s c4630s, View view) {
        c4630s.m20401k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m20405o(C4630s c4630s, String str, Double d10, Double d11, Boolean bool) {
        c4630s.m20402l(str, d10, d11, bool != null ? bool.booleanValue() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m20406p(Integer num, Integer num2, Integer num3, C4630s c4630s, String str) {
        String str2;
        if (num != null) {
            C8014J c8014j = C8014J.f30729a;
            str2 = String.format(Locale.getDefault(), " %d%%", Arrays.copyOf(new Object[]{num}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        } else if (num2 == null || num3 == null || num3.intValue() <= 0) {
            str2 = "";
        } else {
            C8014J c8014j2 = C8014J.f30729a;
            str2 = String.format(Locale.getDefault(), " %.1f%%", Arrays.copyOf(new Object[]{Float.valueOf((num2.intValue() / num3.intValue()) * 100)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        }
        TextView textView = c4630s.f18639b;
        if (textView != null) {
            if (str == null) {
                str = "Loading";
            }
            textView.setText(str + str2 + "…");
        }
    }

    @Override // p016B3.InterfaceC0143d
    /* JADX INFO: renamed from: b */
    public void mo574b() {
        if (f18637e) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.o
                @Override // java.lang.Runnable
                public final void run() {
                    C4630s.m20400j(this.f18617a);
                }
            });
        }
    }

    @Override // p016B3.InterfaceC0143d
    /* JADX INFO: renamed from: c */
    public void mo575c(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        mo576d(message, null, null, Boolean.FALSE);
    }

    @Override // p016B3.InterfaceC0143d
    /* JADX INFO: renamed from: d */
    public void mo576d(final String message, final Double d10, final Double d11, final Boolean bool) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (f18637e) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.p
                @Override // java.lang.Runnable
                public final void run() {
                    C4630s.m20405o(this.f18622a, message, d10, d11, bool);
                }
            });
        }
    }

    @Override // p016B3.InterfaceC0143d
    /* JADX INFO: renamed from: e */
    public void mo577e(final String str, final Integer num, final Integer num2, final Integer num3) {
        if (f18637e) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.n
                @Override // java.lang.Runnable
                public final void run() {
                    C4630s.m20406p(num3, num, num2, this, str);
                }
            });
        }
    }
}
