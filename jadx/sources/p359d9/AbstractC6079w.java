package p359d9;

import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4019g;
import p410h9.C6768c;
import p449k9.C7918b;

/* JADX INFO: renamed from: d9.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6079w {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC6080x m25803a(InterfaceC6078v interfaceC6078v, InterfaceC4019g javaClass, C6768c metadataVersion) {
        Intrinsics.checkNotNullParameter(interfaceC6078v, "<this>");
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        InterfaceC6078v.a aVarMo8088b = interfaceC6078v.mo8088b(javaClass, metadataVersion);
        if (aVarMo8088b != null) {
            return aVarMo8088b.m25801a();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC6080x m25804b(InterfaceC6078v interfaceC6078v, C7918b classId, C6768c metadataVersion) {
        Intrinsics.checkNotNullParameter(interfaceC6078v, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        InterfaceC6078v.a aVarMo8087a = interfaceC6078v.mo8087a(classId, metadataVersion);
        if (aVarMo8087a != null) {
            return aVarMo8087a.m25801a();
        }
        return null;
    }
}
