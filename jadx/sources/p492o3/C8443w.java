package p492o3;

import com.google.android.gms.common.Scopes;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o3.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8443w {

    /* JADX INFO: renamed from: d */
    public static final a f32116d = new a(null);

    /* JADX INFO: renamed from: a */
    private final Set f32117a;

    /* JADX INFO: renamed from: b */
    private final String f32118b;

    /* JADX INFO: renamed from: c */
    private final String f32119c;

    /* JADX INFO: renamed from: o3.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C8443w(Collection collection, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
        }
        this(collection, str);
    }

    /* JADX INFO: renamed from: a */
    public final String m36584a() {
        return this.f32119c;
    }

    /* JADX INFO: renamed from: b */
    public final String m36585b() {
        return this.f32118b;
    }

    /* JADX INFO: renamed from: c */
    public final Set m36586c() {
        return this.f32117a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8443w(Collection collection, String nonce) {
        this(collection, nonce, C8411L.m36383c());
        Intrinsics.checkNotNullParameter(nonce, "nonce");
    }

    public C8443w(Collection collection, String nonce, String codeVerifier) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        if (C8410K.m36380a(nonce) && C8411L.m36384d(codeVerifier)) {
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add(Scopes.OPEN_ID);
            Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(permissions)");
            this.f32117a = setUnmodifiableSet;
            this.f32118b = nonce;
            this.f32119c = codeVerifier;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
