package p428j1;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p430j3.C7754a;
import p466m1.C8253f;

/* JADX INFO: renamed from: j1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7745c {

    /* JADX INFO: renamed from: a */
    public static final C7745c f30038a = new C7745c();

    private C7745c() {
    }

    /* JADX INFO: renamed from: a */
    public static final List m33723a(View view) {
        if (C7754a.m33777c(C7745c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupM35348j = C8253f.m35348j(view);
            if (viewGroupM35348j != null) {
                for (View view2 : C8253f.m35340b(viewGroupM35348j)) {
                    if (view != view2) {
                        arrayList.addAll(f30038a.m33725c(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, C7745c.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final List m33724b(View view) {
        if (C7754a.m33777c(C7745c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add(C8253f.m35347i(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    Intrinsics.checkNotNullExpressionValue(resourceName, "resourceName");
                    String[] strArr = (String[]) new Regex("/").m34837g(resourceName, 0).toArray(new String[0]);
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            C7754a.m33776b(th, C7745c.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final List m33725c(View view) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0 && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator it = C8253f.m35340b(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(m33725c((View) it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m33726d(String str, List list) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.m34864Q(str, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m33727e(List indicators, List keys) {
        if (C7754a.m33777c(C7745c.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(indicators, "indicators");
            Intrinsics.checkNotNullParameter(keys, "keys");
            Iterator it = indicators.iterator();
            while (it.hasNext()) {
                if (f30038a.m33726d((String) it.next(), keys)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, C7745c.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m33728f(String text, String rule) {
        if (C7754a.m33777c(C7745c.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(rule, "rule");
            return new Regex(rule).m34834d(text);
        } catch (Throwable th) {
            C7754a.m33776b(th, C7745c.class);
            return false;
        }
    }
}
