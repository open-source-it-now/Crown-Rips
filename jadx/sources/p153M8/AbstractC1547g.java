package p153M8;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.EnumC0362N0;
import p105I8.AbstractC0989i;
import p105I8.C0995o;
import p141L8.InterfaceC1367H;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p525q9.C8808a;
import p525q9.C8809b;
import p525q9.C8818k;
import p525q9.C8831x;

/* JADX INFO: renamed from: M8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1547g {

    /* JADX INFO: renamed from: a */
    private static final C7922f f5145a;

    /* JADX INFO: renamed from: b */
    private static final C7922f f5146b;

    /* JADX INFO: renamed from: c */
    private static final C7922f f5147c;

    /* JADX INFO: renamed from: d */
    private static final C7922f f5148d;

    /* JADX INFO: renamed from: e */
    private static final C7922f f5149e;

    static {
        C7922f c7922fM34180f = C7922f.m34180f("message");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        f5145a = c7922fM34180f;
        C7922f c7922fM34180f2 = C7922f.m34180f("replaceWith");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f2, "identifier(...)");
        f5146b = c7922fM34180f2;
        C7922f c7922fM34180f3 = C7922f.m34180f(FirebaseAnalytics.Param.LEVEL);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f3, "identifier(...)");
        f5147c = c7922fM34180f3;
        C7922f c7922fM34180f4 = C7922f.m34180f("expression");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f4, "identifier(...)");
        f5148d = c7922fM34180f4;
        C7922f c7922fM34180f5 = C7922f.m34180f("imports");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f5, "identifier(...)");
        f5149e = c7922fM34180f5;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1543c m5832b(AbstractC0989i abstractC0989i, String message, String replaceWith, String level, boolean z10) {
        Intrinsics.checkNotNullParameter(abstractC0989i, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        Intrinsics.checkNotNullParameter(level, "level");
        C1552l c1552l = new C1552l(abstractC0989i, C0995o.a.f3140B, AbstractC7944L.m34336l(AbstractC8213r.m35247a(f5148d, new C8831x(replaceWith)), AbstractC8213r.m35247a(f5149e, new C8809b(CollectionsKt.m34527m(), new C1546f(abstractC0989i)))), false, 8, null);
        C7919c c7919c = C0995o.a.f3234y;
        Pair pairM35247a = AbstractC8213r.m35247a(f5145a, new C8831x(message));
        Pair pairM35247a2 = AbstractC8213r.m35247a(f5146b, new C8808a(c1552l));
        C7922f c7922f = f5147c;
        C7918b c7918bM34146c = C7918b.f30495d.m34146c(C0995o.a.f3138A);
        C7922f c7922fM34180f = C7922f.m34180f(level);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C1552l(abstractC0989i, c7919c, AbstractC7944L.m34336l(pairM35247a, pairM35247a2, AbstractC8213r.m35247a(c7922f, new C8818k(c7918bM34146c, c7922fM34180f))), z10);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC1543c m5833c(AbstractC0989i abstractC0989i, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return m5832b(abstractC0989i, str, str2, str3, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final AbstractC0367S m5834d(AbstractC0989i abstractC0989i, InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(module, "module");
        AbstractC0382d0 abstractC0382d0M3785m = module.mo2265o().m3785m(EnumC0362N0.INVARIANT, abstractC0989i.m3774X());
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3785m, "getArrayType(...)");
        return abstractC0382d0M3785m;
    }
}
