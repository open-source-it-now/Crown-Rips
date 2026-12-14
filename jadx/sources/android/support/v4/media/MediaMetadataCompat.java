package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.collection.C3487a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* JADX INFO: renamed from: b */
    static final C3487a f11541b;

    /* JADX INFO: renamed from: c */
    private static final String[] f11542c;

    /* JADX INFO: renamed from: d */
    private static final String[] f11543d;

    /* JADX INFO: renamed from: e */
    private static final String[] f11544e;

    /* JADX INFO: renamed from: a */
    final Bundle f11545a;

    /* JADX INFO: renamed from: android.support.v4.media.MediaMetadataCompat$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3255a implements Parcelable.Creator {
        C3255a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat[] newArray(int i10) {
            return new MediaMetadataCompat[i10];
        }
    }

    static {
        C3487a c3487a = new C3487a();
        f11541b = c3487a;
        c3487a.put("android.media.metadata.TITLE", 1);
        c3487a.put("android.media.metadata.ARTIST", 1);
        c3487a.put("android.media.metadata.DURATION", 0);
        c3487a.put("android.media.metadata.ALBUM", 1);
        c3487a.put("android.media.metadata.AUTHOR", 1);
        c3487a.put("android.media.metadata.WRITER", 1);
        c3487a.put("android.media.metadata.COMPOSER", 1);
        c3487a.put("android.media.metadata.COMPILATION", 1);
        c3487a.put("android.media.metadata.DATE", 1);
        c3487a.put("android.media.metadata.YEAR", 0);
        c3487a.put("android.media.metadata.GENRE", 1);
        c3487a.put("android.media.metadata.TRACK_NUMBER", 0);
        c3487a.put("android.media.metadata.NUM_TRACKS", 0);
        c3487a.put("android.media.metadata.DISC_NUMBER", 0);
        c3487a.put("android.media.metadata.ALBUM_ARTIST", 1);
        c3487a.put("android.media.metadata.ART", 2);
        c3487a.put("android.media.metadata.ART_URI", 1);
        c3487a.put("android.media.metadata.ALBUM_ART", 2);
        c3487a.put("android.media.metadata.ALBUM_ART_URI", 1);
        c3487a.put("android.media.metadata.USER_RATING", 3);
        c3487a.put("android.media.metadata.RATING", 3);
        c3487a.put("android.media.metadata.DISPLAY_TITLE", 1);
        c3487a.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c3487a.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c3487a.put("android.media.metadata.DISPLAY_ICON", 2);
        c3487a.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c3487a.put("android.media.metadata.MEDIA_ID", 1);
        c3487a.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c3487a.put("android.media.metadata.MEDIA_URI", 1);
        c3487a.put("android.media.metadata.ADVERTISEMENT", 0);
        c3487a.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f11542c = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f11543d = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        f11544e = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new C3255a();
    }

    MediaMetadataCompat(Parcel parcel) {
        this.f11545a = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.f11545a);
    }
}
