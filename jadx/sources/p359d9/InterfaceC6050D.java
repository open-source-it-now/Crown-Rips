package p359d9;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d9.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6050D {

    /* JADX INFO: renamed from: d9.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC6050D {

        /* JADX INFO: renamed from: a */
        public static final a f22908a = new a();

        private a() {
        }

        @Override // p359d9.InterfaceC6050D
        /* JADX INFO: renamed from: a */
        public List mo25632a(String packageFqName) {
            Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
            return CollectionsKt.m34527m();
        }
    }

    /* JADX INFO: renamed from: a */
    List mo25632a(String str);
}
