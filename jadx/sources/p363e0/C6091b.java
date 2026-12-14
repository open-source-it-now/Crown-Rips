package p363e0;

import android.text.Editable;
import androidx.emoji2.text.C3659n;

/* JADX INFO: renamed from: e0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C6091b extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    private static final Object f23042a = new Object();

    /* JADX INFO: renamed from: b */
    private static volatile Editable.Factory f23043b;

    /* JADX INFO: renamed from: c */
    private static Class f23044c;

    private C6091b() {
        try {
            f23044c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C6091b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f23043b == null) {
            synchronized (f23042a) {
                try {
                    if (f23043b == null) {
                        f23043b = new C6091b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f23043b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f23044c;
        return cls != null ? C3659n.m15720c(cls, charSequence) : super.newEditable(charSequence);
    }
}
