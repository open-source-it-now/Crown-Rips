package p436j9;

import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p423i9.AbstractC6878a;

/* JADX INFO: renamed from: j9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7799e extends AbstractC7800f {

    /* JADX INFO: renamed from: h */
    private final AbstractC6878a.e f30159h;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7799e(AbstractC6878a.e types, String[] strings) {
        Set setY0;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(strings, "strings");
        List listM30078y = types.m30078y();
        if (listM30078y.isEmpty()) {
            setY0 = AbstractC7953V.m34364e();
        } else {
            Intrinsics.m34619d(listM30078y);
            setY0 = CollectionsKt.m34272Y0(listM30078y);
        }
        List listM30079z = types.m30079z();
        Intrinsics.checkNotNullExpressionValue(listM30079z, "getRecordList(...)");
        super(strings, setY0, AbstractC7801g.m33917a(listM30079z));
        this.f30159h = types;
    }
}
