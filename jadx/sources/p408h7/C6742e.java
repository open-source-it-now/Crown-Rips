package p408h7;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2677e;
import p345c7.C4083f;
import p421i7.C6850h;

/* JADX INFO: renamed from: h7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6742e {

    /* JADX INFO: renamed from: a */
    private final String f26717a;

    /* JADX INFO: renamed from: b */
    private final C6850h f26718b;

    /* JADX INFO: renamed from: c */
    private final Map f26719c;

    /* JADX INFO: renamed from: d */
    private final Map f26720d;

    /* JADX INFO: renamed from: e */
    private final Function2 f26721e;

    /* JADX INFO: renamed from: f */
    private final List f26722f;

    /* JADX INFO: renamed from: g */
    private final Function0 f26723g;

    /* JADX INFO: renamed from: h */
    private final Map f26724h;

    /* JADX INFO: renamed from: i */
    private final Map f26725i;

    /* JADX INFO: renamed from: j */
    private final C4083f f26726j;

    /* JADX INFO: renamed from: k */
    private final Map f26727k;

    /* JADX INFO: renamed from: l */
    private final Map f26728l;

    /* JADX INFO: renamed from: m */
    private final C2677e f26729m;

    public C6742e(String name, C6850h objectDefinition, Map viewManagerDefinitions, Map eventListeners, Function2 function2, List classData) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(objectDefinition, "objectDefinition");
        Intrinsics.checkNotNullParameter(viewManagerDefinitions, "viewManagerDefinitions");
        Intrinsics.checkNotNullParameter(eventListeners, "eventListeners");
        Intrinsics.checkNotNullParameter(classData, "classData");
        this.f26717a = name;
        this.f26718b = objectDefinition;
        this.f26719c = viewManagerDefinitions;
        this.f26720d = eventListeners;
        this.f26721e = function2;
        this.f26722f = classData;
        this.f26723g = objectDefinition.m29965f();
        this.f26724h = objectDefinition.m29967h();
        this.f26725i = objectDefinition.m29961b();
        this.f26726j = objectDefinition.m29963d();
        this.f26727k = objectDefinition.m29966g();
        this.f26728l = objectDefinition.m29962c();
        this.f26729m = objectDefinition.m29964e();
    }

    /* JADX INFO: renamed from: a */
    public final Map m29579a() {
        return this.f26725i;
    }

    /* JADX INFO: renamed from: b */
    public final List m29580b() {
        return this.f26722f;
    }

    /* JADX INFO: renamed from: c */
    public final Map m29581c() {
        return this.f26720d;
    }

    /* JADX INFO: renamed from: d */
    public final C4083f m29582d() {
        return this.f26726j;
    }

    /* JADX INFO: renamed from: e */
    public final String m29583e() {
        return this.f26717a;
    }

    /* JADX INFO: renamed from: f */
    public final C6850h m29584f() {
        return this.f26718b;
    }

    /* JADX INFO: renamed from: g */
    public final Function2 m29585g() {
        return this.f26721e;
    }

    /* JADX INFO: renamed from: h */
    public final Map m29586h() {
        return this.f26719c;
    }
}
