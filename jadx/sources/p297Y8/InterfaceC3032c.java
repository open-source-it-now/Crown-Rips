package p297Y8;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4026n;
import p336b9.InterfaceC4035w;
import p449k9.C7922f;

/* JADX INFO: renamed from: Y8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3032c {

    /* JADX INFO: renamed from: Y8.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC3032c {

        /* JADX INFO: renamed from: a */
        public static final a f10867a = new a();

        private a() {
        }

        @Override // p297Y8.InterfaceC3032c
        /* JADX INFO: renamed from: a */
        public Set mo11717a() {
            return AbstractC7953V.m34364e();
        }

        @Override // p297Y8.InterfaceC3032c
        /* JADX INFO: renamed from: c */
        public InterfaceC4026n mo11719c(C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return null;
        }

        @Override // p297Y8.InterfaceC3032c
        /* JADX INFO: renamed from: d */
        public Set mo11720d() {
            return AbstractC7953V.m34364e();
        }

        @Override // p297Y8.InterfaceC3032c
        /* JADX INFO: renamed from: e */
        public Set mo11721e() {
            return AbstractC7953V.m34364e();
        }

        @Override // p297Y8.InterfaceC3032c
        /* JADX INFO: renamed from: f */
        public InterfaceC4035w mo11722f(C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return null;
        }

        @Override // p297Y8.InterfaceC3032c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public List mo11718b(C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return CollectionsKt.m34527m();
        }
    }

    /* JADX INFO: renamed from: a */
    Set mo11717a();

    /* JADX INFO: renamed from: b */
    Collection mo11718b(C7922f c7922f);

    /* JADX INFO: renamed from: c */
    InterfaceC4026n mo11719c(C7922f c7922f);

    /* JADX INFO: renamed from: d */
    Set mo11720d();

    /* JADX INFO: renamed from: e */
    Set mo11721e();

    /* JADX INFO: renamed from: f */
    InterfaceC4035w mo11722f(C7922f c7922f);
}
