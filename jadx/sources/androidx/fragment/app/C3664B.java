package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC3745f;

/* JADX INFO: renamed from: androidx.fragment.app.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3664B implements Parcelable {
    public static final Parcelable.Creator<C3664B> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    final String f14496a;

    /* JADX INFO: renamed from: b */
    final String f14497b;

    /* JADX INFO: renamed from: c */
    final boolean f14498c;

    /* JADX INFO: renamed from: d */
    final int f14499d;

    /* JADX INFO: renamed from: e */
    final int f14500e;

    /* JADX INFO: renamed from: f */
    final String f14501f;

    /* JADX INFO: renamed from: i */
    final boolean f14502i;

    /* JADX INFO: renamed from: n */
    final boolean f14503n;

    /* JADX INFO: renamed from: o */
    final boolean f14504o;

    /* JADX INFO: renamed from: p */
    final Bundle f14505p;

    /* JADX INFO: renamed from: q */
    final boolean f14506q;

    /* JADX INFO: renamed from: r */
    final int f14507r;

    /* JADX INFO: renamed from: s */
    Bundle f14508s;

    /* JADX INFO: renamed from: androidx.fragment.app.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3664B createFromParcel(Parcel parcel) {
            return new C3664B(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3664B[] newArray(int i10) {
            return new C3664B[i10];
        }
    }

    C3664B(Fragment fragment) {
        this.f14496a = fragment.getClass().getName();
        this.f14497b = fragment.mWho;
        this.f14498c = fragment.mFromLayout;
        this.f14499d = fragment.mFragmentId;
        this.f14500e = fragment.mContainerId;
        this.f14501f = fragment.mTag;
        this.f14502i = fragment.mRetainInstance;
        this.f14503n = fragment.mRemoving;
        this.f14504o = fragment.mDetached;
        this.f14505p = fragment.mArguments;
        this.f14506q = fragment.mHidden;
        this.f14507r = fragment.mMaxState.ordinal();
    }

    /* JADX INFO: renamed from: a */
    Fragment m15754a(AbstractC3705n abstractC3705n, ClassLoader classLoader) {
        Fragment fragmentMo15982a = abstractC3705n.mo15982a(classLoader, this.f14496a);
        Bundle bundle = this.f14505p;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentMo15982a.setArguments(this.f14505p);
        fragmentMo15982a.mWho = this.f14497b;
        fragmentMo15982a.mFromLayout = this.f14498c;
        fragmentMo15982a.mRestored = true;
        fragmentMo15982a.mFragmentId = this.f14499d;
        fragmentMo15982a.mContainerId = this.f14500e;
        fragmentMo15982a.mTag = this.f14501f;
        fragmentMo15982a.mRetainInstance = this.f14502i;
        fragmentMo15982a.mRemoving = this.f14503n;
        fragmentMo15982a.mDetached = this.f14504o;
        fragmentMo15982a.mHidden = this.f14506q;
        fragmentMo15982a.mMaxState = AbstractC3745f.b.values()[this.f14507r];
        Bundle bundle2 = this.f14508s;
        if (bundle2 != null) {
            fragmentMo15982a.mSavedFragmentState = bundle2;
            return fragmentMo15982a;
        }
        fragmentMo15982a.mSavedFragmentState = new Bundle();
        return fragmentMo15982a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f14496a);
        sb2.append(" (");
        sb2.append(this.f14497b);
        sb2.append(")}:");
        if (this.f14498c) {
            sb2.append(" fromLayout");
        }
        if (this.f14500e != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f14500e));
        }
        String str = this.f14501f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f14501f);
        }
        if (this.f14502i) {
            sb2.append(" retainInstance");
        }
        if (this.f14503n) {
            sb2.append(" removing");
        }
        if (this.f14504o) {
            sb2.append(" detached");
        }
        if (this.f14506q) {
            sb2.append(" hidden");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f14496a);
        parcel.writeString(this.f14497b);
        parcel.writeInt(this.f14498c ? 1 : 0);
        parcel.writeInt(this.f14499d);
        parcel.writeInt(this.f14500e);
        parcel.writeString(this.f14501f);
        parcel.writeInt(this.f14502i ? 1 : 0);
        parcel.writeInt(this.f14503n ? 1 : 0);
        parcel.writeInt(this.f14504o ? 1 : 0);
        parcel.writeBundle(this.f14505p);
        parcel.writeInt(this.f14506q ? 1 : 0);
        parcel.writeBundle(this.f14508s);
        parcel.writeInt(this.f14507r);
    }

    C3664B(Parcel parcel) {
        this.f14496a = parcel.readString();
        this.f14497b = parcel.readString();
        this.f14498c = parcel.readInt() != 0;
        this.f14499d = parcel.readInt();
        this.f14500e = parcel.readInt();
        this.f14501f = parcel.readString();
        this.f14502i = parcel.readInt() != 0;
        this.f14503n = parcel.readInt() != 0;
        this.f14504o = parcel.readInt() != 0;
        this.f14505p = parcel.readBundle();
        this.f14506q = parcel.readInt() != 0;
        this.f14508s = parcel.readBundle();
        this.f14507r = parcel.readInt();
    }
}
