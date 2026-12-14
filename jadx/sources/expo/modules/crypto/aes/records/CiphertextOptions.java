package expo.modules.crypto.aes.records;

import expo.modules.crypto.aes.enums.DataFormat;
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
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\rR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u000f¨\u0006$"}, m34231d2 = {"Lexpo/modules/crypto/aes/records/CiphertextOptions;", "Lk7/e;", "Lh8/l;", "", "includeTag", "Lexpo/modules/crypto/aes/enums/DataFormat;", "outputFormat", "<init>", "(ZLexpo/modules/crypto/aes/enums/DataFormat;)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()Z", "component2", "()Lexpo/modules/crypto/aes/enums/DataFormat;", "copy", "(ZLexpo/modules/crypto/aes/enums/DataFormat;)Lexpo/modules/crypto/aes/records/CiphertextOptions;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getIncludeTag", "getIncludeTag$annotations", "()V", "Lexpo/modules/crypto/aes/enums/DataFormat;", "getOutputFormat", "getOutputFormat$annotations", "a", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final /* data */ class CiphertextOptions implements InterfaceC7910e, InterfaceC6754l {
    public boolean includeTag;
    public DataFormat outputFormat;

    /* JADX INFO: renamed from: expo.modules.crypto.aes.records.CiphertextOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6217a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6217a f23698a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23699b;

        static {
            C6217a c6217a = new C6217a();
            f23698a = c6217a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            f23699b = new C6753k(CiphertextOptions.class, c6750hArr, new C6755m[]{new C6755m("includeTag", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26775n, 0, c6217a, false, true, false), new C6755m("outputFormat", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29612h(DataFormat.class, false, null), 1, c6217a, false, true, false)}, new C6752j[]{new C6752j("component1", enumC6764v), new C6752j("component2", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
        }

        private C6217a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.CiphertextOptions");
                return Boolean.valueOf(((CiphertextOptions) obj).getIncludeTag());
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.CiphertextOptions");
            return ((CiphertextOptions) obj).getOutputFormat();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.CiphertextOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                ((CiphertextOptions) obj).includeTag = ((Boolean) obj2).booleanValue();
                return;
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.CiphertextOptions");
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type expo.modules.crypto.aes.enums.DataFormat");
            ((CiphertextOptions) obj).outputFormat = (DataFormat) obj2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CiphertextOptions() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CiphertextOptions copy$default(CiphertextOptions ciphertextOptions, boolean z10, DataFormat dataFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = ciphertextOptions.includeTag;
        }
        if ((i10 & 2) != 0) {
            dataFormat = ciphertextOptions.outputFormat;
        }
        return ciphertextOptions.copy(z10, dataFormat);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIncludeTag() {
        return this.includeTag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DataFormat getOutputFormat() {
        return this.outputFormat;
    }

    public final CiphertextOptions copy(boolean includeTag, DataFormat outputFormat) {
        Intrinsics.checkNotNullParameter(outputFormat, "outputFormat");
        return new CiphertextOptions(includeTag, outputFormat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CiphertextOptions)) {
            return false;
        }
        CiphertextOptions ciphertextOptions = (CiphertextOptions) other;
        return this.includeTag == ciphertextOptions.includeTag && this.outputFormat == ciphertextOptions.outputFormat;
    }

    public final boolean getIncludeTag() {
        return this.includeTag;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6217a.f23699b;
    }

    public final DataFormat getOutputFormat() {
        return this.outputFormat;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.includeTag) * 31) + this.outputFormat.hashCode();
    }

    public String toString() {
        return "CiphertextOptions(includeTag=" + this.includeTag + ", outputFormat=" + this.outputFormat + ")";
    }

    public CiphertextOptions(boolean z10, DataFormat outputFormat) {
        Intrinsics.checkNotNullParameter(outputFormat, "outputFormat");
        this.includeTag = z10;
        this.outputFormat = outputFormat;
    }

    public /* synthetic */ CiphertextOptions(boolean z10, DataFormat dataFormat, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? DataFormat.BYTES : dataFormat);
    }

    @InterfaceC7906a
    public static /* synthetic */ void getIncludeTag$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getOutputFormat$annotations() {
    }
}
