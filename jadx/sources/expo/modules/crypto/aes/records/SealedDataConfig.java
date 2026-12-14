package expo.modules.crypto.aes.records;

import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6752j;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.C6763u;
import p409h8.EnumC6764v;
import p409h8.InterfaceC6754l;
import p409h8.InterfaceC6756n;
import p409h8.InterfaceC6758p;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001fB\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\fR \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u0012\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006 "}, m34231d2 = {"Lexpo/modules/crypto/aes/records/SealedDataConfig;", "Lk7/e;", "Lh8/l;", "", "ivLength", "tagLength", "<init>", "(II)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()I", "component2", "copy", "(II)Lexpo/modules/crypto/aes/records/SealedDataConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getIvLength", "getIvLength$annotations", "()V", "getTagLength", "getTagLength$annotations", "a", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final /* data */ class SealedDataConfig implements InterfaceC7910e, InterfaceC6754l {
    public int ivLength;
    public int tagLength;

    /* JADX INFO: renamed from: expo.modules.crypto.aes.records.SealedDataConfig$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6220a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6220a f23704a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23705b;

        static {
            C6220a c6220a = new C6220a();
            f23704a = c6220a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar = C6763u.f26763b;
            f23705b = new C6753k(SealedDataConfig.class, c6750hArr, new C6755m[]{new C6755m("ivLength", enumC6764v, c6750hArr2, aVar, 0, c6220a, false, true, false), new C6755m("tagLength", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, aVar, 1, c6220a, false, true, false)}, new C6752j[]{new C6752j("component1", enumC6764v), new C6752j("component2", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
        }

        private C6220a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            int ivLength;
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.SealedDataConfig");
                ivLength = ((SealedDataConfig) obj).getIvLength();
            } else {
                if (i10 != 1) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.SealedDataConfig");
                ivLength = ((SealedDataConfig) obj).getTagLength();
            }
            return Integer.valueOf(ivLength);
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.SealedDataConfig");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Int");
                ((SealedDataConfig) obj).ivLength = ((Integer) obj2).intValue();
                return;
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.SealedDataConfig");
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Int");
            ((SealedDataConfig) obj).tagLength = ((Integer) obj2).intValue();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SealedDataConfig() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }

    public static /* synthetic */ SealedDataConfig copy$default(SealedDataConfig sealedDataConfig, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = sealedDataConfig.ivLength;
        }
        if ((i12 & 2) != 0) {
            i11 = sealedDataConfig.tagLength;
        }
        return sealedDataConfig.copy(i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIvLength() {
        return this.ivLength;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTagLength() {
        return this.tagLength;
    }

    public final SealedDataConfig copy(int ivLength, int tagLength) {
        return new SealedDataConfig(ivLength, tagLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SealedDataConfig)) {
            return false;
        }
        SealedDataConfig sealedDataConfig = (SealedDataConfig) other;
        return this.ivLength == sealedDataConfig.ivLength && this.tagLength == sealedDataConfig.tagLength;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6220a.f23705b;
    }

    public final int getIvLength() {
        return this.ivLength;
    }

    public final int getTagLength() {
        return this.tagLength;
    }

    public int hashCode() {
        return (Integer.hashCode(this.ivLength) * 31) + Integer.hashCode(this.tagLength);
    }

    public String toString() {
        return "SealedDataConfig(ivLength=" + this.ivLength + ", tagLength=" + this.tagLength + ")";
    }

    public SealedDataConfig(int i10, int i11) {
        this.ivLength = i10;
        this.tagLength = i11;
    }

    public /* synthetic */ SealedDataConfig(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 12 : i10, (i12 & 2) != 0 ? 16 : i11);
    }

    @InterfaceC7906a
    public static /* synthetic */ void getIvLength$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getTagLength$annotations() {
    }
}
