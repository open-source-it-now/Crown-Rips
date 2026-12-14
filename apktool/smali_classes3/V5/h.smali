.class public final enum LV5/h;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum b:LV5/h;

.field public static final enum c:LV5/h;

.field public static final enum d:LV5/h;

.field public static final enum e:LV5/h;

.field private static final synthetic f:[LV5/h;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LV5/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "embedded-message.clicked"

    .line 5
    .line 6
    const-string v3, "CLICKED"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LV5/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LV5/h;->b:LV5/h;

    .line 12
    .line 13
    new-instance v0, LV5/h;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "embedded-message.read"

    .line 17
    .line 18
    const-string v3, "READ"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LV5/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LV5/h;->c:LV5/h;

    .line 24
    .line 25
    new-instance v0, LV5/h;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "embedded-message.unread"

    .line 29
    .line 30
    const-string v3, "UNREAD"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LV5/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LV5/h;->d:LV5/h;

    .line 36
    .line 37
    new-instance v0, LV5/h;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "embedded-message.deleted"

    .line 41
    .line 42
    const-string v3, "DELETED"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LV5/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LV5/h;->e:LV5/h;

    .line 48
    .line 49
    invoke-static {}, LV5/h;->a()[LV5/h;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, LV5/h;->f:[LV5/h;

    .line 54
    .line 55
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LV5/h;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method private static synthetic a()[LV5/h;
    .locals 4

    .line 1
    sget-object v0, LV5/h;->b:LV5/h;

    .line 2
    .line 3
    sget-object v1, LV5/h;->c:LV5/h;

    .line 4
    .line 5
    sget-object v2, LV5/h;->d:LV5/h;

    .line 6
    .line 7
    sget-object v3, LV5/h;->e:LV5/h;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LV5/h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LV5/h;
    .locals 1

    .line 1
    const-class v0, LV5/h;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LV5/h;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LV5/h;
    .locals 1

    .line 1
    sget-object v0, LV5/h;->f:[LV5/h;

    .line 2
    .line 3
    invoke-virtual {v0}, [LV5/h;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LV5/h;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LV5/h;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
