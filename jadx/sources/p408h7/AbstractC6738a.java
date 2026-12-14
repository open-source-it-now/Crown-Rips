package p408h7;

import expo.modules.kotlin.types.AbstractC6299c;
import expo.modules.kotlin.views.C6321t;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p421i7.AbstractC6848f;
import p523q7.InterfaceC8764W;

/* JADX INFO: renamed from: h7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6738a extends AbstractC6848f {

    /* JADX INFO: renamed from: k */
    private final AbstractC6740c f26707k;

    /* JADX INFO: renamed from: l */
    private String f26708l;

    /* JADX INFO: renamed from: m */
    private Map f26709m;

    /* JADX INFO: renamed from: n */
    private final Map f26710n;

    /* JADX INFO: renamed from: o */
    private Function2 f26711o;

    /* JADX INFO: renamed from: p */
    private List f26712p;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractC6738a(AbstractC6740c abstractC6740c, InterfaceC8764W interfaceC8764W, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        InterfaceC8764W interfaceC8764WM29573d;
        abstractC6740c = (i10 & 1) != 0 ? null : abstractC6740c;
        this(abstractC6740c, (i10 & 2) != 0 ? (abstractC6740c == null || (interfaceC8764WM29573d = abstractC6740c.m29573d()) == null) ? null : AbstractC6299c.m26967b(interfaceC8764WM29573d) : interfaceC8764W);
    }

    /* JADX INFO: renamed from: r */
    public final void m29562r(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f26708l = name;
    }

    /* JADX INFO: renamed from: s */
    public final void m29563s(Function2 body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f26711o = body;
    }

    /* JADX INFO: renamed from: t */
    public final C6742e m29564t() {
        String simpleName = this.f26708l;
        if (simpleName == null) {
            AbstractC6740c abstractC6740c = this.f26707k;
            simpleName = abstractC6740c != null ? abstractC6740c.getClass().getSimpleName() : null;
        }
        String str = simpleName;
        if (str != null) {
            return new C6742e(str, m29949j(), this.f26709m, this.f26710n, this.f26711o, this.f26712p);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: u */
    public final List m29565u() {
        return this.f26712p;
    }

    /* JADX INFO: renamed from: v */
    public final Map m29566v() {
        return this.f26710n;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC6740c m29567w() {
        return this.f26707k;
    }

    /* JADX INFO: renamed from: x */
    public final void m29568x(C6321t definition) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        if (!this.f26709m.containsKey(definition.m27008d())) {
            this.f26709m.put(definition.m27008d(), definition);
            if (this.f26709m.containsKey("DEFAULT_MODULE_VIEW")) {
                return;
            }
            this.f26709m.put("DEFAULT_MODULE_VIEW", definition);
            return;
        }
        throw new IllegalArgumentException(("The module definition defines more than one view with name " + definition.m27008d() + ".").toString());
    }

    public AbstractC6738a(AbstractC6740c abstractC6740c, InterfaceC8764W interfaceC8764W) {
        super(interfaceC8764W);
        this.f26707k = abstractC6740c;
        this.f26709m = new LinkedHashMap();
        this.f26710n = new LinkedHashMap();
        this.f26712p = new ArrayList();
    }
}
