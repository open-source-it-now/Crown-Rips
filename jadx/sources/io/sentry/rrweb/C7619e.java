package io.sentry.rrweb;

import com.google.firebase.messaging.Constants;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.rrweb.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7619e extends AbstractC7618d implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: d */
    private b f29694d;

    /* JADX INFO: renamed from: e */
    private int f29695e;

    /* JADX INFO: renamed from: f */
    private float f29696f;

    /* JADX INFO: renamed from: i */
    private float f29697i;

    /* JADX INFO: renamed from: n */
    private int f29698n;

    /* JADX INFO: renamed from: o */
    private int f29699o;

    /* JADX INFO: renamed from: p */
    private Map f29700p;

    /* JADX INFO: renamed from: q */
    private Map f29701q;

    /* JADX INFO: renamed from: io.sentry.rrweb.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private void m33163c(C7619e c7619e, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            AbstractC7618d.a aVar = new AbstractC7618d.a();
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "x":
                        c7619e.f29696f = interfaceC7478j1.nextFloat();
                        break;
                    case "y":
                        c7619e.f29697i = interfaceC7478j1.nextFloat();
                        break;
                    case "id":
                        c7619e.f29695e = interfaceC7478j1.nextInt();
                        break;
                    case "type":
                        c7619e.f29694d = (b) interfaceC7478j1.mo32308d1(iLogger, new b.a());
                        break;
                    case "pointerType":
                        c7619e.f29698n = interfaceC7478j1.nextInt();
                        break;
                    case "pointerId":
                        c7619e.f29699o = interfaceC7478j1.nextInt();
                        break;
                    default:
                        if (!aVar.m33146a(c7619e, strMo32320z0, interfaceC7478j1, iLogger)) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            c7619e.m33156p(map);
            interfaceC7478j1.mo32314q();
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7619e mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7619e c7619e = new C7619e();
            AbstractC7616b.a aVar = new AbstractC7616b.a();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                    m33163c(c7619e, interfaceC7478j1, iLogger);
                } else if (!aVar.m33141a(c7619e, strMo32320z0, interfaceC7478j1, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            c7619e.m33160t(map);
            interfaceC7478j1.mo32314q();
            return c7619e;
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b implements InterfaceC6921B0 {
        MouseUp,
        MouseDown,
        Click,
        ContextMenu,
        DblClick,
        Focus,
        Blur,
        TouchStart,
        TouchMove_Departed,
        TouchEnd,
        TouchCancel;

        /* JADX INFO: renamed from: io.sentry.rrweb.e$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements InterfaceC7583r0 {
            @Override // io.sentry.InterfaceC7583r0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
                return b.values()[interfaceC7478j1.nextInt()];
            }
        }

        @Override // io.sentry.InterfaceC6921B0
        public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
            interfaceC7484k1.mo32386a(ordinal());
        }
    }

    public C7619e() {
        super(AbstractC7618d.b.MouseInteraction);
        this.f29698n = 2;
    }

    /* JADX INFO: renamed from: o */
    private void m33155o(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7618d.c().m33148a(this, interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l("type").mo32394i(iLogger, this.f29694d);
        interfaceC7484k1.mo32397l("id").mo32386a(this.f29695e);
        interfaceC7484k1.mo32397l("x").mo32387b(this.f29696f);
        interfaceC7484k1.mo32397l("y").mo32387b(this.f29697i);
        interfaceC7484k1.mo32397l("pointerType").mo32386a(this.f29698n);
        interfaceC7484k1.mo32397l("pointerId").mo32386a(this.f29699o);
        Map map = this.f29701q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29701q.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: p */
    public void m33156p(Map map) {
        this.f29701q = map;
    }

    /* JADX INFO: renamed from: q */
    public void m33157q(int i10) {
        this.f29695e = i10;
    }

    /* JADX INFO: renamed from: r */
    public void m33158r(b bVar) {
        this.f29694d = bVar;
    }

    /* JADX INFO: renamed from: s */
    public void m33159s(int i10) {
        this.f29699o = i10;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7616b.b().m33142a(this, interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        m33155o(interfaceC7484k1, iLogger);
        Map map = this.f29700p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29700p.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void m33160t(Map map) {
        this.f29700p = map;
    }

    /* JADX INFO: renamed from: u */
    public void m33161u(float f10) {
        this.f29696f = f10;
    }

    /* JADX INFO: renamed from: v */
    public void m33162v(float f10) {
        this.f29697i = f10;
    }
}
