.class public final enum Lcom/optimove/android/optimobile/PushTokenType;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/optimove/android/optimobile/PushTokenType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/optimove/android/optimobile/PushTokenType;

.field public static final enum FCM:Lcom/optimove/android/optimobile/PushTokenType;

.field public static final enum HCM:Lcom/optimove/android/optimobile/PushTokenType;


# instance fields
.field private final type:I


# direct methods
.method private static synthetic $values()[Lcom/optimove/android/optimobile/PushTokenType;
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/PushTokenType;->FCM:Lcom/optimove/android/optimobile/PushTokenType;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/PushTokenType;->HCM:Lcom/optimove/android/optimobile/PushTokenType;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/optimove/android/optimobile/PushTokenType;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/PushTokenType;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    const-string v3, "FCM"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, Lcom/optimove/android/optimobile/PushTokenType;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/optimove/android/optimobile/PushTokenType;->FCM:Lcom/optimove/android/optimobile/PushTokenType;

    .line 11
    .line 12
    new-instance v0, Lcom/optimove/android/optimobile/PushTokenType;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x5

    .line 16
    const-string v3, "HCM"

    .line 17
    .line 18
    invoke-direct {v0, v3, v1, v2}, Lcom/optimove/android/optimobile/PushTokenType;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/optimove/android/optimobile/PushTokenType;->HCM:Lcom/optimove/android/optimobile/PushTokenType;

    .line 22
    .line 23
    invoke-static {}, Lcom/optimove/android/optimobile/PushTokenType;->$values()[Lcom/optimove/android/optimobile/PushTokenType;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/optimove/android/optimobile/PushTokenType;->$VALUES:[Lcom/optimove/android/optimobile/PushTokenType;

    .line 28
    .line 29
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/optimove/android/optimobile/PushTokenType;->type:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/optimove/android/optimobile/PushTokenType;
    .locals 1

    .line 1
    const-class v0, Lcom/optimove/android/optimobile/PushTokenType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/optimove/android/optimobile/PushTokenType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/optimove/android/optimobile/PushTokenType;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/PushTokenType;->$VALUES:[Lcom/optimove/android/optimobile/PushTokenType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/optimove/android/optimobile/PushTokenType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/optimove/android/optimobile/PushTokenType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/optimobile/PushTokenType;->type:I

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/optimobile/PushTokenType;->type:I

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
