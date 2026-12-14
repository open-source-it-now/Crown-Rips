package p213R8;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4015c;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2185i extends AbstractC2184h implements InterfaceC4015c {

    /* JADX INFO: renamed from: c */
    private final Annotation f7375c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2185i(C7922f c7922f, Annotation annotation) {
        super(c7922f, null);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f7375c = annotation;
    }

    @Override // p336b9.InterfaceC4015c
    /* JADX INFO: renamed from: a */
    public InterfaceC4013a mo8292a() {
        return new C2183g(this.f7375c);
    }
}
