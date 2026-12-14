package p165N8;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1393e;
import p449k9.C7922f;

/* JADX INFO: renamed from: N8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1744a {

    /* JADX INFO: renamed from: N8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC1744a {

        /* JADX INFO: renamed from: a */
        public static final a f5761a = new a();

        private a() {
        }

        @Override // p165N8.InterfaceC1744a
        /* JADX INFO: renamed from: b */
        public Collection mo4754b(C7922f name, InterfaceC1393e classDescriptor) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return CollectionsKt.m34527m();
        }

        @Override // p165N8.InterfaceC1744a
        /* JADX INFO: renamed from: c */
        public Collection mo4755c(InterfaceC1393e classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return CollectionsKt.m34527m();
        }

        @Override // p165N8.InterfaceC1744a
        /* JADX INFO: renamed from: d */
        public Collection mo4756d(InterfaceC1393e classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return CollectionsKt.m34527m();
        }

        @Override // p165N8.InterfaceC1744a
        /* JADX INFO: renamed from: e */
        public Collection mo4757e(InterfaceC1393e classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return CollectionsKt.m34527m();
        }
    }

    /* JADX INFO: renamed from: b */
    Collection mo4754b(C7922f c7922f, InterfaceC1393e interfaceC1393e);

    /* JADX INFO: renamed from: c */
    Collection mo4755c(InterfaceC1393e interfaceC1393e);

    /* JADX INFO: renamed from: d */
    Collection mo4756d(InterfaceC1393e interfaceC1393e);

    /* JADX INFO: renamed from: e */
    Collection mo4757e(InterfaceC1393e interfaceC1393e);
}
