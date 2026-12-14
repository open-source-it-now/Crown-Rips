package expo.modules.securestore;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6751i;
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
@Metadata(m34230d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001eB%\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u000e\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u000e\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0018\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m34231d2 = {"Lexpo/modules/securestore/SecureStoreOptions;", "Lk7/e;", "Ljava/io/Serializable;", "Lh8/l;", "", "authenticationPrompt", "keychainService", "", "requireAuthentication", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "Ljava/lang/String;", "getAuthenticationPrompt", "()Ljava/lang/String;", "setAuthenticationPrompt", "(Ljava/lang/String;)V", "getAuthenticationPrompt$annotations", "()V", "getKeychainService", "setKeychainService", "getKeychainService$annotations", "Z", "getRequireAuthentication", "()Z", "setRequireAuthentication", "(Z)V", "getRequireAuthentication$annotations", "a", "expo-secure-store_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class SecureStoreOptions implements InterfaceC7910e, Serializable, InterfaceC6754l {
    public String authenticationPrompt;
    public String keychainService;
    public boolean requireAuthentication;

    /* JADX INFO: renamed from: expo.modules.securestore.SecureStoreOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6325a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6325a f24013a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f24014b;

        static {
            C6325a c6325a = new C6325a();
            f24013a = c6325a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar = C6763u.f26773l;
            f24014b = new C6753k(SecureStoreOptions.class, c6750hArr, new C6755m[]{new C6755m("authenticationPrompt", enumC6764v, c6750hArr2, aVar, 0, c6325a, true, true, false), new C6755m("keychainService", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, aVar, 1, c6325a, true, true, false), new C6755m("requireAuthentication", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26775n, 2, c6325a, true, true, false)}, C6751i.f26739c, null);
        }

        private C6325a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.securestore.SecureStoreOptions");
                return ((SecureStoreOptions) obj).getAuthenticationPrompt();
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.securestore.SecureStoreOptions");
                return ((SecureStoreOptions) obj).getKeychainService();
            }
            if (i10 != 2) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.securestore.SecureStoreOptions");
            return Boolean.valueOf(((SecureStoreOptions) obj).getRequireAuthentication());
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.securestore.SecureStoreOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.String");
                ((SecureStoreOptions) obj).setAuthenticationPrompt((String) obj2);
            } else if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.securestore.SecureStoreOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.String");
                ((SecureStoreOptions) obj).setKeychainService((String) obj2);
            } else {
                if (i10 != 2) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.securestore.SecureStoreOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                ((SecureStoreOptions) obj).setRequireAuthentication(((Boolean) obj2).booleanValue());
            }
        }
    }

    public SecureStoreOptions() {
        this(null, null, false, 7, null);
    }

    public final String getAuthenticationPrompt() {
        return this.authenticationPrompt;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6325a.f24014b;
    }

    public final String getKeychainService() {
        return this.keychainService;
    }

    public final boolean getRequireAuthentication() {
        return this.requireAuthentication;
    }

    public final void setAuthenticationPrompt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authenticationPrompt = str;
    }

    public final void setKeychainService(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keychainService = str;
    }

    public final void setRequireAuthentication(boolean z10) {
        this.requireAuthentication = z10;
    }

    public SecureStoreOptions(String authenticationPrompt, String keychainService, boolean z10) {
        Intrinsics.checkNotNullParameter(authenticationPrompt, "authenticationPrompt");
        Intrinsics.checkNotNullParameter(keychainService, "keychainService");
        this.authenticationPrompt = authenticationPrompt;
        this.keychainService = keychainService;
        this.requireAuthentication = z10;
    }

    public /* synthetic */ SecureStoreOptions(String str, String str2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? " " : str, (i10 & 2) != 0 ? "key_v1" : str2, (i10 & 4) != 0 ? false : z10);
    }

    @InterfaceC7906a
    public static /* synthetic */ void getAuthenticationPrompt$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getKeychainService$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getRequireAuthentication$annotations() {
    }
}
