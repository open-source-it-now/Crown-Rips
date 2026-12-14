.class public final enum Li1/M;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum a:Li1/M;

.field public static final enum b:Li1/M;

.field public static final enum c:Li1/M;

.field public static final enum d:Li1/M;

.field public static final enum e:Li1/M;

.field public static final enum f:Li1/M;

.field private static final synthetic i:[Li1/M;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Li1/M;

    .line 2
    .line 3
    const-string v1, "EXPLICIT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Li1/M;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Li1/M;->a:Li1/M;

    .line 10
    .line 11
    new-instance v0, Li1/M;

    .line 12
    .line 13
    const-string v1, "TIMER"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Li1/M;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Li1/M;->b:Li1/M;

    .line 20
    .line 21
    new-instance v0, Li1/M;

    .line 22
    .line 23
    const-string v1, "SESSION_CHANGE"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Li1/M;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Li1/M;->c:Li1/M;

    .line 30
    .line 31
    new-instance v0, Li1/M;

    .line 32
    .line 33
    const-string v1, "PERSISTED_EVENTS"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Li1/M;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Li1/M;->d:Li1/M;

    .line 40
    .line 41
    new-instance v0, Li1/M;

    .line 42
    .line 43
    const-string v1, "EVENT_THRESHOLD"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Li1/M;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Li1/M;->e:Li1/M;

    .line 50
    .line 51
    new-instance v0, Li1/M;

    .line 52
    .line 53
    const-string v1, "EAGER_FLUSHING_EVENT"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Li1/M;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Li1/M;->f:Li1/M;

    .line 60
    .line 61
    invoke-static {}, Li1/M;->a()[Li1/M;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Li1/M;->i:[Li1/M;

    .line 66
    .line 67
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final synthetic a()[Li1/M;
    .locals 6

    .line 1
    sget-object v0, Li1/M;->a:Li1/M;

    .line 2
    .line 3
    sget-object v1, Li1/M;->b:Li1/M;

    .line 4
    .line 5
    sget-object v2, Li1/M;->c:Li1/M;

    .line 6
    .line 7
    sget-object v3, Li1/M;->d:Li1/M;

    .line 8
    .line 9
    sget-object v4, Li1/M;->e:Li1/M;

    .line 10
    .line 11
    sget-object v5, Li1/M;->f:Li1/M;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Li1/M;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Li1/M;
    .locals 1

    .line 1
    const-class v0, Li1/M;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li1/M;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li1/M;
    .locals 1

    .line 1
    sget-object v0, Li1/M;->i:[Li1/M;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li1/M;

    .line 8
    .line 9
    return-object v0
.end method
