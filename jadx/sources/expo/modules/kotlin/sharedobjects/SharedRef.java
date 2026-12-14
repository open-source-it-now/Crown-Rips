package expo.modules.kotlin.sharedobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p472m7.AbstractC8276b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34231d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedRef;", "RefType", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "ref", "Lm7/b;", "runtime", "<init>", "(Ljava/lang/Object;Lm7/b;)V", "c", "Ljava/lang/Object;", "g1", "()Ljava/lang/Object;", "", "d", "Ljava/lang/String;", "f1", "()Ljava/lang/String;", "nativeRefType", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class SharedRef<RefType> extends SharedObject {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object ref;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String nativeRefType;

    public /* synthetic */ SharedRef(Object obj, AbstractC8276b abstractC8276b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? null : abstractC8276b);
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public String getNativeRefType() {
        return this.nativeRefType;
    }

    /* JADX INFO: renamed from: g1, reason: from getter */
    public final Object getRef() {
        return this.ref;
    }

    public SharedRef(Object obj, AbstractC8276b abstractC8276b) {
        super(abstractC8276b);
        this.ref = obj;
        this.nativeRefType = "unknown";
    }
}
