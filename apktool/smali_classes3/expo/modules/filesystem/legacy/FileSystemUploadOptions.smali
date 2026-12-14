.class public final Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk7/e;
.implements Lh8/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/filesystem/legacy/FileSystemUploadOptions$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0018\u0008\u0087\u0008\u0018\u00002\u00020\u00012\u00020\u0002:\u0001?Bc\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u0006\u0012\u0002\u0008\u00030\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u001e\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u0015Jv\u0010 \u001a\u00020\u00002\u0016\u0008\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\u0016\u0008\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010\"\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008\"\u0010\u001dJ\u0010\u0010$\u001a\u00020#H\u00d6\u0001\u00a2\u0006\u0004\u0008$\u0010%J\u001a\u0010)\u001a\u00020(2\u0008\u0010\'\u001a\u0004\u0018\u00010&H\u00d6\u0003\u00a2\u0006\u0004\u0008)\u0010*R.\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010+\u0012\u0004\u0008-\u0010.\u001a\u0004\u0008,\u0010\u0015R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010/\u0012\u0004\u00081\u0010.\u001a\u0004\u00080\u0010\u0017R \u0010\t\u001a\u00020\u00088\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u00102\u0012\u0004\u00084\u0010.\u001a\u0004\u00083\u0010\u0019R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000b\u00105\u0012\u0004\u00087\u0010.\u001a\u0004\u00086\u0010\u001bR\"\u0010\u000c\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000c\u00108\u0012\u0004\u0008:\u0010.\u001a\u0004\u00089\u0010\u001dR\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\r\u00108\u0012\u0004\u0008<\u0010.\u001a\u0004\u0008;\u0010\u001dR.\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010+\u0012\u0004\u0008>\u0010.\u001a\u0004\u0008=\u0010\u0015\u00a8\u0006@"
    }
    d2 = {
        "Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;",
        "Lk7/e;",
        "Lh8/l;",
        "",
        "",
        "headers",
        "Lexpo/modules/filesystem/legacy/HttpMethod;",
        "httpMethod",
        "Lexpo/modules/filesystem/legacy/SessionType;",
        "sessionType",
        "Lexpo/modules/filesystem/legacy/FileSystemUploadType;",
        "uploadType",
        "fieldName",
        "mimeType",
        "parameters",
        "<init>",
        "(Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V",
        "Lh8/k;",
        "getIntrospectionData",
        "()Lh8/k;",
        "component1",
        "()Ljava/util/Map;",
        "component2",
        "()Lexpo/modules/filesystem/legacy/HttpMethod;",
        "component3",
        "()Lexpo/modules/filesystem/legacy/SessionType;",
        "component4",
        "()Lexpo/modules/filesystem/legacy/FileSystemUploadType;",
        "component5",
        "()Ljava/lang/String;",
        "component6",
        "component7",
        "copy",
        "(Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;",
        "toString",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/util/Map;",
        "getHeaders",
        "getHeaders$annotations",
        "()V",
        "Lexpo/modules/filesystem/legacy/HttpMethod;",
        "getHttpMethod",
        "getHttpMethod$annotations",
        "Lexpo/modules/filesystem/legacy/SessionType;",
        "getSessionType",
        "getSessionType$annotations",
        "Lexpo/modules/filesystem/legacy/FileSystemUploadType;",
        "getUploadType",
        "getUploadType$annotations",
        "Ljava/lang/String;",
        "getFieldName",
        "getFieldName$annotations",
        "getMimeType",
        "getMimeType$annotations",
        "getParameters",
        "getParameters$annotations",
        "a",
        "expo-file-system_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public fieldName:Ljava/lang/String;

.field public headers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

.field public mimeType:Ljava/lang/String;

.field public parameters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public sessionType:Lexpo/modules/filesystem/legacy/SessionType;

.field public uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lexpo/modules/filesystem/legacy/HttpMethod;",
            "Lexpo/modules/filesystem/legacy/SessionType;",
            "Lexpo/modules/filesystem/legacy/FileSystemUploadType;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "httpMethod"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionType"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "uploadType"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->headers:Ljava/util/Map;

    .line 3
    iput-object p2, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

    .line 4
    iput-object p3, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->sessionType:Lexpo/modules/filesystem/legacy/SessionType;

    .line 5
    iput-object p4, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;

    .line 6
    iput-object p5, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->fieldName:Ljava/lang/String;

    .line 7
    iput-object p6, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->mimeType:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->parameters:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 8

    and-int/lit8 v0, p8, 0x2

    if-eqz v0, :cond_0

    .line 9
    sget-object p2, Lexpo/modules/filesystem/legacy/HttpMethod;->POST:Lexpo/modules/filesystem/legacy/HttpMethod;

    :cond_0
    move-object v2, p2

    and-int/lit8 p2, p8, 0x4

    if-eqz p2, :cond_1

    .line 10
    sget-object p3, Lexpo/modules/filesystem/legacy/SessionType;->BACKGROUND:Lexpo/modules/filesystem/legacy/SessionType;

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    move-object v7, p7

    .line 11
    invoke-direct/range {v0 .. v7}, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;-><init>(Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public static synthetic copy$default(Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ILjava/lang/Object;)Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;
    .locals 0

    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 2
    .line 3
    if-eqz p9, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->headers:Ljava/util/Map;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 8
    .line 9
    if-eqz p9, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 14
    .line 15
    if-eqz p9, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->sessionType:Lexpo/modules/filesystem/legacy/SessionType;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 20
    .line 21
    if-eqz p9, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 26
    .line 27
    if-eqz p9, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->fieldName:Ljava/lang/String;

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 32
    .line 33
    if-eqz p9, :cond_5

    .line 34
    .line 35
    iget-object p6, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->mimeType:Ljava/lang/String;

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 38
    .line 39
    if-eqz p8, :cond_6

    .line 40
    .line 41
    iget-object p7, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->parameters:Ljava/util/Map;

    .line 42
    .line 43
    :cond_6
    move-object p8, p6

    .line 44
    move-object p9, p7

    .line 45
    move-object p6, p4

    .line 46
    move-object p7, p5

    .line 47
    move-object p4, p2

    .line 48
    move-object p5, p3

    .line 49
    move-object p2, p0

    .line 50
    move-object p3, p1

    .line 51
    invoke-virtual/range {p2 .. p9}, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->copy(Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public static synthetic getFieldName$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getHeaders$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getHttpMethod$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getMimeType$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getParameters$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getSessionType$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getUploadType$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final component1()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->headers:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Lexpo/modules/filesystem/legacy/HttpMethod;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Lexpo/modules/filesystem/legacy/SessionType;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->sessionType:Lexpo/modules/filesystem/legacy/SessionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Lexpo/modules/filesystem/legacy/FileSystemUploadType;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->fieldName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->mimeType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->parameters:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lexpo/modules/filesystem/legacy/HttpMethod;",
            "Lexpo/modules/filesystem/legacy/SessionType;",
            "Lexpo/modules/filesystem/legacy/FileSystemUploadType;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;"
        }
    .end annotation

    .line 1
    const-string p0, "httpMethod"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "sessionType"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "uploadType"

    .line 12
    .line 13
    invoke-static {p4, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;

    .line 17
    .line 18
    move-object v1, p1

    .line 19
    move-object v2, p2

    .line 20
    move-object v3, p3

    .line 21
    move-object v4, p4

    .line 22
    move-object v5, p5

    .line 23
    move-object v6, p6

    .line 24
    move-object v7, p7

    .line 25
    invoke-direct/range {v0 .. v7}, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;-><init>(Ljava/util/Map;Lexpo/modules/filesystem/legacy/HttpMethod;Lexpo/modules/filesystem/legacy/SessionType;Lexpo/modules/filesystem/legacy/FileSystemUploadType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;

    .line 12
    .line 13
    iget-object v1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->headers:Ljava/util/Map;

    .line 14
    .line 15
    iget-object v3, p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->headers:Ljava/util/Map;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

    .line 25
    .line 26
    iget-object v3, p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->sessionType:Lexpo/modules/filesystem/legacy/SessionType;

    .line 32
    .line 33
    iget-object v3, p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->sessionType:Lexpo/modules/filesystem/legacy/SessionType;

    .line 34
    .line 35
    if-eq v1, v3, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget-object v1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;

    .line 39
    .line 40
    iget-object v3, p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;

    .line 41
    .line 42
    if-eq v1, v3, :cond_5

    .line 43
    .line 44
    return v2

    .line 45
    :cond_5
    iget-object v1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->fieldName:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v3, p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->fieldName:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget-object v1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->mimeType:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v3, p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->mimeType:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_7

    .line 65
    .line 66
    return v2

    .line 67
    :cond_7
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->parameters:Ljava/util/Map;

    .line 68
    .line 69
    iget-object p1, p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->parameters:Ljava/util/Map;

    .line 70
    .line 71
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-nez p0, :cond_8

    .line 76
    .line 77
    return v2

    .line 78
    :cond_8
    return v0
.end method

.method public final getFieldName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->fieldName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHeaders()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->headers:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHttpMethod()Lexpo/modules/filesystem/legacy/HttpMethod;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIntrospectionData()Lh8/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh8/k;"
        }
    .end annotation

    .line 1
    sget-object p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions$a;->b:Lh8/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMimeType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->mimeType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParameters()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->parameters:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSessionType()Lexpo/modules/filesystem/legacy/SessionType;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->sessionType:Lexpo/modules/filesystem/legacy/SessionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUploadType()Lexpo/modules/filesystem/legacy/FileSystemUploadType;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->headers:Ljava/util/Map;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    add-int/2addr v0, v2

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 22
    .line 23
    iget-object v2, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->sessionType:Lexpo/modules/filesystem/legacy/SessionType;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    add-int/2addr v0, v2

    .line 30
    mul-int/lit8 v0, v0, 0x1f

    .line 31
    .line 32
    iget-object v2, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    add-int/2addr v0, v2

    .line 39
    mul-int/lit8 v0, v0, 0x1f

    .line 40
    .line 41
    iget-object v2, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->fieldName:Ljava/lang/String;

    .line 42
    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    move v2, v1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    :goto_1
    add-int/2addr v0, v2

    .line 52
    mul-int/lit8 v0, v0, 0x1f

    .line 53
    .line 54
    iget-object v2, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->mimeType:Ljava/lang/String;

    .line 55
    .line 56
    if-nez v2, :cond_2

    .line 57
    .line 58
    move v2, v1

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    :goto_2
    add-int/2addr v0, v2

    .line 65
    mul-int/lit8 v0, v0, 0x1f

    .line 66
    .line 67
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->parameters:Ljava/util/Map;

    .line 68
    .line 69
    if-nez p0, :cond_3

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    :goto_3
    add-int/2addr v0, v1

    .line 77
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->headers:Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->httpMethod:Lexpo/modules/filesystem/legacy/HttpMethod;

    .line 4
    .line 5
    iget-object v2, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->sessionType:Lexpo/modules/filesystem/legacy/SessionType;

    .line 6
    .line 7
    iget-object v3, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->uploadType:Lexpo/modules/filesystem/legacy/FileSystemUploadType;

    .line 8
    .line 9
    iget-object v4, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->fieldName:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->mimeType:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;->parameters:Ljava/util/Map;

    .line 14
    .line 15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v7, "FileSystemUploadOptions(headers="

    .line 21
    .line 22
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v0, ", httpMethod="

    .line 29
    .line 30
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, ", sessionType="

    .line 37
    .line 38
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, ", uploadType="

    .line 45
    .line 46
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v0, ", fieldName="

    .line 53
    .line 54
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v0, ", mimeType="

    .line 61
    .line 62
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v0, ", parameters="

    .line 69
    .line 70
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p0, ")"

    .line 77
    .line 78
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0
.end method
