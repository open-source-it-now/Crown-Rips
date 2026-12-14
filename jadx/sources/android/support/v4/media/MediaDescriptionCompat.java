package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C3253a();

    /* JADX INFO: renamed from: a */
    private final String f11524a;

    /* JADX INFO: renamed from: b */
    private final CharSequence f11525b;

    /* JADX INFO: renamed from: c */
    private final CharSequence f11526c;

    /* JADX INFO: renamed from: d */
    private final CharSequence f11527d;

    /* JADX INFO: renamed from: e */
    private final Bitmap f11528e;

    /* JADX INFO: renamed from: f */
    private final Uri f11529f;

    /* JADX INFO: renamed from: i */
    private final Bundle f11530i;

    /* JADX INFO: renamed from: n */
    private final Uri f11531n;

    /* JADX INFO: renamed from: o */
    private Object f11532o;

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3253a implements Parcelable.Creator {
        C3253a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.m12593a(AbstractC3257a.m12610a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C3254b {

        /* JADX INFO: renamed from: a */
        private String f11533a;

        /* JADX INFO: renamed from: b */
        private CharSequence f11534b;

        /* JADX INFO: renamed from: c */
        private CharSequence f11535c;

        /* JADX INFO: renamed from: d */
        private CharSequence f11536d;

        /* JADX INFO: renamed from: e */
        private Bitmap f11537e;

        /* JADX INFO: renamed from: f */
        private Uri f11538f;

        /* JADX INFO: renamed from: g */
        private Bundle f11539g;

        /* JADX INFO: renamed from: h */
        private Uri f11540h;

        /* JADX INFO: renamed from: a */
        public MediaDescriptionCompat m12597a() {
            return new MediaDescriptionCompat(this.f11533a, this.f11534b, this.f11535c, this.f11536d, this.f11537e, this.f11538f, this.f11539g, this.f11540h);
        }

        /* JADX INFO: renamed from: b */
        public C3254b m12598b(CharSequence charSequence) {
            this.f11536d = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C3254b m12599c(Bundle bundle) {
            this.f11539g = bundle;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public C3254b m12600d(Bitmap bitmap) {
            this.f11537e = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C3254b m12601e(Uri uri) {
            this.f11538f = uri;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public C3254b m12602f(String str) {
            this.f11533a = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public C3254b m12603g(Uri uri) {
            this.f11540h = uri;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public C3254b m12604h(CharSequence charSequence) {
            this.f11535c = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C3254b m12605i(CharSequence charSequence) {
            this.f11534b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f11524a = str;
        this.f11525b = charSequence;
        this.f11526c = charSequence2;
        this.f11527d = charSequence3;
        this.f11528e = bitmap;
        this.f11529f = uri;
        this.f11530i = bundle;
        this.f11531n = uri2;
    }

    /* JADX INFO: renamed from: a */
    public static MediaDescriptionCompat m12593a(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        C3254b c3254b = new C3254b();
        c3254b.m12602f(AbstractC3257a.m12615f(obj));
        c3254b.m12605i(AbstractC3257a.m12617h(obj));
        c3254b.m12604h(AbstractC3257a.m12616g(obj));
        c3254b.m12598b(AbstractC3257a.m12611b(obj));
        c3254b.m12600d(AbstractC3257a.m12613d(obj));
        c3254b.m12601e(AbstractC3257a.m12614e(obj));
        Bundle bundleM12612c = AbstractC3257a.m12612c(obj);
        if (bundleM12612c != null) {
            MediaSessionCompat.m12630a(bundleM12612c);
            uri = (Uri) bundleM12612c.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri == null) {
            bundle = bundleM12612c;
        } else if (!bundleM12612c.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleM12612c.size() != 2) {
            bundleM12612c.remove("android.support.v4.media.description.MEDIA_URI");
            bundleM12612c.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleM12612c;
        }
        c3254b.m12599c(bundle);
        if (uri != null) {
            c3254b.m12603g(uri);
        } else {
            c3254b.m12603g(AbstractC3258b.m12628a(obj));
        }
        MediaDescriptionCompat mediaDescriptionCompatM12597a = c3254b.m12597a();
        mediaDescriptionCompatM12597a.f11532o = obj;
        return mediaDescriptionCompatM12597a;
    }

    /* JADX INFO: renamed from: b */
    public Object m12594b() {
        Object obj = this.f11532o;
        if (obj != null) {
            return obj;
        }
        Object objM12620b = AbstractC3257a.a.m12620b();
        AbstractC3257a.a.m12625g(objM12620b, this.f11524a);
        AbstractC3257a.a.m12627i(objM12620b, this.f11525b);
        AbstractC3257a.a.m12626h(objM12620b, this.f11526c);
        AbstractC3257a.a.m12621c(objM12620b, this.f11527d);
        AbstractC3257a.a.m12623e(objM12620b, this.f11528e);
        AbstractC3257a.a.m12624f(objM12620b, this.f11529f);
        AbstractC3257a.a.m12622d(objM12620b, this.f11530i);
        AbstractC3258b.a.m12629a(objM12620b, this.f11531n);
        Object objM12619a = AbstractC3257a.a.m12619a(objM12620b);
        this.f11532o = objM12619a;
        return objM12619a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f11525b) + ", " + ((Object) this.f11526c) + ", " + ((Object) this.f11527d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        AbstractC3257a.m12618i(m12594b(), parcel, i10);
    }
}
