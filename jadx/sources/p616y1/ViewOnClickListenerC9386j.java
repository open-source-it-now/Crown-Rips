package p616y1;

import android.os.Bundle;
import android.view.View;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p415i1.C6797P;
import p430j3.C7754a;
import p466m1.C8253f;
import p578v1.C9208f;

/* JADX INFO: renamed from: y1.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC9386j implements View.OnClickListener {

    /* JADX INFO: renamed from: e */
    public static final a f35226e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final Set f35227f = new HashSet();

    /* JADX INFO: renamed from: a */
    private final View.OnClickListener f35228a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f35229b;

    /* JADX INFO: renamed from: c */
    private final WeakReference f35230c;

    /* JADX INFO: renamed from: d */
    private final String f35231d;

    /* JADX INFO: renamed from: y1.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final void m40005e(String str, String str2, float[] fArr) {
            if (C9381e.m39984f(str)) {
                new C6797P(C4322M.m19014m()).m29721e(str, str2);
            } else if (C9381e.m39983e(str)) {
                m40008h(str, str2, fArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final boolean m40006f(String str, final String str2) {
            final String strM39973d = C9378b.m39973d(str);
            if (strM39973d == null) {
                return false;
            }
            if (Intrinsics.m34617b(strM39973d, "other")) {
                return true;
            }
            C6124U.m26056F0(new Runnable() { // from class: y1.i
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC9386j.a.m40007g(strM39973d, str2);
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final void m40007g(String queriedEvent, String buttonText) {
            Intrinsics.checkNotNullParameter(queriedEvent, "$queriedEvent");
            Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
            ViewOnClickListenerC9386j.f35226e.m40005e(queriedEvent, buttonText, new float[0]);
        }

        /* JADX INFO: renamed from: h */
        private final void m40008h(String str, String str2, float[] fArr) {
            Bundle bundle = new Bundle();
            try {
                bundle.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb2 = new StringBuilder();
                for (float f10 : fArr) {
                    sb2.append(f10);
                    sb2.append(",");
                }
                jSONObject.put("dense", sb2.toString());
                jSONObject.put("button_text", str2);
                bundle.putString("metadata", jSONObject.toString());
                C4326Q.c cVar = C4326Q.f17270n;
                C8014J c8014j = C8014J.f30729a;
                String str3 = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{C4322M.m19015n()}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
                C4326Q c4326qM19097A = cVar.m19097A(null, str3, null, null);
                c4326qM19097A.m19056J(bundle);
                c4326qM19097A.m19059k();
            } catch (JSONException unused) {
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m40009d(View hostView, View rootView, String activityName) {
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            int iHashCode = hostView.hashCode();
            if (ViewOnClickListenerC9386j.m39998b().contains(Integer.valueOf(iHashCode))) {
                return;
            }
            C8253f.m35355r(hostView, new ViewOnClickListenerC9386j(hostView, rootView, activityName, null));
            ViewOnClickListenerC9386j.m39998b().add(Integer.valueOf(iHashCode));
        }

        private a() {
        }
    }

    public /* synthetic */ ViewOnClickListenerC9386j(View view, View view2, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, view2, str);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ Set m39998b() {
        if (C7754a.m33777c(ViewOnClickListenerC9386j.class)) {
            return null;
        }
        try {
            return f35227f;
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewOnClickListenerC9386j.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m39999c(final String str, final String str2, final JSONObject jSONObject) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6124U.m26056F0(new Runnable() { // from class: y1.h
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC9386j.m40000d(jSONObject, str2, this, str);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m40000d(JSONObject viewData, String buttonText, ViewOnClickListenerC9386j this$0, String pathID) {
        String[] strArrM39541q;
        if (C7754a.m33777c(ViewOnClickListenerC9386j.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(viewData, "$viewData");
            Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(pathID, "$pathID");
            try {
                String lowerCase = C6124U.m26124v(C4322M.m19014m()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                float[] fArrM39956a = C9377a.m39956a(viewData, lowerCase);
                String strM39958c = C9377a.m39958c(buttonText, this$0.f35231d, lowerCase);
                if (fArrM39956a != null && (strArrM39541q = C9208f.m39541q(C9208f.a.MTML_APP_EVENT_PREDICTION, new float[][]{fArrM39956a}, new String[]{strM39958c})) != null) {
                    String str = strArrM39541q[0];
                    C9378b.m39970a(pathID, str);
                    if (Intrinsics.m34617b(str, "other")) {
                        return;
                    }
                    f35226e.m40005e(str, buttonText, fArrM39956a);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewOnClickListenerC9386j.class);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m40001e() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            View view = (View) this.f35229b.get();
            View view2 = (View) this.f35230c.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String strM39977d = C9379c.m39977d(view2);
                String strM39971b = C9378b.m39971b(view2, strM39977d);
                if (strM39971b != null && !f35226e.m40006f(strM39971b, strM39977d)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("view", C9379c.m39975b(view, view2));
                    jSONObject.put("screenname", this.f35231d);
                    m39999c(strM39971b, strM39977d, jSONObject);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(view, "view");
                View.OnClickListener onClickListener = this.f35228a;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                m40001e();
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
        }
    }

    private ViewOnClickListenerC9386j(View view, View view2, String str) {
        this.f35228a = C8253f.m35345g(view);
        this.f35229b = new WeakReference(view2);
        this.f35230c = new WeakReference(view);
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        this.f35231d = StringsKt.m35009E(lowerCase, "activity", "", false, 4, null);
    }
}
