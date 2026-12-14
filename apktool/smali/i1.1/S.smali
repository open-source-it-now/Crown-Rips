.class public final enum Li1/S;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum b:Li1/S;

.field private static final synthetic c:[Li1/S;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Li1/S;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "iap_parameters"

    .line 5
    .line 6
    const-string v3, "IAPParameters"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Li1/S;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Li1/S;->b:Li1/S;

    .line 12
    .line 13
    invoke-static {}, Li1/S;->a()[Li1/S;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Li1/S;->c:[Li1/S;

    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Li1/S;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[Li1/S;
    .locals 1

    .line 1
    sget-object v0, Li1/S;->b:Li1/S;

    .line 2
    .line 3
    filled-new-array {v0}, [Li1/S;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Li1/S;
    .locals 1

    .line 1
    const-class v0, Li1/S;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li1/S;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li1/S;
    .locals 1

    .line 1
    sget-object v0, Li1/S;->c:[Li1/S;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li1/S;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Li1/S;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
