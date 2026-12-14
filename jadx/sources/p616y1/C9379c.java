package p616y1;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p430j3.C7754a;
import p466m1.C8253f;

/* JADX INFO: renamed from: y1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9379c {

    /* JADX INFO: renamed from: a */
    public static final C9379c f35208a = new C9379c();

    /* JADX INFO: renamed from: b */
    private static final List f35209b = CollectionsKt.m34530p(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class);

    private C9379c() {
    }

    /* JADX INFO: renamed from: a */
    public static final List m39974a(View view) {
        if (C7754a.m33777c(C9379c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList arrayList = new ArrayList();
            Iterator it = f35209b.iterator();
            while (it.hasNext()) {
                if (((Class) it.next()).isInstance(view)) {
                    return arrayList;
                }
            }
            if (view.isClickable()) {
                arrayList.add(view);
            }
            Iterator it2 = C8253f.m35340b(view).iterator();
            while (it2.hasNext()) {
                arrayList.addAll(m39974a((View) it2.next()));
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9379c.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final JSONObject m39975b(View view, View clickedView) {
        if (C7754a.m33777c(C9379c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(clickedView, "clickedView");
            JSONObject jSONObject = new JSONObject();
            if (view == clickedView) {
                try {
                    jSONObject.put("is_interacted", true);
                } catch (JSONException unused) {
                }
            }
            m39978e(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator it = C8253f.m35340b(view).iterator();
            while (it.hasNext()) {
                jSONArray.put(m39975b((View) it.next(), clickedView));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9379c.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final List m39976c(View view) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (View view2 : C8253f.m35340b(view)) {
                String strM35349k = C8253f.m35349k(view2);
                if (strM35349k.length() > 0) {
                    arrayList.add(strM35349k);
                }
                arrayList.addAll(m39976c(view2));
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m39977d(View hostView) {
        if (C7754a.m33777c(C9379c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            String strM35349k = C8253f.m35349k(hostView);
            if (strM35349k.length() > 0) {
                return strM35349k;
            }
            String strJoin = TextUtils.join(" ", f35208a.m39976c(hostView));
            Intrinsics.checkNotNullExpressionValue(strJoin, "join(\" \", childrenText)");
            return strJoin;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9379c.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m39978e(View view, JSONObject json) {
        if (C7754a.m33777c(C9379c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                String strM35349k = C8253f.m35349k(view);
                String strM35347i = C8253f.m35347i(view);
                json.put("classname", view.getClass().getSimpleName());
                json.put("classtypebitmask", C8253f.m35341c(view));
                if (strM35349k.length() > 0) {
                    json.put("text", strM35349k);
                }
                if (strM35347i.length() > 0) {
                    json.put("hint", strM35347i);
                }
                if (view instanceof EditText) {
                    json.put("inputtype", ((EditText) view).getInputType());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9379c.class);
        }
    }
}
