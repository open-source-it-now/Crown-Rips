package expo.modules.filesystem.legacy;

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
@Metadata(m34230d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\rR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u000f¨\u0006$"}, m34231d2 = {"Lexpo/modules/filesystem/legacy/WritingOptions;", "Lk7/e;", "Lh8/l;", "Lexpo/modules/filesystem/legacy/EncodingType;", "encoding", "", "append", "<init>", "(Lexpo/modules/filesystem/legacy/EncodingType;Z)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()Lexpo/modules/filesystem/legacy/EncodingType;", "component2", "()Z", "copy", "(Lexpo/modules/filesystem/legacy/EncodingType;Z)Lexpo/modules/filesystem/legacy/WritingOptions;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lexpo/modules/filesystem/legacy/EncodingType;", "getEncoding", "getEncoding$annotations", "()V", "Z", "getAppend", "getAppend$annotations", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final /* data */ class WritingOptions implements InterfaceC7910e, InterfaceC6754l {
    public boolean append;
    public EncodingType encoding;

    /* JADX INFO: renamed from: expo.modules.filesystem.legacy.WritingOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6273a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6273a f23871a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23872b;

        static {
            C6273a c6273a = new C6273a();
            f23871a = c6273a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            f23872b = new C6753k(WritingOptions.class, c6750hArr, new C6755m[]{new C6755m("encoding", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29612h(EncodingType.class, false, null), 0, c6273a, false, true, false), new C6755m("append", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26775n, 1, c6273a, false, true, false)}, new C6752j[]{new C6752j("component1", enumC6764v), new C6752j("component2", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
        }

        private C6273a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.legacy.WritingOptions");
                return ((WritingOptions) obj).getEncoding();
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.legacy.WritingOptions");
            return Boolean.valueOf(((WritingOptions) obj).getAppend());
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.legacy.WritingOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type expo.modules.filesystem.legacy.EncodingType");
                ((WritingOptions) obj).encoding = (EncodingType) obj2;
                return;
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.legacy.WritingOptions");
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            ((WritingOptions) obj).append = ((Boolean) obj2).booleanValue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WritingOptions() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ WritingOptions copy$default(WritingOptions writingOptions, EncodingType encodingType, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            encodingType = writingOptions.encoding;
        }
        if ((i10 & 2) != 0) {
            z10 = writingOptions.append;
        }
        return writingOptions.copy(encodingType, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EncodingType getEncoding() {
        return this.encoding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAppend() {
        return this.append;
    }

    public final WritingOptions copy(EncodingType encoding, boolean append) {
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        return new WritingOptions(encoding, append);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WritingOptions)) {
            return false;
        }
        WritingOptions writingOptions = (WritingOptions) other;
        return this.encoding == writingOptions.encoding && this.append == writingOptions.append;
    }

    public final boolean getAppend() {
        return this.append;
    }

    public final EncodingType getEncoding() {
        return this.encoding;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6273a.f23872b;
    }

    public int hashCode() {
        return (this.encoding.hashCode() * 31) + Boolean.hashCode(this.append);
    }

    public String toString() {
        return "WritingOptions(encoding=" + this.encoding + ", append=" + this.append + ")";
    }

    public WritingOptions(EncodingType encoding, boolean z10) {
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        this.encoding = encoding;
        this.append = z10;
    }

    public /* synthetic */ WritingOptions(EncodingType encodingType, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? EncodingType.UTF8 : encodingType, (i10 & 2) != 0 ? false : z10);
    }

    @InterfaceC7906a
    public static /* synthetic */ void getAppend$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getEncoding$annotations() {
    }
}
