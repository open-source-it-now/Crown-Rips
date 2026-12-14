.class public final enum Lo3/e;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum b:Lo3/e;

.field public static final enum c:Lo3/e;

.field public static final enum d:Lo3/e;

.field public static final enum e:Lo3/e;

.field private static final synthetic f:[Lo3/e;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lo3/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "NONE"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, Lo3/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lo3/e;->b:Lo3/e;

    .line 11
    .line 12
    new-instance v0, Lo3/e;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const-string v2, "only_me"

    .line 16
    .line 17
    const-string v3, "ONLY_ME"

    .line 18
    .line 19
    invoke-direct {v0, v3, v1, v2}, Lo3/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lo3/e;->c:Lo3/e;

    .line 23
    .line 24
    new-instance v0, Lo3/e;

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    const-string v2, "friends"

    .line 28
    .line 29
    const-string v3, "FRIENDS"

    .line 30
    .line 31
    invoke-direct {v0, v3, v1, v2}, Lo3/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lo3/e;->d:Lo3/e;

    .line 35
    .line 36
    new-instance v0, Lo3/e;

    .line 37
    .line 38
    const/4 v1, 0x3

    .line 39
    const-string v2, "everyone"

    .line 40
    .line 41
    const-string v3, "EVERYONE"

    .line 42
    .line 43
    invoke-direct {v0, v3, v1, v2}, Lo3/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lo3/e;->e:Lo3/e;

    .line 47
    .line 48
    invoke-static {}, Lo3/e;->a()[Lo3/e;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sput-object v0, Lo3/e;->f:[Lo3/e;

    .line 53
    .line 54
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lo3/e;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[Lo3/e;
    .locals 4

    .line 1
    sget-object v0, Lo3/e;->b:Lo3/e;

    .line 2
    .line 3
    sget-object v1, Lo3/e;->c:Lo3/e;

    .line 4
    .line 5
    sget-object v2, Lo3/e;->d:Lo3/e;

    .line 6
    .line 7
    sget-object v3, Lo3/e;->e:Lo3/e;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lo3/e;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lo3/e;
    .locals 1

    .line 1
    const-class v0, Lo3/e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lo3/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lo3/e;
    .locals 1

    .line 1
    sget-object v0, Lo3/e;->f:[Lo3/e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lo3/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lo3/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
