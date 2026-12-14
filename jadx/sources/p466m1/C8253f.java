package p466m1;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import com.facebook.react.uimanager.C4832Y;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p430j3.C7754a;

/* JADX INFO: renamed from: m1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8253f {

    /* JADX INFO: renamed from: a */
    public static final C8253f f31256a = new C8253f();

    /* JADX INFO: renamed from: b */
    private static final String f31257b = C8253f.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static WeakReference f31258c = new WeakReference(null);

    /* JADX INFO: renamed from: d */
    private static Method f31259d;

    private C8253f() {
    }

    /* JADX INFO: renamed from: a */
    public static final View m35339a(View view) {
        if (C7754a.m33777c(C8253f.class)) {
            return null;
        }
        while (view != null) {
            try {
                if (!f31256a.m35354q(view)) {
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                } else {
                    return view;
                }
            } catch (Throwable th) {
                C7754a.m33776b(th, C8253f.class);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List m35340b(View view) {
        if (C7754a.m33777c(C8253f.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    arrayList.add(((ViewGroup) view).getChildAt(i10));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m35341c(View view) {
        if (C7754a.m33777c(C8253f.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            int i10 = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i10 |= 32;
            }
            if (m35353o(view)) {
                i10 |= UserVerificationMethods.USER_VERIFY_NONE;
            }
            if (view instanceof TextView) {
                int i11 = i10 | 1025;
                if (view instanceof Button) {
                    i11 = i10 | 1029;
                    if (view instanceof Switch) {
                        i11 = i10 | 9221;
                    } else if (view instanceof CheckBox) {
                        i11 = 33797 | i10;
                    }
                }
                return view instanceof EditText ? i11 | 2048 : i11;
            }
            if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                if (view instanceof RatingBar) {
                    return 65536 | i10;
                }
                if (view instanceof RadioGroup) {
                    return i10 | Http2.INITIAL_MAX_FRAME_SIZE;
                }
                return ((view instanceof ViewGroup) && f31256a.m35357p(view, (View) f31258c.get())) ? i10 | 64 : i10;
            }
            return i10 | 4096;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final JSONObject m35342d(View view) {
        if (C7754a.m33777c(C8253f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            if (Intrinsics.m34617b(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
                f31258c = new WeakReference(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                m35356s(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                List listM35340b = m35340b(view);
                int size = listM35340b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    jSONArray.put(m35342d((View) listM35340b.get(i10)));
                }
                jSONObject.put("childviews", jSONArray);
                return jSONObject;
            } catch (JSONException e10) {
                Log.e(f31257b, "Failed to create JSONObject for view.", e10);
                return jSONObject;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private final JSONObject m35343e(View view) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("top", view.getTop());
                jSONObject.put("left", view.getLeft());
                jSONObject.put("width", view.getWidth());
                jSONObject.put("height", view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put("visibility", view.getVisibility());
                return jSONObject;
            } catch (JSONException e10) {
                Log.e(f31257b, "Failed to create JSONObject for dimension.", e10);
                return jSONObject;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private final Class m35344f(String str) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final View.OnClickListener m35345g(View view) {
        if (C7754a.m33777c(C8253f.class)) {
            return null;
        }
        try {
            Field declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(view);
            if (obj == null) {
                return null;
            }
            Field declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type android.view.View.OnClickListener");
            return (View.OnClickListener) obj2;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final View.OnTouchListener m35346h(View view) {
        try {
            if (C7754a.m33777c(C8253f.class)) {
                return null;
            }
            try {
                Field declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(view);
                if (obj == null) {
                    return null;
                }
                Field declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(obj);
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type android.view.View.OnTouchListener");
                return (View.OnTouchListener) obj2;
            } catch (ClassNotFoundException e10) {
                C6124U.m26103k0(f31257b, e10);
                return null;
            } catch (IllegalAccessException e11) {
                C6124U.m26103k0(f31257b, e11);
                return null;
            } catch (NoSuchFieldException e12) {
                C6124U.m26103k0(f31257b, e12);
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final String m35347i(View view) {
        CharSequence hint;
        String string;
        if (C7754a.m33777c(C8253f.class)) {
            return null;
        }
        try {
            if (view instanceof EditText) {
                hint = ((EditText) view).getHint();
            } else {
                hint = view instanceof TextView ? ((TextView) view).getHint() : null;
            }
            return (hint == null || (string = hint.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final ViewGroup m35348j(View view) {
        if (C7754a.m33777c(C8253f.class) || view == null) {
            return null;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return (ViewGroup) parent;
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0102 A[EDGE_INSN: B:43:0x0102->B:44:0x0103 BREAK  A[LOOP:0: B:33:0x00d6->B:39:0x00f0]] */
    /* JADX INFO: renamed from: k */
    public static final String m35349k(View view) {
        CharSequence charSequenceValueOf;
        Object selectedItem;
        String string;
        if (C7754a.m33777c(C8253f.class)) {
            return null;
        }
        try {
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner)) {
                    if (!(view instanceof DatePicker)) {
                        if (!(view instanceof TimePicker)) {
                            if (!(view instanceof RadioGroup)) {
                                if (!(view instanceof RatingBar)) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                charSequenceValueOf = String.valueOf(((RatingBar) view).getRating());
                            } else {
                                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                                int childCount = ((RadioGroup) view).getChildCount();
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= childCount) {
                                        charSequenceValueOf = null;
                                        break;
                                    }
                                    View childAt = ((RadioGroup) view).getChildAt(i10);
                                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                                        charSequenceValueOf = ((RadioButton) childAt).getText();
                                        break;
                                    }
                                    i10++;
                                }
                            }
                        } else {
                            Integer currentHour = ((TimePicker) view).getCurrentHour();
                            Intrinsics.checkNotNullExpressionValue(currentHour, "view.currentHour");
                            int iIntValue = currentHour.intValue();
                            Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                            Intrinsics.checkNotNullExpressionValue(currentMinute, "view.currentMinute");
                            int iIntValue2 = currentMinute.intValue();
                            C8014J c8014j = C8014J.f30729a;
                            charSequenceValueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)}, 2));
                            Intrinsics.checkNotNullExpressionValue(charSequenceValueOf, "format(format, *args)");
                        }
                    } else {
                        int year = ((DatePicker) view).getYear();
                        int month = ((DatePicker) view).getMonth();
                        int dayOfMonth = ((DatePicker) view).getDayOfMonth();
                        C8014J c8014j2 = C8014J.f30729a;
                        charSequenceValueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(dayOfMonth)}, 3));
                        Intrinsics.checkNotNullExpressionValue(charSequenceValueOf, "format(format, *args)");
                    }
                } else {
                    if (((Spinner) view).getCount() <= 0 || (selectedItem = ((Spinner) view).getSelectedItem()) == null) {
                        charSequenceValueOf = null;
                        break;
                    }
                    charSequenceValueOf = selectedItem.toString();
                }
            } else {
                charSequenceValueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    charSequenceValueOf = ((Switch) view).isChecked() ? "1" : "0";
                }
            }
            return (charSequenceValueOf == null || (string = charSequenceValueOf.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    private final View m35350l(float[] fArr, View view) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            m35352n();
            Method method = f31259d;
            if (method != null && view != null) {
                try {
                    if (method == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    Object objInvoke = method.invoke(null, fArr, view);
                    Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type android.view.View");
                    View view2 = (View) objInvoke;
                    if (view2.getId() > 0) {
                        Object parent = view2.getParent();
                        Intrinsics.m34620e(parent, "null cannot be cast to non-null type android.view.View");
                        return (View) parent;
                    }
                } catch (IllegalAccessException e10) {
                    C6124U.m26103k0(f31257b, e10);
                } catch (InvocationTargetException e11) {
                    C6124U.m26103k0(f31257b, e11);
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    private final float[] m35351m(View view) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return new float[]{iArr[0], iArr[1]};
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m35352n() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (f31259d != null) {
                return;
            }
            try {
                C4832Y c4832y = C4832Y.f19280a;
                Method declaredMethod = C4832Y.class.getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                f31259d = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException e10) {
                C6124U.m26103k0(f31257b, e10);
            } catch (NoSuchMethodException e11) {
                C6124U.m26103k0(f31257b, e11);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: o */
    private static final boolean m35353o(View view) {
        if (C7754a.m33777c(C8253f.class)) {
            return false;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof AdapterView) {
                return true;
            }
            C8253f c8253f = f31256a;
            Class clsM35344f = c8253f.m35344f("android.support.v4.view.NestedScrollingChild");
            if (clsM35344f != null && clsM35344f.isInstance(parent)) {
                return true;
            }
            Class clsM35344f2 = c8253f.m35344f("androidx.core.view.NestedScrollingChild");
            return clsM35344f2 != null && clsM35344f2.isInstance(parent);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private final boolean m35354q(View view) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return Intrinsics.m34617b(view.getClass().getName(), "com.facebook.react.ReactRootView");
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m35355r(View view, View.OnClickListener onClickListener) {
        Field declaredField;
        Field declaredField2;
        if (C7754a.m33777c(C8253f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Object obj = null;
            try {
                try {
                    declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        declaredField2 = null;
                    }
                } catch (Exception unused2) {
                    return;
                }
            } catch (ClassNotFoundException | NoSuchFieldException unused3) {
                declaredField = null;
            }
            if (declaredField == null || declaredField2 == null) {
                view.setOnClickListener(onClickListener);
                return;
            }
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            try {
                declaredField.setAccessible(true);
                obj = declaredField.get(view);
            } catch (IllegalAccessException unused4) {
            }
            if (obj == null) {
                view.setOnClickListener(onClickListener);
            } else {
                declaredField2.set(obj, onClickListener);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m35356s(View view, JSONObject json) {
        if (C7754a.m33777c(C8253f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                String strM35349k = m35349k(view);
                String strM35347i = m35347i(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                json.put("classname", view.getClass().getCanonicalName());
                json.put("classtypebitmask", m35341c(view));
                json.put("id", view.getId());
                if (C8251d.m35334g(view)) {
                    json.put("text", "");
                    json.put("is_user_input", true);
                } else {
                    json.put("text", C6124U.m26102k(C6124U.m26063J0(strM35349k), ""));
                }
                json.put("hint", C6124U.m26102k(C6124U.m26063J0(strM35347i), ""));
                if (tag != null) {
                    json.put("tag", C6124U.m26102k(C6124U.m26063J0(tag.toString()), ""));
                }
                if (contentDescription != null) {
                    json.put("description", C6124U.m26102k(C6124U.m26063J0(contentDescription.toString()), ""));
                }
                json.put("dimension", f31256a.m35343e(view));
            } catch (JSONException e10) {
                C6124U.m26103k0(f31257b, e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8253f.class);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m35357p(View view, View view2) {
        View viewM35350l;
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            return Intrinsics.m34617b(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup") && (viewM35350l = m35350l(m35351m(view), view2)) != null && viewM35350l.getId() == view.getId();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }
}
