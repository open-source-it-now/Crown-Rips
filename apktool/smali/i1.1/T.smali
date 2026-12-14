.class public final enum Li1/T;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum b:Li1/T;

.field public static final enum c:Li1/T;

.field public static final enum d:Li1/T;

.field private static final synthetic e:[Li1/T;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Li1/T;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "custom_data"

    .line 5
    .line 6
    const-string v3, "CustomData"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Li1/T;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Li1/T;->b:Li1/T;

    .line 12
    .line 13
    new-instance v0, Li1/T;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "operational_data"

    .line 17
    .line 18
    const-string v3, "OperationalData"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Li1/T;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Li1/T;->c:Li1/T;

    .line 24
    .line 25
    new-instance v0, Li1/T;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "custom_and_operational_data"

    .line 29
    .line 30
    const-string v3, "CustomAndOperationalData"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Li1/T;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Li1/T;->d:Li1/T;

    .line 36
    .line 37
    invoke-static {}, Li1/T;->a()[Li1/T;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Li1/T;->e:[Li1/T;

    .line 42
    .line 43
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Li1/T;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[Li1/T;
    .locals 3

    .line 1
    sget-object v0, Li1/T;->b:Li1/T;

    .line 2
    .line 3
    sget-object v1, Li1/T;->c:Li1/T;

    .line 4
    .line 5
    sget-object v2, Li1/T;->d:Li1/T;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Li1/T;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Li1/T;
    .locals 1

    .line 1
    const-class v0, Li1/T;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li1/T;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li1/T;
    .locals 1

    .line 1
    sget-object v0, Li1/T;->e:[Li1/T;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li1/T;

    .line 8
    .line 9
    return-object v0
.end method
