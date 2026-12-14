package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.C3487a;

/* JADX INFO: renamed from: androidx.versionedparcelable.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3918b extends AbstractC3917a {

    /* JADX INFO: renamed from: d */
    private final SparseIntArray f16001d;

    /* JADX INFO: renamed from: e */
    private final Parcel f16002e;

    /* JADX INFO: renamed from: f */
    private final int f16003f;

    /* JADX INFO: renamed from: g */
    private final int f16004g;

    /* JADX INFO: renamed from: h */
    private final String f16005h;

    /* JADX INFO: renamed from: i */
    private int f16006i;

    /* JADX INFO: renamed from: j */
    private int f16007j;

    /* JADX INFO: renamed from: k */
    private int f16008k;

    C3918b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C3487a(), new C3487a(), new C3487a());
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: A */
    public void mo17735A(byte[] bArr) {
        if (bArr == null) {
            this.f16002e.writeInt(-1);
        } else {
            this.f16002e.writeInt(bArr.length);
            this.f16002e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: C */
    protected void mo17737C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f16002e, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: E */
    public void mo17739E(int i10) {
        this.f16002e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: G */
    public void mo17741G(Parcelable parcelable) {
        this.f16002e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: I */
    public void mo17743I(String str) {
        this.f16002e.writeString(str);
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: a */
    public void mo17748a() {
        int i10 = this.f16006i;
        if (i10 >= 0) {
            int i11 = this.f16001d.get(i10);
            int iDataPosition = this.f16002e.dataPosition();
            this.f16002e.setDataPosition(i11);
            this.f16002e.writeInt(iDataPosition - i11);
            this.f16002e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: b */
    protected AbstractC3917a mo17749b() {
        Parcel parcel = this.f16002e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f16007j;
        if (i10 == this.f16003f) {
            i10 = this.f16004g;
        }
        return new C3918b(parcel, iDataPosition, i10, this.f16005h + "  ", this.f15998a, this.f15999b, this.f16000c);
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: g */
    public boolean mo17751g() {
        return this.f16002e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: i */
    public byte[] mo17753i() {
        int i10 = this.f16002e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f16002e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: k */
    protected CharSequence mo17755k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f16002e);
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: m */
    public boolean mo17757m(int i10) {
        while (this.f16007j < this.f16004g) {
            int i11 = this.f16008k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f16002e.setDataPosition(this.f16007j);
            int i12 = this.f16002e.readInt();
            this.f16008k = this.f16002e.readInt();
            this.f16007j += i12;
        }
        return this.f16008k == i10;
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: o */
    public int mo17759o() {
        return this.f16002e.readInt();
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: q */
    public Parcelable mo17761q() {
        return this.f16002e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: s */
    public String mo17763s() {
        return this.f16002e.readString();
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: w */
    public void mo17767w(int i10) {
        mo17748a();
        this.f16006i = i10;
        this.f16001d.put(i10, this.f16002e.dataPosition());
        mo17739E(0);
        mo17739E(i10);
    }

    @Override // androidx.versionedparcelable.AbstractC3917a
    /* JADX INFO: renamed from: y */
    public void mo17769y(boolean z10) {
        this.f16002e.writeInt(z10 ? 1 : 0);
    }

    private C3918b(Parcel parcel, int i10, int i11, String str, C3487a c3487a, C3487a c3487a2, C3487a c3487a3) {
        super(c3487a, c3487a2, c3487a3);
        this.f16001d = new SparseIntArray();
        this.f16006i = -1;
        this.f16008k = -1;
        this.f16002e = parcel;
        this.f16003f = i10;
        this.f16004g = i11;
        this.f16007j = i10;
        this.f16005h = str;
    }
}
