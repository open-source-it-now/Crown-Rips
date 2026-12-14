package p204R;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: R.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2105a implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final Parcelable f7255a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC2105a f7254b = new a();
    public static final Parcelable.Creator<AbstractC2105a> CREATOR = new b();

    /* JADX INFO: renamed from: R.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC2105a {
        a() {
            super((a) null);
        }
    }

    /* JADX INFO: renamed from: R.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Parcelable.ClassLoaderCreator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2105a createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC2105a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC2105a.f7254b;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbstractC2105a[] newArray(int i10) {
            return new AbstractC2105a[i10];
        }
    }

    /* synthetic */ AbstractC2105a(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final Parcelable m8120a() {
        return this.f7255a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f7255a, i10);
    }

    private AbstractC2105a() {
        this.f7255a = null;
    }

    protected AbstractC2105a(Parcelable parcelable) {
        if (parcelable != null) {
            this.f7255a = parcelable == f7254b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    protected AbstractC2105a(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f7255a = parcelable == null ? f7254b : parcelable;
    }
}
