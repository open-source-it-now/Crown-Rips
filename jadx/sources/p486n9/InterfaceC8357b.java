package p486n9;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p449k9.C7920d;
import p449k9.C7922f;
import p498o9.AbstractC8498i;

/* JADX INFO: renamed from: n9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8357b {

    /* JADX INFO: renamed from: n9.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC8357b {

        /* JADX INFO: renamed from: a */
        public static final a f31629a = new a();

        private a() {
        }

        @Override // p486n9.InterfaceC8357b
        /* JADX INFO: renamed from: a */
        public String mo35943a(InterfaceC1399h classifier, AbstractC8369n renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            if (classifier instanceof InterfaceC1410m0) {
                C7922f name = ((InterfaceC1410m0) classifier).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return renderer.mo35973R(name, false);
            }
            C7920d c7920dM36739m = AbstractC8498i.m36739m(classifier);
            Intrinsics.checkNotNullExpressionValue(c7920dM36739m, "getFqName(...)");
            return renderer.mo35972Q(c7920dM36739m);
        }
    }

    /* JADX INFO: renamed from: n9.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC8357b {

        /* JADX INFO: renamed from: a */
        public static final b f31630a = new b();

        private b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [L8.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v1, types: [L8.J, L8.m] */
        /* JADX WARN: Type inference failed for: r1v2, types: [L8.m] */
        @Override // p486n9.InterfaceC8357b
        /* JADX INFO: renamed from: a */
        public String mo35943a(InterfaceC1399h classifier, AbstractC8369n renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            if (classifier instanceof InterfaceC1410m0) {
                C7922f name = ((InterfaceC1410m0) classifier).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return renderer.mo35973R(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(classifier.getName());
                classifier = classifier.mo230b();
            } while (classifier instanceof InterfaceC1393e);
            return AbstractC8355G.m35936c(CollectionsKt.m34556P(arrayList));
        }
    }

    /* JADX INFO: renamed from: n9.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements InterfaceC8357b {

        /* JADX INFO: renamed from: a */
        public static final c f31631a = new c();

        private c() {
        }

        /* JADX INFO: renamed from: b */
        private final String m35944b(InterfaceC1399h interfaceC1399h) {
            C7922f name = interfaceC1399h.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String strM35935b = AbstractC8355G.m35935b(name);
            if (interfaceC1399h instanceof InterfaceC1410m0) {
                return strM35935b;
            }
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1399h.mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
            String strM35945c = m35945c(interfaceC1409mMo230b);
            if (strM35945c == null || Intrinsics.m34617b(strM35945c, "")) {
                return strM35935b;
            }
            return strM35945c + '.' + strM35935b;
        }

        /* JADX INFO: renamed from: c */
        private final String m35945c(InterfaceC1409m interfaceC1409m) {
            if (interfaceC1409m instanceof InterfaceC1393e) {
                return m35944b((InterfaceC1399h) interfaceC1409m);
            }
            if (interfaceC1409m instanceof InterfaceC1373N) {
                return AbstractC8355G.m35934a(((InterfaceC1373N) interfaceC1409m).mo5180d().m34155i());
            }
            return null;
        }

        @Override // p486n9.InterfaceC8357b
        /* JADX INFO: renamed from: a */
        public String mo35943a(InterfaceC1399h classifier, AbstractC8369n renderer) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            return m35944b(classifier);
        }
    }

    /* JADX INFO: renamed from: a */
    String mo35943a(InterfaceC1399h interfaceC1399h, AbstractC8369n abstractC8369n);
}
