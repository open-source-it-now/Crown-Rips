.class public final enum LS5/a;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum b:LS5/a;

.field public static final enum c:LS5/a;

.field public static final enum d:LS5/a;

.field public static final enum e:LS5/a;

.field private static final f:[LS5/a;

.field private static final synthetic i:[LS5/a;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LS5/a;

    .line 2
    .line 3
    const-string v1, "L"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LS5/a;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LS5/a;->b:LS5/a;

    .line 11
    .line 12
    new-instance v1, LS5/a;

    .line 13
    .line 14
    const-string v4, "M"

    .line 15
    .line 16
    invoke-direct {v1, v4, v3, v2}, LS5/a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LS5/a;->c:LS5/a;

    .line 20
    .line 21
    new-instance v2, LS5/a;

    .line 22
    .line 23
    const-string v3, "Q"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    const/4 v5, 0x3

    .line 27
    invoke-direct {v2, v3, v4, v5}, LS5/a;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, LS5/a;->d:LS5/a;

    .line 31
    .line 32
    new-instance v3, LS5/a;

    .line 33
    .line 34
    const-string v6, "H"

    .line 35
    .line 36
    invoke-direct {v3, v6, v5, v4}, LS5/a;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LS5/a;->e:LS5/a;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [LS5/a;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    sput-object v4, LS5/a;->i:[LS5/a;

    .line 46
    .line 47
    filled-new-array {v1, v0, v3, v2}, [LS5/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, LS5/a;->f:[LS5/a;

    .line 52
    .line 53
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LS5/a;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LS5/a;
    .locals 1

    .line 1
    const-class v0, LS5/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS5/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LS5/a;
    .locals 1

    .line 1
    sget-object v0, LS5/a;->i:[LS5/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LS5/a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LS5/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    iget p0, p0, LS5/a;->a:I

    .line 2
    .line 3
    return p0
.end method
