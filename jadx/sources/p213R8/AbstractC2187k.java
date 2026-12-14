package p213R8;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: R8.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2187k {
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static final C2183g m8293a(Annotation[] annotationArr, C7919c fqName) {
        Intrinsics.checkNotNullParameter(annotationArr, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (Intrinsics.m34617b(AbstractC2182f.m8276e(AbstractC9303a.m39842b(AbstractC9303a.m39841a(annotation))).m34135a(), fqName)) {
                if (annotation != null) {
                    return new C2183g(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new C2183g(annotation);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List m8294b(Annotation[] annotationArr) {
        Intrinsics.checkNotNullParameter(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C2183g(annotation));
        }
        return arrayList;
    }
}
