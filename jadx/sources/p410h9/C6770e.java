package p410h9;

import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p386f9.C6521p;
import p386f9.C6522q;
import p462l8.C8206k;
import p462l8.C8212q;

/* JADX INFO: renamed from: h9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6770e implements InterfaceC6769d {

    /* JADX INFO: renamed from: a */
    private final C6522q f26848a;

    /* JADX INFO: renamed from: b */
    private final C6521p f26849b;

    /* JADX INFO: renamed from: h9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26850a;

        static {
            int[] iArr = new int[C6521p.c.EnumC9603c.values().length];
            try {
                iArr[C6521p.c.EnumC9603c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C6521p.c.EnumC9603c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C6521p.c.EnumC9603c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26850a = iArr;
        }
    }

    public C6770e(C6522q strings, C6521p qualifiedNames) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(qualifiedNames, "qualifiedNames");
        this.f26848a = strings;
        this.f26849b = qualifiedNames;
    }

    /* JADX INFO: renamed from: c */
    private final C8212q m29645c(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i10 != -1) {
            C6521p.c cVarM28377w = this.f26849b.m28377w(i10);
            String strM28429w = this.f26848a.m28429w(cVarM28377w.m28398A());
            C6521p.c.EnumC9603c enumC9603cM28404y = cVarM28377w.m28404y();
            Intrinsics.m34619d(enumC9603cM28404y);
            int i11 = a.f26850a[enumC9603cM28404y.ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(strM28429w);
            } else if (i11 == 2) {
                linkedList.addFirst(strM28429w);
            } else {
                if (i11 != 3) {
                    throw new C8206k();
                }
                linkedList2.addFirst(strM28429w);
                z10 = true;
            }
            i10 = cVarM28377w.m28405z();
        }
        return new C8212q(linkedList, linkedList2, Boolean.valueOf(z10));
    }

    @Override // p410h9.InterfaceC6769d
    /* JADX INFO: renamed from: a */
    public String mo29643a(int i10) {
        C8212q c8212qM29645c = m29645c(i10);
        List list = (List) c8212qM29645c.m35243a();
        String strS0 = CollectionsKt.m34297s0((List) c8212qM29645c.m35244b(), ".", null, null, 0, null, null, 62, null);
        if (list.isEmpty()) {
            return strS0;
        }
        return CollectionsKt.m34297s0(list, "/", null, null, 0, null, null, 62, null) + '/' + strS0;
    }

    @Override // p410h9.InterfaceC6769d
    /* JADX INFO: renamed from: b */
    public boolean mo29644b(int i10) {
        return ((Boolean) m29645c(i10).m35246d()).booleanValue();
    }

    @Override // p410h9.InterfaceC6769d
    public String getString(int i10) {
        String strM28429w = this.f26848a.m28429w(i10);
        Intrinsics.checkNotNullExpressionValue(strM28429w, "getString(...)");
        return strM28429w;
    }
}
