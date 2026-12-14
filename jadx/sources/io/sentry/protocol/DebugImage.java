package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class DebugImage implements InterfaceC6921B0 {
    public static final String JVM = "jvm";
    public static final String PROGUARD = "proguard";
    private String arch;
    private String codeFile;
    private String codeId;
    private String debugFile;
    private String debugId;
    private String imageAddr;
    private Long imageSize;
    private String type;
    private Map<String, Object> unknown;
    private String uuid;

    /* JADX INFO: renamed from: io.sentry.protocol.DebugImage$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C7540a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DebugImage mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            DebugImage debugImage = new DebugImage();
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "debug_file":
                        debugImage.debugFile = interfaceC7478j1.mo32309f0();
                        break;
                    case "image_addr":
                        debugImage.imageAddr = interfaceC7478j1.mo32309f0();
                        break;
                    case "image_size":
                        debugImage.imageSize = interfaceC7478j1.mo32305V();
                        break;
                    case "code_file":
                        debugImage.codeFile = interfaceC7478j1.mo32309f0();
                        break;
                    case "arch":
                        debugImage.arch = interfaceC7478j1.mo32309f0();
                        break;
                    case "type":
                        debugImage.type = interfaceC7478j1.mo32309f0();
                        break;
                    case "uuid":
                        debugImage.uuid = interfaceC7478j1.mo32309f0();
                        break;
                    case "debug_id":
                        debugImage.debugId = interfaceC7478j1.mo32309f0();
                        break;
                    case "code_id":
                        debugImage.codeId = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                        break;
                }
            }
            interfaceC7478j1.mo32314q();
            debugImage.setUnknown(map);
            return debugImage;
        }
    }

    public String getArch() {
        return this.arch;
    }

    public String getCodeFile() {
        return this.codeFile;
    }

    public String getCodeId() {
        return this.codeId;
    }

    public String getDebugFile() {
        return this.debugFile;
    }

    public String getDebugId() {
        return this.debugId;
    }

    public String getImageAddr() {
        return this.imageAddr;
    }

    public Long getImageSize() {
        return this.imageSize;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getUuid() {
        return this.uuid;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.uuid != null) {
            interfaceC7484k1.mo32397l("uuid").mo32388c(this.uuid);
        }
        if (this.type != null) {
            interfaceC7484k1.mo32397l("type").mo32388c(this.type);
        }
        if (this.debugId != null) {
            interfaceC7484k1.mo32397l("debug_id").mo32388c(this.debugId);
        }
        if (this.debugFile != null) {
            interfaceC7484k1.mo32397l("debug_file").mo32388c(this.debugFile);
        }
        if (this.codeId != null) {
            interfaceC7484k1.mo32397l("code_id").mo32388c(this.codeId);
        }
        if (this.codeFile != null) {
            interfaceC7484k1.mo32397l("code_file").mo32388c(this.codeFile);
        }
        if (this.imageAddr != null) {
            interfaceC7484k1.mo32397l("image_addr").mo32388c(this.imageAddr);
        }
        if (this.imageSize != null) {
            interfaceC7484k1.mo32397l("image_size").mo32393h(this.imageSize);
        }
        if (this.arch != null) {
            interfaceC7484k1.mo32397l("arch").mo32388c(this.arch);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.unknown.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public void setArch(String str) {
        this.arch = str;
    }

    public void setCodeFile(String str) {
        this.codeFile = str;
    }

    public void setCodeId(String str) {
        this.codeId = str;
    }

    public void setDebugFile(String str) {
        this.debugFile = str;
    }

    public void setDebugId(String str) {
        this.debugId = str;
    }

    public void setImageAddr(String str) {
        this.imageAddr = str;
    }

    public void setImageSize(Long l10) {
        this.imageSize = l10;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setImageSize(long j10) {
        this.imageSize = Long.valueOf(j10);
    }
}
