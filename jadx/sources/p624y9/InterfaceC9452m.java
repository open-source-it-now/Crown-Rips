package p624y9;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1434z;
import p386f9.C6515j;
import p410h9.C6773h;

/* JADX INFO: renamed from: y9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9452m {

    /* JADX INFO: renamed from: a */
    public static final a f35381a = a.f35382a;

    /* JADX INFO: renamed from: y9.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f35382a = new a();

        /* JADX INFO: renamed from: b */
        private static final InterfaceC9452m f35383b = new C9650a();

        /* JADX INFO: renamed from: y9.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9650a implements InterfaceC9452m {
            C9650a() {
            }

            @Override // p624y9.InterfaceC9452m
            /* JADX INFO: renamed from: a */
            public Pair mo40184a(C6515j proto, InterfaceC1434z ownerFunction, C6773h typeTable, C9437X typeDeserializer) {
                Intrinsics.checkNotNullParameter(proto, "proto");
                Intrinsics.checkNotNullParameter(ownerFunction, "ownerFunction");
                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                Intrinsics.checkNotNullParameter(typeDeserializer, "typeDeserializer");
                return null;
            }
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC9452m m40185a() {
            return f35383b;
        }
    }

    /* JADX INFO: renamed from: a */
    Pair mo40184a(C6515j c6515j, InterfaceC1434z interfaceC1434z, C6773h c6773h, C9437X c9437x);
}
