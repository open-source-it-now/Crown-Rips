.class final enum Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/OverlayMessagingManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "InterceptorOutcome"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

.field public static final enum DEFER:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

.field public static final enum DISCARD:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

.field public static final enum SHOW:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

.field public static final enum TIMEOUT:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;


# direct methods
.method private static synthetic $values()[Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;
    .locals 4

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->SHOW:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->DISCARD:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 4
    .line 5
    sget-object v2, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->DEFER:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 6
    .line 7
    sget-object v3, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->TIMEOUT:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 2
    .line 3
    const-string v1, "SHOW"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->SHOW:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 10
    .line 11
    new-instance v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 12
    .line 13
    const-string v1, "DISCARD"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->DISCARD:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 20
    .line 21
    new-instance v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 22
    .line 23
    const-string v1, "DEFER"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->DEFER:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 30
    .line 31
    new-instance v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 32
    .line 33
    const-string v1, "TIMEOUT"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->TIMEOUT:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 40
    .line 41
    invoke-static {}, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->$values()[Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->$VALUES:[Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 46
    .line 47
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

.method public static valueOf(Ljava/lang/String;)Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;
    .locals 1

    .line 1
    const-class v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->$VALUES:[Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method toEventValue()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$3;->$SwitchMap$com$optimove$android$optimobile$OverlayMessagingManager$InterceptorOutcome:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_3

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    const-string p0, "timeout"

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "Unhandled outcome: "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    const-string p0, "defer"

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_2
    const-string p0, "discard"

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_3
    const-string p0, "show"

    .line 54
    .line 55
    return-object p0
.end method
