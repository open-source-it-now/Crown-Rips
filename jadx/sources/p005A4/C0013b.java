package p005A4;

import com.appsflyer.AdRevenueScheme;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: renamed from: A4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0013b implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f65a = new C0013b();

    /* JADX INFO: renamed from: A4.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final a f66a = new a();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f67b = FieldDescriptor.m24247of("sdkVersion");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f68c = FieldDescriptor.m24247of("model");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f69d = FieldDescriptor.m24247of("hardware");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f70e = FieldDescriptor.m24247of("device");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f71f = FieldDescriptor.m24247of("product");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f72g = FieldDescriptor.m24247of("osBuild");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f73h = FieldDescriptor.m24247of("manufacturer");

        /* JADX INFO: renamed from: i */
        private static final FieldDescriptor f74i = FieldDescriptor.m24247of("fingerprint");

        /* JADX INFO: renamed from: j */
        private static final FieldDescriptor f75j = FieldDescriptor.m24247of("locale");

        /* JADX INFO: renamed from: k */
        private static final FieldDescriptor f76k = FieldDescriptor.m24247of(AdRevenueScheme.COUNTRY);

        /* JADX INFO: renamed from: l */
        private static final FieldDescriptor f77l = FieldDescriptor.m24247of("mccMnc");

        /* JADX INFO: renamed from: m */
        private static final FieldDescriptor f78m = FieldDescriptor.m24247of("applicationBuild");

        private a() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC0012a abstractC0012a, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f67b, abstractC0012a.mo34m());
            objectEncoderContext.add(f68c, abstractC0012a.mo31j());
            objectEncoderContext.add(f69d, abstractC0012a.mo27f());
            objectEncoderContext.add(f70e, abstractC0012a.mo25d());
            objectEncoderContext.add(f71f, abstractC0012a.mo33l());
            objectEncoderContext.add(f72g, abstractC0012a.mo32k());
            objectEncoderContext.add(f73h, abstractC0012a.mo29h());
            objectEncoderContext.add(f74i, abstractC0012a.mo26e());
            objectEncoderContext.add(f75j, abstractC0012a.mo28g());
            objectEncoderContext.add(f76k, abstractC0012a.mo24c());
            objectEncoderContext.add(f77l, abstractC0012a.mo30i());
            objectEncoderContext.add(f78m, abstractC0012a.mo23b());
        }
    }

    /* JADX INFO: renamed from: A4.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final b f79a = new b();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f80b = FieldDescriptor.m24247of("logRequest");

        private b() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC0021j abstractC0021j, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f80b, abstractC0021j.mo54c());
        }
    }

    /* JADX INFO: renamed from: A4.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final c f81a = new c();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f82b = FieldDescriptor.m24247of("clientType");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f83c = FieldDescriptor.m24247of("androidClientInfo");

        private c() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC0022k abstractC0022k, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f82b, abstractC0022k.mo56c());
            objectEncoderContext.add(f83c, abstractC0022k.mo55b());
        }
    }

    /* JADX INFO: renamed from: A4.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final d f84a = new d();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f85b = FieldDescriptor.m24247of("eventTimeMs");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f86c = FieldDescriptor.m24247of("eventCode");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f87d = FieldDescriptor.m24247of("eventUptimeMs");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f88e = FieldDescriptor.m24247of("sourceExtension");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89f = FieldDescriptor.m24247of("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f90g = FieldDescriptor.m24247of("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f91h = FieldDescriptor.m24247of("networkConnectionInfo");

        private d() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC0023l abstractC0023l, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f85b, abstractC0023l.mo61c());
            objectEncoderContext.add(f86c, abstractC0023l.mo60b());
            objectEncoderContext.add(f87d, abstractC0023l.mo62d());
            objectEncoderContext.add(f88e, abstractC0023l.mo64f());
            objectEncoderContext.add(f89f, abstractC0023l.mo65g());
            objectEncoderContext.add(f90g, abstractC0023l.mo66h());
            objectEncoderContext.add(f91h, abstractC0023l.mo63e());
        }
    }

    /* JADX INFO: renamed from: A4.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final e f92a = new e();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f93b = FieldDescriptor.m24247of("requestTimeMs");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f94c = FieldDescriptor.m24247of("requestUptimeMs");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f95d = FieldDescriptor.m24247of("clientInfo");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f96e = FieldDescriptor.m24247of("logSource");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f97f = FieldDescriptor.m24247of("logSourceName");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f98g = FieldDescriptor.m24247of("logEvent");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f99h = FieldDescriptor.m24247of("qosTier");

        private e() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC0024m abstractC0024m, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f93b, abstractC0024m.mo80g());
            objectEncoderContext.add(f94c, abstractC0024m.mo81h());
            objectEncoderContext.add(f95d, abstractC0024m.mo75b());
            objectEncoderContext.add(f96e, abstractC0024m.mo77d());
            objectEncoderContext.add(f97f, abstractC0024m.mo78e());
            objectEncoderContext.add(f98g, abstractC0024m.mo76c());
            objectEncoderContext.add(f99h, abstractC0024m.mo79f());
        }
    }

    /* JADX INFO: renamed from: A4.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class f implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final f f100a = new f();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f101b = FieldDescriptor.m24247of("networkType");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f102c = FieldDescriptor.m24247of("mobileSubtype");

        private f() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC0026o abstractC0026o, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f101b, abstractC0026o.mo92c());
            objectEncoderContext.add(f102c, abstractC0026o.mo91b());
        }
    }

    private C0013b() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        b bVar = b.f79a;
        encoderConfig.registerEncoder(AbstractC0021j.class, bVar);
        encoderConfig.registerEncoder(C0015d.class, bVar);
        e eVar = e.f92a;
        encoderConfig.registerEncoder(AbstractC0024m.class, eVar);
        encoderConfig.registerEncoder(C0018g.class, eVar);
        c cVar = c.f81a;
        encoderConfig.registerEncoder(AbstractC0022k.class, cVar);
        encoderConfig.registerEncoder(C0016e.class, cVar);
        a aVar = a.f66a;
        encoderConfig.registerEncoder(AbstractC0012a.class, aVar);
        encoderConfig.registerEncoder(C0014c.class, aVar);
        d dVar = d.f84a;
        encoderConfig.registerEncoder(AbstractC0023l.class, dVar);
        encoderConfig.registerEncoder(C0017f.class, dVar);
        f fVar = f.f100a;
        encoderConfig.registerEncoder(AbstractC0026o.class, fVar);
        encoderConfig.registerEncoder(C0020i.class, fVar);
    }
}
