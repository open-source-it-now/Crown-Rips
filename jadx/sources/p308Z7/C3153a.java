package p308Z7;

import android.graphics.Color;
import expo.modules.updates.reloadscreen.ImageResizeMode;
import expo.modules.updates.reloadscreen.ReloadScreenImageSource;
import expo.modules.updates.reloadscreen.ReloadScreenOptions;
import expo.modules.updates.reloadscreen.SpinnerOptions;
import expo.modules.updates.reloadscreen.SpinnerSize;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Z7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3153a {

    /* JADX INFO: renamed from: g */
    public static final a f11229g = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f11230a;

    /* JADX INFO: renamed from: b */
    private final ReloadScreenImageSource f11231b;

    /* JADX INFO: renamed from: c */
    private final ImageResizeMode f11232c;

    /* JADX INFO: renamed from: d */
    private final boolean f11233d;

    /* JADX INFO: renamed from: e */
    private final boolean f11234e;

    /* JADX INFO: renamed from: f */
    private final C3158f f11235f;

    /* JADX INFO: renamed from: Z7.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C3153a m12273a(ReloadScreenOptions reloadScreenOptions) {
            String backgroundColor;
            ImageResizeMode imageResizeMode;
            String color;
            SpinnerSize size;
            SpinnerOptions spinner;
            SpinnerOptions spinner2;
            SpinnerOptions spinner3;
            Boolean enabled;
            Boolean fade;
            Boolean imageFullScreen;
            boolean zBooleanValue = true;
            boolean z10 = (reloadScreenOptions != null ? reloadScreenOptions.getImage() : null) != null;
            if (reloadScreenOptions == null || (backgroundColor = reloadScreenOptions.getBackgroundColor()) == null) {
                backgroundColor = "#ffffff";
            }
            int color2 = Color.parseColor(backgroundColor);
            ReloadScreenImageSource image = reloadScreenOptions != null ? reloadScreenOptions.getImage() : null;
            if (reloadScreenOptions == null || (imageResizeMode = reloadScreenOptions.getImageResizeMode()) == null) {
                imageResizeMode = ImageResizeMode.CONTAIN;
            }
            ImageResizeMode imageResizeMode2 = imageResizeMode;
            boolean zBooleanValue2 = (reloadScreenOptions == null || (imageFullScreen = reloadScreenOptions.getImageFullScreen()) == null) ? false : imageFullScreen.booleanValue();
            boolean zBooleanValue3 = (reloadScreenOptions == null || (fade = reloadScreenOptions.getFade()) == null) ? false : fade.booleanValue();
            if (reloadScreenOptions != null && (spinner3 = reloadScreenOptions.getSpinner()) != null && (enabled = spinner3.getEnabled()) != null) {
                zBooleanValue = enabled.booleanValue();
            } else if (z10) {
                zBooleanValue = false;
            }
            if (reloadScreenOptions == null || (spinner2 = reloadScreenOptions.getSpinner()) == null || (color = spinner2.getColor()) == null) {
                color = "#007aff";
            }
            int color3 = Color.parseColor(color);
            if (reloadScreenOptions == null || (spinner = reloadScreenOptions.getSpinner()) == null || (size = spinner.getSize()) == null) {
                size = SpinnerSize.MEDIUM;
            }
            return new C3153a(color2, image, imageResizeMode2, zBooleanValue2, zBooleanValue3, new C3158f(zBooleanValue, color3, size));
        }

        private a() {
        }
    }

    public C3153a(int i10, ReloadScreenImageSource reloadScreenImageSource, ImageResizeMode imageResizeMode, boolean z10, boolean z11, C3158f spinner) {
        Intrinsics.checkNotNullParameter(imageResizeMode, "imageResizeMode");
        Intrinsics.checkNotNullParameter(spinner, "spinner");
        this.f11230a = i10;
        this.f11231b = reloadScreenImageSource;
        this.f11232c = imageResizeMode;
        this.f11233d = z10;
        this.f11234e = z11;
        this.f11235f = spinner;
    }

    /* JADX INFO: renamed from: a */
    public final int m12267a() {
        return this.f11230a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12268b() {
        return this.f11234e;
    }

    /* JADX INFO: renamed from: c */
    public final ReloadScreenImageSource m12269c() {
        return this.f11231b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12270d() {
        return this.f11233d;
    }

    /* JADX INFO: renamed from: e */
    public final ImageResizeMode m12271e() {
        return this.f11232c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3153a)) {
            return false;
        }
        C3153a c3153a = (C3153a) obj;
        return this.f11230a == c3153a.f11230a && Intrinsics.m34617b(this.f11231b, c3153a.f11231b) && this.f11232c == c3153a.f11232c && this.f11233d == c3153a.f11233d && this.f11234e == c3153a.f11234e && Intrinsics.m34617b(this.f11235f, c3153a.f11235f);
    }

    /* JADX INFO: renamed from: f */
    public final C3158f m12272f() {
        return this.f11235f;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f11230a) * 31;
        ReloadScreenImageSource reloadScreenImageSource = this.f11231b;
        return ((((((((iHashCode + (reloadScreenImageSource == null ? 0 : reloadScreenImageSource.hashCode())) * 31) + this.f11232c.hashCode()) * 31) + Boolean.hashCode(this.f11233d)) * 31) + Boolean.hashCode(this.f11234e)) * 31) + this.f11235f.hashCode();
    }

    public String toString() {
        return "ReloadScreenConfiguration(backgroundColor=" + this.f11230a + ", image=" + this.f11231b + ", imageResizeMode=" + this.f11232c + ", imageFullScreen=" + this.f11233d + ", fade=" + this.f11234e + ", spinner=" + this.f11235f + ")";
    }
}
