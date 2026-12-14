.class final enum Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/ImplementationUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "FirebaseMessagingApi"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

.field public static final enum DEPRECATED_1:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

.field public static final enum LATEST:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

.field public static final enum UNKNOWN:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;


# direct methods
.method private static synthetic $values()[Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;
    .locals 3

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->UNKNOWN:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->DEPRECATED_1:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 4
    .line 5
    sget-object v2, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->LATEST:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 2
    .line 3
    const-string v1, "UNKNOWN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->UNKNOWN:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 10
    .line 11
    new-instance v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 12
    .line 13
    const-string v1, "DEPRECATED_1"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->DEPRECATED_1:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 20
    .line 21
    new-instance v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 22
    .line 23
    const-string v1, "LATEST"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->LATEST:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 30
    .line 31
    invoke-static {}, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->$values()[Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->$VALUES:[Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 36
    .line 37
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

.method public static valueOf(Ljava/lang/String;)Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;
    .locals 1

    .line 1
    const-class v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->$VALUES:[Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 8
    .line 9
    return-object v0
.end method
