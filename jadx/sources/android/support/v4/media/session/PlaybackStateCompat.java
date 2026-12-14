package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C3265a();

    /* JADX INFO: renamed from: a */
    final int f11560a;

    /* JADX INFO: renamed from: b */
    final long f11561b;

    /* JADX INFO: renamed from: c */
    final long f11562c;

    /* JADX INFO: renamed from: d */
    final float f11563d;

    /* JADX INFO: renamed from: e */
    final long f11564e;

    /* JADX INFO: renamed from: f */
    final int f11565f;

    /* JADX INFO: renamed from: i */
    final CharSequence f11566i;

    /* JADX INFO: renamed from: n */
    final long f11567n;

    /* JADX INFO: renamed from: o */
    List f11568o;

    /* JADX INFO: renamed from: p */
    final long f11569p;

    /* JADX INFO: renamed from: q */
    final Bundle f11570q;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C3264a();

        /* JADX INFO: renamed from: a */
        private final String f11571a;

        /* JADX INFO: renamed from: b */
        private final CharSequence f11572b;

        /* JADX INFO: renamed from: c */
        private final int f11573c;

        /* JADX INFO: renamed from: d */
        private final Bundle f11574d;

        /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class C3264a implements Parcelable.Creator {
            C3264a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        CustomAction(Parcel parcel) {
            this.f11571a = parcel.readString();
            this.f11572b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f11573c = parcel.readInt();
            this.f11574d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f11572b) + ", mIcon=" + this.f11573c + ", mExtras=" + this.f11574d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f11571a);
            TextUtils.writeToParcel(this.f11572b, parcel, i10);
            parcel.writeInt(this.f11573c);
            parcel.writeBundle(this.f11574d);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3265a implements Parcelable.Creator {
        C3265a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f11560a = parcel.readInt();
        this.f11561b = parcel.readLong();
        this.f11563d = parcel.readFloat();
        this.f11567n = parcel.readLong();
        this.f11562c = parcel.readLong();
        this.f11564e = parcel.readLong();
        this.f11566i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f11568o = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f11569p = parcel.readLong();
        this.f11570q = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f11565f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f11560a + ", position=" + this.f11561b + ", buffered position=" + this.f11562c + ", speed=" + this.f11563d + ", updated=" + this.f11567n + ", actions=" + this.f11564e + ", error code=" + this.f11565f + ", error message=" + this.f11566i + ", custom actions=" + this.f11568o + ", active item id=" + this.f11569p + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f11560a);
        parcel.writeLong(this.f11561b);
        parcel.writeFloat(this.f11563d);
        parcel.writeLong(this.f11567n);
        parcel.writeLong(this.f11562c);
        parcel.writeLong(this.f11564e);
        TextUtils.writeToParcel(this.f11566i, parcel, i10);
        parcel.writeTypedList(this.f11568o);
        parcel.writeLong(this.f11569p);
        parcel.writeBundle(this.f11570q);
        parcel.writeInt(this.f11565f);
    }
}
