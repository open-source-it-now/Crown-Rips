package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import p376f.AbstractC6398i;

/* JADX INFO: renamed from: androidx.appcompat.view.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3349d extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    private static Configuration f11978f;

    /* JADX INFO: renamed from: a */
    private int f11979a;

    /* JADX INFO: renamed from: b */
    private Resources.Theme f11980b;

    /* JADX INFO: renamed from: c */
    private LayoutInflater f11981c;

    /* JADX INFO: renamed from: d */
    private Configuration f11982d;

    /* JADX INFO: renamed from: e */
    private Resources f11983e;

    public C3349d(Context context, int i10) {
        super(context);
        this.f11979a = i10;
    }

    /* JADX INFO: renamed from: b */
    private Resources m13060b() {
        if (this.f11983e == null) {
            Configuration configuration = this.f11982d;
            if (configuration == null || m13062e(configuration)) {
                this.f11983e = super.getResources();
            } else {
                this.f11983e = createConfigurationContext(this.f11982d).getResources();
            }
        }
        return this.f11983e;
    }

    /* JADX INFO: renamed from: d */
    private void m13061d() {
        boolean z10 = this.f11980b == null;
        if (z10) {
            this.f11980b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f11980b.setTo(theme);
            }
        }
        m13065f(this.f11980b, this.f11979a, z10);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m13062e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f11978f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f11978f = configuration2;
        }
        return configuration.equals(f11978f);
    }

    /* JADX INFO: renamed from: a */
    public void m13063a(Configuration configuration) {
        if (this.f11983e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f11982d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f11982d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: c */
    public int m13064c() {
        return this.f11979a;
    }

    /* JADX INFO: renamed from: f */
    protected void m13065f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m13060b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f11981c == null) {
            this.f11981c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f11981c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f11980b;
        if (theme != null) {
            return theme;
        }
        if (this.f11979a == 0) {
            this.f11979a = AbstractC6398i.f24417d;
        }
        m13061d();
        return this.f11980b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f11979a != i10) {
            this.f11979a = i10;
            m13061d();
        }
    }

    public C3349d(Context context, Resources.Theme theme) {
        super(context);
        this.f11980b = theme;
    }
}
