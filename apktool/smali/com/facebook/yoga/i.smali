.class public final enum Lcom/facebook/yoga/i;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum b:Lcom/facebook/yoga/i;

.field public static final enum c:Lcom/facebook/yoga/i;

.field public static final enum d:Lcom/facebook/yoga/i;

.field public static final enum e:Lcom/facebook/yoga/i;

.field public static final enum f:Lcom/facebook/yoga/i;

.field public static final enum i:Lcom/facebook/yoga/i;

.field private static final synthetic n:[Lcom/facebook/yoga/i;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/yoga/i;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/yoga/i;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/facebook/yoga/i;->b:Lcom/facebook/yoga/i;

    .line 10
    .line 11
    new-instance v0, Lcom/facebook/yoga/i;

    .line 12
    .line 13
    const-string v1, "STRETCH_FLEX_BASIS"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/yoga/i;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/facebook/yoga/i;->c:Lcom/facebook/yoga/i;

    .line 20
    .line 21
    new-instance v0, Lcom/facebook/yoga/i;

    .line 22
    .line 23
    const-string v1, "ABSOLUTE_POSITION_WITHOUT_INSETS_EXCLUDES_PADDING"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/yoga/i;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/facebook/yoga/i;->d:Lcom/facebook/yoga/i;

    .line 30
    .line 31
    new-instance v0, Lcom/facebook/yoga/i;

    .line 32
    .line 33
    const-string v1, "ABSOLUTE_PERCENT_AGAINST_INNER_SIZE"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/yoga/i;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/facebook/yoga/i;->e:Lcom/facebook/yoga/i;

    .line 41
    .line 42
    new-instance v0, Lcom/facebook/yoga/i;

    .line 43
    .line 44
    const-string v1, "ALL"

    .line 45
    .line 46
    const v2, 0x7fffffff

    .line 47
    .line 48
    .line 49
    invoke-direct {v0, v1, v3, v2}, Lcom/facebook/yoga/i;-><init>(Ljava/lang/String;II)V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lcom/facebook/yoga/i;->f:Lcom/facebook/yoga/i;

    .line 53
    .line 54
    new-instance v0, Lcom/facebook/yoga/i;

    .line 55
    .line 56
    const/4 v1, 0x5

    .line 57
    const v2, 0x7ffffffe

    .line 58
    .line 59
    .line 60
    const-string v3, "CLASSIC"

    .line 61
    .line 62
    invoke-direct {v0, v3, v1, v2}, Lcom/facebook/yoga/i;-><init>(Ljava/lang/String;II)V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lcom/facebook/yoga/i;->i:Lcom/facebook/yoga/i;

    .line 66
    .line 67
    invoke-static {}, Lcom/facebook/yoga/i;->a()[Lcom/facebook/yoga/i;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Lcom/facebook/yoga/i;->n:[Lcom/facebook/yoga/i;

    .line 72
    .line 73
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/facebook/yoga/i;->a:I

    .line 5
    .line 6
    return-void
.end method

.method private static synthetic a()[Lcom/facebook/yoga/i;
    .locals 6

    .line 1
    sget-object v0, Lcom/facebook/yoga/i;->b:Lcom/facebook/yoga/i;

    .line 2
    .line 3
    sget-object v1, Lcom/facebook/yoga/i;->c:Lcom/facebook/yoga/i;

    .line 4
    .line 5
    sget-object v2, Lcom/facebook/yoga/i;->d:Lcom/facebook/yoga/i;

    .line 6
    .line 7
    sget-object v3, Lcom/facebook/yoga/i;->e:Lcom/facebook/yoga/i;

    .line 8
    .line 9
    sget-object v4, Lcom/facebook/yoga/i;->f:Lcom/facebook/yoga/i;

    .line 10
    .line 11
    sget-object v5, Lcom/facebook/yoga/i;->i:Lcom/facebook/yoga/i;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/facebook/yoga/i;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/facebook/yoga/i;
    .locals 1

    .line 1
    const-class v0, Lcom/facebook/yoga/i;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/yoga/i;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/facebook/yoga/i;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/yoga/i;->n:[Lcom/facebook/yoga/i;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/facebook/yoga/i;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/facebook/yoga/i;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/yoga/i;->a:I

    .line 2
    .line 3
    return p0
.end method
