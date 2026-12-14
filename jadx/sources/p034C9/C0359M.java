package p034C9;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: C9.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0359M extends AbstractC0344E0 {

    /* JADX INFO: renamed from: c */
    private final InterfaceC1410m0[] f1333c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0338B0[] f1334d;

    /* JADX INFO: renamed from: e */
    private final boolean f1335e;

    public /* synthetic */ C0359M(InterfaceC1410m0[] interfaceC1410m0Arr, InterfaceC0338B0[] interfaceC0338B0Arr, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1410m0Arr, interfaceC0338B0Arr, (i10 & 4) != 0 ? false : z10);
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: b */
    public boolean mo1274b() {
        return this.f1335e;
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: e */
    public InterfaceC0338B0 mo1276e(AbstractC0367S key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1399h interfaceC1399hMo267q = key.mo1242L0().mo267q();
        InterfaceC1410m0 interfaceC1410m0 = interfaceC1399hMo267q instanceof InterfaceC1410m0 ? (InterfaceC1410m0) interfaceC1399hMo267q : null;
        if (interfaceC1410m0 == null) {
            return null;
        }
        int index = interfaceC1410m0.getIndex();
        InterfaceC1410m0[] interfaceC1410m0Arr = this.f1333c;
        if (index >= interfaceC1410m0Arr.length || !Intrinsics.m34617b(interfaceC1410m0Arr[index].mo240k(), interfaceC1410m0.mo240k())) {
            return null;
        }
        return this.f1334d[index];
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: f */
    public boolean mo1277f() {
        return this.f1334d.length == 0;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC0338B0[] m1377i() {
        return this.f1334d;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC1410m0[] m1378j() {
        return this.f1333c;
    }

    public C0359M(InterfaceC1410m0[] parameters, InterfaceC0338B0[] arguments, boolean z10) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f1333c = parameters;
        this.f1334d = arguments;
        this.f1335e = z10;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0359M(List parameters, List argumentsList) {
        this((InterfaceC1410m0[]) parameters.toArray(new InterfaceC1410m0[0]), (InterfaceC0338B0[]) argumentsList.toArray(new InterfaceC0338B0[0]), false, 4, null);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(argumentsList, "argumentsList");
    }
}
