package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: android.support.v4.media.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3257a {

    /* JADX INFO: renamed from: android.support.v4.media.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        public static Object m12619a(Object obj) {
            return ((MediaDescription.Builder) obj).build();
        }

        /* JADX INFO: renamed from: b */
        public static Object m12620b() {
            return new MediaDescription.Builder();
        }

        /* JADX INFO: renamed from: c */
        public static void m12621c(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setDescription(charSequence);
        }

        /* JADX INFO: renamed from: d */
        public static void m12622d(Object obj, Bundle bundle) {
            ((MediaDescription.Builder) obj).setExtras(bundle);
        }

        /* JADX INFO: renamed from: e */
        public static void m12623e(Object obj, Bitmap bitmap) {
            ((MediaDescription.Builder) obj).setIconBitmap(bitmap);
        }

        /* JADX INFO: renamed from: f */
        public static void m12624f(Object obj, Uri uri) {
            ((MediaDescription.Builder) obj).setIconUri(uri);
        }

        /* JADX INFO: renamed from: g */
        public static void m12625g(Object obj, String str) {
            ((MediaDescription.Builder) obj).setMediaId(str);
        }

        /* JADX INFO: renamed from: h */
        public static void m12626h(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setSubtitle(charSequence);
        }

        /* JADX INFO: renamed from: i */
        public static void m12627i(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setTitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m12610a(Parcel parcel) {
        return MediaDescription.CREATOR.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m12611b(Object obj) {
        return ((MediaDescription) obj).getDescription();
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m12612c(Object obj) {
        return ((MediaDescription) obj).getExtras();
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m12613d(Object obj) {
        return ((MediaDescription) obj).getIconBitmap();
    }

    /* JADX INFO: renamed from: e */
    public static Uri m12614e(Object obj) {
        return ((MediaDescription) obj).getIconUri();
    }

    /* JADX INFO: renamed from: f */
    public static String m12615f(Object obj) {
        return ((MediaDescription) obj).getMediaId();
    }

    /* JADX INFO: renamed from: g */
    public static CharSequence m12616g(Object obj) {
        return ((MediaDescription) obj).getSubtitle();
    }

    /* JADX INFO: renamed from: h */
    public static CharSequence m12617h(Object obj) {
        return ((MediaDescription) obj).getTitle();
    }

    /* JADX INFO: renamed from: i */
    public static void m12618i(Object obj, Parcel parcel, int i10) {
        ((MediaDescription) obj).writeToParcel(parcel, i10);
    }
}
