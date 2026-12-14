package p466m1;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import p430j3.C7754a;

/* JADX INFO: renamed from: m1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8251d {

    /* JADX INFO: renamed from: a */
    public static final C8251d f31252a = new C8251d();

    private C8251d() {
    }

    /* JADX INFO: renamed from: a */
    private final boolean m35328a(TextView textView) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            String strReplace = new Regex("\\s").replace(C8253f.m35349k(textView), "");
            int length = strReplace.length();
            if (length >= 12 && length <= 19) {
                int i10 = 0;
                boolean z10 = false;
                for (int i11 = length - 1; -1 < i11; i11--) {
                    char cCharAt = strReplace.charAt(i11);
                    if (!Character.isDigit(cCharAt)) {
                        return false;
                    }
                    int iC = CharsKt.m34916c(cCharAt);
                    if (z10 && (iC = iC * 2) > 9) {
                        iC = (iC % 10) + 1;
                    }
                    i10 += iC;
                    z10 = !z10;
                }
                if (i10 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private final boolean m35329b(TextView textView) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 32) {
                return true;
            }
            String strM35349k = C8253f.m35349k(textView);
            if (strM35349k != null && strM35349k.length() != 0) {
                return Patterns.EMAIL_ADDRESS.matcher(strM35349k).matches();
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m35330c(TextView textView) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 128) {
                return true;
            }
            return textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m35331d(TextView textView) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 96;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private final boolean m35332e(TextView textView) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 3;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private final boolean m35333f(TextView textView) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 112;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m35334g(View view) {
        if (C7754a.m33777c(C8251d.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            C8251d c8251d = f31252a;
            return c8251d.m35330c((TextView) view) || c8251d.m35328a((TextView) view) || c8251d.m35331d((TextView) view) || c8251d.m35333f((TextView) view) || c8251d.m35332e((TextView) view) || c8251d.m35329b((TextView) view);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8251d.class);
            return false;
        }
    }
}
