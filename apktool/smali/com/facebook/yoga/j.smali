.class public final enum Lcom/facebook/yoga/j;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum b:Lcom/facebook/yoga/j;

.field public static final enum c:Lcom/facebook/yoga/j;

.field public static final enum d:Lcom/facebook/yoga/j;

.field public static final enum e:Lcom/facebook/yoga/j;

.field private static final synthetic f:[Lcom/facebook/yoga/j;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/yoga/j;

    .line 2
    .line 3
    const-string v1, "COLUMN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/yoga/j;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/facebook/yoga/j;->b:Lcom/facebook/yoga/j;

    .line 10
    .line 11
    new-instance v0, Lcom/facebook/yoga/j;

    .line 12
    .line 13
    const-string v1, "COLUMN_REVERSE"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/yoga/j;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/facebook/yoga/j;->c:Lcom/facebook/yoga/j;

    .line 20
    .line 21
    new-instance v0, Lcom/facebook/yoga/j;

    .line 22
    .line 23
    const-string v1, "ROW"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/yoga/j;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/facebook/yoga/j;->d:Lcom/facebook/yoga/j;

    .line 30
    .line 31
    new-instance v0, Lcom/facebook/yoga/j;

    .line 32
    .line 33
    const-string v1, "ROW_REVERSE"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/yoga/j;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/facebook/yoga/j;->e:Lcom/facebook/yoga/j;

    .line 40
    .line 41
    invoke-static {}, Lcom/facebook/yoga/j;->a()[Lcom/facebook/yoga/j;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/facebook/yoga/j;->f:[Lcom/facebook/yoga/j;

    .line 46
    .line 47
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/facebook/yoga/j;->a:I

    .line 5
    .line 6
    return-void
.end method

.method private static synthetic a()[Lcom/facebook/yoga/j;
    .locals 4

    .line 1
    sget-object v0, Lcom/facebook/yoga/j;->b:Lcom/facebook/yoga/j;

    .line 2
    .line 3
    sget-object v1, Lcom/facebook/yoga/j;->c:Lcom/facebook/yoga/j;

    .line 4
    .line 5
    sget-object v2, Lcom/facebook/yoga/j;->d:Lcom/facebook/yoga/j;

    .line 6
    .line 7
    sget-object v3, Lcom/facebook/yoga/j;->e:Lcom/facebook/yoga/j;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/facebook/yoga/j;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/facebook/yoga/j;
    .locals 1

    .line 1
    const-class v0, Lcom/facebook/yoga/j;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/yoga/j;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/facebook/yoga/j;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/yoga/j;->f:[Lcom/facebook/yoga/j;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/facebook/yoga/j;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/facebook/yoga/j;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/yoga/j;->a:I

    .line 2
    .line 3
    return p0
.end method
