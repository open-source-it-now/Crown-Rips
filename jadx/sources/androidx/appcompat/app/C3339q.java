package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.view.C3349d;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.C3385C;
import androidx.appcompat.widget.C3388E;
import androidx.appcompat.widget.C3416W;
import androidx.appcompat.widget.C3426d;
import androidx.appcompat.widget.C3430f;
import androidx.appcompat.widget.C3432g;
import androidx.appcompat.widget.C3434h;
import androidx.appcompat.widget.C3438l;
import androidx.appcompat.widget.C3442p;
import androidx.appcompat.widget.C3444r;
import androidx.appcompat.widget.C3447u;
import androidx.appcompat.widget.C3448v;
import androidx.appcompat.widget.C3450x;
import androidx.appcompat.widget.C3452z;
import androidx.collection.C3503q;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.app.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3339q {

    /* JADX INFO: renamed from: b */
    private static final Class[] f11913b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c */
    private static final int[] f11914c = {R.attr.onClick};

    /* JADX INFO: renamed from: d */
    private static final int[] f11915d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e */
    private static final int[] f11916e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f */
    private static final int[] f11917f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g */
    private static final String[] f11918g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h */
    private static final C3503q f11919h = new C3503q();

    /* JADX INFO: renamed from: a */
    private final Object[] f11920a = new Object[2];

    /* JADX INFO: renamed from: androidx.appcompat.app.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        private final View f11921a;

        /* JADX INFO: renamed from: b */
        private final String f11922b;

        /* JADX INFO: renamed from: c */
        private Method f11923c;

        /* JADX INFO: renamed from: d */
        private Context f11924d;

        public a(View view, String str) {
            this.f11921a = view;
            this.f11922b = str;
        }

        /* JADX INFO: renamed from: a */
        private void m12996a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f11922b, View.class)) != null) {
                        this.f11923c = method;
                        this.f11924d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.f11921a.getId();
            if (id == -1) {
                str = "";
            } else {
                str = " with id '" + this.f11921a.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f11922b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f11921a.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f11923c == null) {
                m12996a(this.f11921a.getContext());
            }
            try {
                this.f11923c.invoke(this.f11924d, view);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException("Could not execute method for android:onClick", e11);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m12975b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f11914c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: s */
    private View m12976s(Context context, String str, String str2) {
        String str3;
        C3503q c3503q = f11919h;
        Constructor constructor = (Constructor) c3503q.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f11913b);
            c3503q.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f11920a);
    }

    /* JADX INFO: renamed from: t */
    private View m12977t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f11920a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m12976s(context, str, null);
            }
            int i10 = 0;
            while (true) {
                String[] strArr = f11918g;
                if (i10 >= strArr.length) {
                    return null;
                }
                View viewM12976s = m12976s(context, str, strArr[i10]);
                if (viewM12976s != null) {
                    return viewM12976s;
                }
                i10++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f11920a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* JADX INFO: renamed from: u */
    private static Context m12978u(Context context, AttributeSet attributeSet, boolean z10, boolean z11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6399j.f24644w3, 0, 0);
        int resourceId = z10 ? typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24649x3, 0) : 0;
        if (z11 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24654y3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof C3349d) && ((C3349d) context).m13064c() == resourceId)) ? context : new C3349d(context, resourceId);
    }

    /* JADX INFO: renamed from: v */
    private void m12979v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    /* JADX INFO: renamed from: c */
    protected C3426d mo12980c(Context context, AttributeSet attributeSet) {
        return new C3426d(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    protected C3430f mo12981d(Context context, AttributeSet attributeSet) {
        return new C3430f(context, attributeSet);
    }

    /* JADX INFO: renamed from: e */
    protected C3432g mo12982e(Context context, AttributeSet attributeSet) {
        return new C3432g(context, attributeSet);
    }

    /* JADX INFO: renamed from: f */
    protected C3434h m12983f(Context context, AttributeSet attributeSet) {
        return new C3434h(context, attributeSet);
    }

    /* JADX INFO: renamed from: g */
    protected C3438l m12984g(Context context, AttributeSet attributeSet) {
        return new C3438l(context, attributeSet);
    }

    /* JADX INFO: renamed from: h */
    protected C3442p m12985h(Context context, AttributeSet attributeSet) {
        return new C3442p(context, attributeSet);
    }

    /* JADX INFO: renamed from: i */
    protected AppCompatImageView m12986i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    /* JADX INFO: renamed from: j */
    protected C3444r m12987j(Context context, AttributeSet attributeSet) {
        return new C3444r(context, attributeSet);
    }

    /* JADX INFO: renamed from: k */
    protected C3447u mo12988k(Context context, AttributeSet attributeSet) {
        return new C3447u(context, attributeSet);
    }

    /* JADX INFO: renamed from: l */
    protected C3448v m12989l(Context context, AttributeSet attributeSet) {
        return new C3448v(context, attributeSet);
    }

    /* JADX INFO: renamed from: m */
    protected C3450x m12990m(Context context, AttributeSet attributeSet) {
        return new C3450x(context, attributeSet);
    }

    /* JADX INFO: renamed from: n */
    protected C3452z m12991n(Context context, AttributeSet attributeSet) {
        return new C3452z(context, attributeSet);
    }

    /* JADX INFO: renamed from: o */
    protected C3385C mo12992o(Context context, AttributeSet attributeSet) {
        return new C3385C(context, attributeSet);
    }

    /* JADX INFO: renamed from: p */
    protected C3388E m12993p(Context context, AttributeSet attributeSet) {
        return new C3388E(context, attributeSet);
    }

    /* JADX INFO: renamed from: q */
    protected View m12994q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final View m12995r(View view, String str, Context context, AttributeSet attributeSet, boolean z10, boolean z11, boolean z12, boolean z13) {
        View viewM12989l;
        Context context2 = (!z10 || view == null) ? context : view.getContext();
        if (z11 || z12) {
            context2 = m12978u(context2, attributeSet, z11, z12);
        }
        if (z13) {
            context2 = C3416W.m13657b(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                viewM12989l = m12989l(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "CheckedTextView":
                viewM12989l = m12983f(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "MultiAutoCompleteTextView":
                viewM12989l = m12987j(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "TextView":
                viewM12989l = mo12992o(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "ImageButton":
                viewM12989l = m12985h(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "SeekBar":
                viewM12989l = m12990m(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "Spinner":
                viewM12989l = m12991n(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "RadioButton":
                viewM12989l = mo12988k(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "ToggleButton":
                viewM12989l = m12993p(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "ImageView":
                viewM12989l = m12986i(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "AutoCompleteTextView":
                viewM12989l = mo12980c(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "CheckBox":
                viewM12989l = mo12982e(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "EditText":
                viewM12989l = m12984g(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            case "Button":
                viewM12989l = mo12981d(context2, attributeSet);
                m12979v(viewM12989l, str);
                break;
            default:
                viewM12989l = m12994q(context2, str, attributeSet);
                break;
        }
        if (viewM12989l == null && context != context2) {
            viewM12989l = m12977t(context2, str, attributeSet);
        }
        if (viewM12989l != null) {
            m12975b(viewM12989l, attributeSet);
            m12974a(context2, viewM12989l, attributeSet);
        }
        return viewM12989l;
    }

    /* JADX INFO: renamed from: a */
    private void m12974a(Context context, View view, AttributeSet attributeSet) {
    }
}
