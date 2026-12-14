package expo.modules.kotlin.jni.worklets;

import com.facebook.jni.HybridData;
import expo.modules.kotlin.jni.Destructible;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0019\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0017\u0010\u0005\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m34231d2 = {"Lexpo/modules/kotlin/jni/worklets/Serializable;", "Lexpo/modules/kotlin/jni/Destructible;", "Lcom/facebook/jni/HybridData;", "mHybridData", "", "type", "<init>", "(Lcom/facebook/jni/HybridData;I)V", "", "finalize", "()V", "c", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/jni/HybridData;", "Lexpo/modules/kotlin/jni/worklets/Serializable$a;", "a", "Lexpo/modules/kotlin/jni/worklets/Serializable$a;", "()Lexpo/modules/kotlin/jni/worklets/Serializable$a;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class Serializable implements Destructible {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final EnumC6289a type;
    private final HybridData mHybridData;

    /* JADX INFO: renamed from: expo.modules.kotlin.jni.worklets.Serializable$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum EnumC6289a {
        Undefined(1),
        Null(2),
        Boolean(3),
        Number(4),
        BigInt(5),
        String(6),
        Object(7),
        Array(8),
        Map(9),
        Set(10),
        Worklet(11),
        RemoteFunction(12),
        Handle(13),
        HostObject(14),
        HostFunction(15),
        ArrayBuffer(16),
        TurboModuleLike(17),
        Import(18),
        Synchronizable(19),
        Custom(20);


        /* JADX INFO: renamed from: C */
        private static final /* synthetic */ EnumEntries f23913C = AbstractC8800a.m37687a(m26922a());

        /* JADX INFO: renamed from: a */
        private final int f23933a;

        EnumC6289a(int i10) {
            this.f23933a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static EnumEntries m26923b() {
            return f23913C;
        }

        /* JADX INFO: renamed from: c */
        public final int m26924c() {
            return this.f23933a;
        }
    }

    private Serializable(HybridData hybridData, int i10) {
        this.mHybridData = hybridData;
        for (EnumC6289a enumC6289a : EnumC6289a.m26923b()) {
            if (enumC6289a.m26924c() == i10) {
                this.type = enumC6289a;
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC6289a getType() {
        return this.type;
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* JADX INFO: renamed from: c, reason: from getter */
    public HybridData getMHybridData() {
        return this.mHybridData;
    }

    protected final void finalize() {
        this.mHybridData.resetNative();
    }
}
