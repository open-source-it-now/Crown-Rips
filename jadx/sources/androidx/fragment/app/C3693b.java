package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.AbstractC3745f;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3693b implements Parcelable {
    public static final Parcelable.Creator<C3693b> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    final int[] f14660a;

    /* JADX INFO: renamed from: b */
    final ArrayList f14661b;

    /* JADX INFO: renamed from: c */
    final int[] f14662c;

    /* JADX INFO: renamed from: d */
    final int[] f14663d;

    /* JADX INFO: renamed from: e */
    final int f14664e;

    /* JADX INFO: renamed from: f */
    final String f14665f;

    /* JADX INFO: renamed from: i */
    final int f14666i;

    /* JADX INFO: renamed from: n */
    final int f14667n;

    /* JADX INFO: renamed from: o */
    final CharSequence f14668o;

    /* JADX INFO: renamed from: p */
    final int f14669p;

    /* JADX INFO: renamed from: q */
    final CharSequence f14670q;

    /* JADX INFO: renamed from: r */
    final ArrayList f14671r;

    /* JADX INFO: renamed from: s */
    final ArrayList f14672s;

    /* JADX INFO: renamed from: t */
    final boolean f14673t;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3693b createFromParcel(Parcel parcel) {
            return new C3693b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3693b[] newArray(int i10) {
            return new C3693b[i10];
        }
    }

    C3693b(C3692a c3692a) {
        int size = c3692a.f14523c.size();
        this.f14660a = new int[size * 6];
        if (!c3692a.f14529i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f14661b = new ArrayList(size);
        this.f14662c = new int[size];
        this.f14663d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC3667E.a aVar = (AbstractC3667E.a) c3692a.f14523c.get(i11);
            int i12 = i10 + 1;
            this.f14660a[i10] = aVar.f14540a;
            ArrayList arrayList = this.f14661b;
            Fragment fragment = aVar.f14541b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f14660a;
            iArr[i12] = aVar.f14542c ? 1 : 0;
            iArr[i10 + 2] = aVar.f14543d;
            iArr[i10 + 3] = aVar.f14544e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f14545f;
            i10 += 6;
            iArr[i13] = aVar.f14546g;
            this.f14662c[i11] = aVar.f14547h.ordinal();
            this.f14663d[i11] = aVar.f14548i.ordinal();
        }
        this.f14664e = c3692a.f14528h;
        this.f14665f = c3692a.f14531k;
        this.f14666i = c3692a.f14658v;
        this.f14667n = c3692a.f14532l;
        this.f14668o = c3692a.f14533m;
        this.f14669p = c3692a.f14534n;
        this.f14670q = c3692a.f14535o;
        this.f14671r = c3692a.f14536p;
        this.f14672s = c3692a.f14537q;
        this.f14673t = c3692a.f14538r;
    }

    /* JADX INFO: renamed from: a */
    private void m15920a(C3692a c3692a) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f14660a.length) {
                c3692a.f14528h = this.f14664e;
                c3692a.f14531k = this.f14665f;
                c3692a.f14529i = true;
                c3692a.f14532l = this.f14667n;
                c3692a.f14533m = this.f14668o;
                c3692a.f14534n = this.f14669p;
                c3692a.f14535o = this.f14670q;
                c3692a.f14536p = this.f14671r;
                c3692a.f14537q = this.f14672s;
                c3692a.f14538r = this.f14673t;
                return;
            }
            AbstractC3667E.a aVar = new AbstractC3667E.a();
            int i12 = i10 + 1;
            aVar.f14540a = this.f14660a[i10];
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Instantiate " + c3692a + " op #" + i11 + " base fragment #" + this.f14660a[i12]);
            }
            aVar.f14547h = AbstractC3745f.b.values()[this.f14662c[i11]];
            aVar.f14548i = AbstractC3745f.b.values()[this.f14663d[i11]];
            int[] iArr = this.f14660a;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f14542c = z10;
            int i14 = iArr[i13];
            aVar.f14543d = i14;
            int i15 = iArr[i10 + 3];
            aVar.f14544e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar.f14545f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar.f14546g = i18;
            c3692a.f14524d = i14;
            c3692a.f14525e = i15;
            c3692a.f14526f = i17;
            c3692a.f14527g = i18;
            c3692a.m15810e(aVar);
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C3692a m15921b(AbstractC3714w abstractC3714w) {
        C3692a c3692a = new C3692a(abstractC3714w);
        m15920a(c3692a);
        c3692a.f14658v = this.f14666i;
        for (int i10 = 0; i10 < this.f14661b.size(); i10++) {
            String str = (String) this.f14661b.get(i10);
            if (str != null) {
                ((AbstractC3667E.a) c3692a.f14523c.get(i10)).f14541b = abstractC3714w.m16094g0(str);
            }
        }
        c3692a.m15910p(1);
        return c3692a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f14660a);
        parcel.writeStringList(this.f14661b);
        parcel.writeIntArray(this.f14662c);
        parcel.writeIntArray(this.f14663d);
        parcel.writeInt(this.f14664e);
        parcel.writeString(this.f14665f);
        parcel.writeInt(this.f14666i);
        parcel.writeInt(this.f14667n);
        TextUtils.writeToParcel(this.f14668o, parcel, 0);
        parcel.writeInt(this.f14669p);
        TextUtils.writeToParcel(this.f14670q, parcel, 0);
        parcel.writeStringList(this.f14671r);
        parcel.writeStringList(this.f14672s);
        parcel.writeInt(this.f14673t ? 1 : 0);
    }

    C3693b(Parcel parcel) {
        this.f14660a = parcel.createIntArray();
        this.f14661b = parcel.createStringArrayList();
        this.f14662c = parcel.createIntArray();
        this.f14663d = parcel.createIntArray();
        this.f14664e = parcel.readInt();
        this.f14665f = parcel.readString();
        this.f14666i = parcel.readInt();
        this.f14667n = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f14668o = (CharSequence) creator.createFromParcel(parcel);
        this.f14669p = parcel.readInt();
        this.f14670q = (CharSequence) creator.createFromParcel(parcel);
        this.f14671r = parcel.createStringArrayList();
        this.f14672s = parcel.createStringArrayList();
        this.f14673t = parcel.readInt() != 0;
    }
}
