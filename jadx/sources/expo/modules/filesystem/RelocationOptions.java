package expo.modules.filesystem;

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
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001cB\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001d"}, m34231d2 = {"Lexpo/modules/filesystem/RelocationOptions;", "Lk7/e;", "Lh8/l;", "", "overwrite", "<init>", "(Z)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()Z", "copy", "(Z)Lexpo/modules/filesystem/RelocationOptions;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getOverwrite", "getOverwrite$annotations", "()V", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final /* data */ class RelocationOptions implements InterfaceC7910e, InterfaceC6754l {
    public boolean overwrite;

    /* JADX INFO: renamed from: expo.modules.filesystem.RelocationOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6257a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6257a f23837a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23838b;

        static {
            C6257a c6257a = new C6257a();
            f23837a = c6257a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            f23838b = new C6753k(RelocationOptions.class, c6750hArr, new C6755m[]{new C6755m("overwrite", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26775n, 0, c6257a, false, true, false)}, new C6752j[]{new C6752j("component1", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
        }

        private C6257a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 != 0) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.RelocationOptions");
            return Boolean.valueOf(((RelocationOptions) obj).getOverwrite());
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 != 0) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.filesystem.RelocationOptions");
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            ((RelocationOptions) obj).overwrite = ((Boolean) obj2).booleanValue();
        }
    }

    public RelocationOptions() {
        this(false, 1, null);
    }

    public static /* synthetic */ RelocationOptions copy$default(RelocationOptions relocationOptions, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = relocationOptions.overwrite;
        }
        return relocationOptions.copy(z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOverwrite() {
        return this.overwrite;
    }

    public final RelocationOptions copy(boolean overwrite) {
        return new RelocationOptions(overwrite);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RelocationOptions) && this.overwrite == ((RelocationOptions) other).overwrite;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6257a.f23838b;
    }

    public final boolean getOverwrite() {
        return this.overwrite;
    }

    public int hashCode() {
        return Boolean.hashCode(this.overwrite);
    }

    public String toString() {
        return "RelocationOptions(overwrite=" + this.overwrite + ")";
    }

    public RelocationOptions(boolean z10) {
        this.overwrite = z10;
    }

    public /* synthetic */ RelocationOptions(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @InterfaceC7906a
    public static /* synthetic */ void getOverwrite$annotations() {
    }
}
