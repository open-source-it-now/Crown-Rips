package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.widget.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3416W extends ContextWrapper {

    /* JADX INFO: renamed from: c */
    private static final Object f12624c = new Object();

    /* JADX INFO: renamed from: d */
    private static ArrayList f12625d;

    /* JADX INFO: renamed from: a */
    private final Resources f12626a;

    /* JADX INFO: renamed from: b */
    private final Resources.Theme f12627b;

    private C3416W(Context context) {
        super(context);
        if (!C3431f0.m13738c()) {
            this.f12626a = new C3418Y(this, context.getResources());
            this.f12627b = null;
            return;
        }
        C3431f0 c3431f0 = new C3431f0(this, context.getResources());
        this.f12626a = c3431f0;
        Resources.Theme themeNewTheme = c3431f0.newTheme();
        this.f12627b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m13656a(Context context) {
        return ((context instanceof C3416W) || (context.getResources() instanceof C3418Y) || (context.getResources() instanceof C3431f0) || !C3431f0.m13738c()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static Context m13657b(Context context) {
        if (!m13656a(context)) {
            return context;
        }
        synchronized (f12624c) {
            try {
                ArrayList arrayList = f12625d;
                if (arrayList == null) {
                    f12625d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f12625d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f12625d.remove(size);
                        }
                    }
                    for (int size2 = f12625d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f12625d.get(size2);
                        C3416W c3416w = weakReference2 != null ? (C3416W) weakReference2.get() : null;
                        if (c3416w != null && c3416w.getBaseContext() == context) {
                            return c3416w;
                        }
                    }
                }
                C3416W c3416w2 = new C3416W(context);
                f12625d.add(new WeakReference(c3416w2));
                return c3416w2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f12626a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f12626a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f12627b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f12627b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
