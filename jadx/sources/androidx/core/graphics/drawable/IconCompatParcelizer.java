package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.AbstractC3917a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC3917a abstractC3917a) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f13994a = abstractC3917a.m17760p(iconCompat.f13994a, 1);
        iconCompat.f13996c = abstractC3917a.m17754j(iconCompat.f13996c, 2);
        iconCompat.f13997d = abstractC3917a.m17762r(iconCompat.f13997d, 3);
        iconCompat.f13998e = abstractC3917a.m17760p(iconCompat.f13998e, 4);
        iconCompat.f13999f = abstractC3917a.m17760p(iconCompat.f13999f, 5);
        iconCompat.f14000g = (ColorStateList) abstractC3917a.m17762r(iconCompat.f14000g, 6);
        iconCompat.f14002i = abstractC3917a.m17764t(iconCompat.f14002i, 7);
        iconCompat.f14003j = abstractC3917a.m17764t(iconCompat.f14003j, 8);
        iconCompat.m14631j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC3917a abstractC3917a) {
        abstractC3917a.m17768x(true, true);
        iconCompat.m14632k(abstractC3917a.m17750f());
        int i10 = iconCompat.f13994a;
        if (-1 != i10) {
            abstractC3917a.m17740F(i10, 1);
        }
        byte[] bArr = iconCompat.f13996c;
        if (bArr != null) {
            abstractC3917a.m17736B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f13997d;
        if (parcelable != null) {
            abstractC3917a.m17742H(parcelable, 3);
        }
        int i11 = iconCompat.f13998e;
        if (i11 != 0) {
            abstractC3917a.m17740F(i11, 4);
        }
        int i12 = iconCompat.f13999f;
        if (i12 != 0) {
            abstractC3917a.m17740F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f14000g;
        if (colorStateList != null) {
            abstractC3917a.m17742H(colorStateList, 6);
        }
        String str = iconCompat.f14002i;
        if (str != null) {
            abstractC3917a.m17744J(str, 7);
        }
        String str2 = iconCompat.f14003j;
        if (str2 != null) {
            abstractC3917a.m17744J(str2, 8);
        }
    }
}
