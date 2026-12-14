package p017B4;

import android.support.v4.media.session.AbstractC3267b;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import p053E4.C0518a;
import p053E4.C0519b;
import p053E4.C0520c;
import p053E4.C0521d;
import p053E4.C0522e;
import p053E4.C0523f;

/* JADX INFO: renamed from: B4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0151a implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f541a = new C0151a();

    /* JADX INFO: renamed from: B4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final a f542a = new a();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f543b = FieldDescriptor.builder("window").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f544c = FieldDescriptor.builder("logSourceMetrics").withProperty(AtProtobuf.builder().tag(2).build()).build();

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f545d = FieldDescriptor.builder("globalMetrics").withProperty(AtProtobuf.builder().tag(3).build()).build();

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f546e = FieldDescriptor.builder("appNamespace").withProperty(AtProtobuf.builder().tag(4).build()).build();

        private a() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C0518a c0518a, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f543b, c0518a.m2079d());
            objectEncoderContext.add(f544c, c0518a.m2078c());
            objectEncoderContext.add(f545d, c0518a.m2077b());
            objectEncoderContext.add(f546e, c0518a.m2076a());
        }
    }

    /* JADX INFO: renamed from: B4.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final b f547a = new b();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f548b = FieldDescriptor.builder("storageMetrics").withProperty(AtProtobuf.builder().tag(1).build()).build();

        private b() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C0519b c0519b, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f548b, c0519b.m2087a());
        }
    }

    /* JADX INFO: renamed from: B4.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final c f549a = new c();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f550b = FieldDescriptor.builder("eventsDroppedCount").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f551c = FieldDescriptor.builder("reason").withProperty(AtProtobuf.builder().tag(3).build()).build();

        private c() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C0520c c0520c, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f550b, c0520c.m2091a());
            objectEncoderContext.add(f551c, c0520c.m2092b());
        }
    }

    /* JADX INFO: renamed from: B4.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final d f552a = new d();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f553b = FieldDescriptor.builder("logSource").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f554c = FieldDescriptor.builder("logEventDropped").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private d() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C0521d c0521d, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f553b, c0521d.m2098b());
            objectEncoderContext.add(f554c, c0521d.m2097a());
        }
    }

    /* JADX INFO: renamed from: B4.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final e f555a = new e();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f556b = FieldDescriptor.m24247of("clientMetrics");

        private e() {
        }

        /* JADX INFO: renamed from: a */
        public void m622a(AbstractC0162l abstractC0162l, ObjectEncoderContext objectEncoderContext) {
            throw null;
        }

        @Override // com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
            AbstractC3267b.m12643a(obj);
            m622a(null, objectEncoderContext);
        }
    }

    /* JADX INFO: renamed from: B4.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class f implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final f f557a = new f();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f558b = FieldDescriptor.builder("currentCacheSizeBytes").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f559c = FieldDescriptor.builder("maxCacheSizeBytes").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private f() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C0522e c0522e, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f558b, c0522e.m2103a());
            objectEncoderContext.add(f559c, c0522e.m2104b());
        }
    }

    /* JADX INFO: renamed from: B4.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class g implements ObjectEncoder {

        /* JADX INFO: renamed from: a */
        static final g f560a = new g();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f561b = FieldDescriptor.builder("startMs").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f562c = FieldDescriptor.builder("endMs").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private g() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C0523f c0523f, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f561b, c0523f.m2110b());
            objectEncoderContext.add(f562c, c0523f.m2109a());
        }
    }

    private C0151a() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(AbstractC0162l.class, e.f555a);
        encoderConfig.registerEncoder(C0518a.class, a.f542a);
        encoderConfig.registerEncoder(C0523f.class, g.f560a);
        encoderConfig.registerEncoder(C0521d.class, d.f552a);
        encoderConfig.registerEncoder(C0520c.class, c.f549a);
        encoderConfig.registerEncoder(C0519b.class, b.f547a);
        encoderConfig.registerEncoder(C0522e.class, f.f557a);
    }
}
