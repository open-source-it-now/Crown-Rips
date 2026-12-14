.class public final enum Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "DeepLinkResolution"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

.field public static final enum LINK_EXPIRED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

.field public static final enum LINK_LIMIT_EXCEEDED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

.field public static final enum LINK_MATCHED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

.field public static final enum LINK_NOT_FOUND:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

.field public static final enum LOOKUP_FAILED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;


# direct methods
.method private static synthetic $values()[Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;
    .locals 5

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LOOKUP_FAILED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_NOT_FOUND:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 4
    .line 5
    sget-object v2, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_EXPIRED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 6
    .line 7
    sget-object v3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_LIMIT_EXCEEDED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 8
    .line 9
    sget-object v4, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_MATCHED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 2
    .line 3
    const-string v1, "LOOKUP_FAILED"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LOOKUP_FAILED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 10
    .line 11
    new-instance v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 12
    .line 13
    const-string v1, "LINK_NOT_FOUND"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_NOT_FOUND:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 20
    .line 21
    new-instance v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 22
    .line 23
    const-string v1, "LINK_EXPIRED"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_EXPIRED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 30
    .line 31
    new-instance v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 32
    .line 33
    const-string v1, "LINK_LIMIT_EXCEEDED"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_LIMIT_EXCEEDED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 40
    .line 41
    new-instance v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 42
    .line 43
    const-string v1, "LINK_MATCHED"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_MATCHED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 50
    .line 51
    invoke-static {}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->$values()[Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->$VALUES:[Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 56
    .line 57
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;
    .locals 1

    .line 1
    const-class v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->$VALUES:[Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 8
    .line 9
    return-object v0
.end method
