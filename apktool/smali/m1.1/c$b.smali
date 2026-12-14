.class public final enum Lm1/c$b;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm1/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation


# static fields
.field public static final enum b:Lm1/c$b;

.field public static final enum c:Lm1/c$b;

.field public static final enum d:Lm1/c$b;

.field public static final enum e:Lm1/c$b;

.field public static final enum f:Lm1/c$b;

.field private static final synthetic i:[Lm1/c$b;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lm1/c$b;

    .line 2
    .line 3
    const-string v1, "ID"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lm1/c$b;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lm1/c$b;->b:Lm1/c$b;

    .line 11
    .line 12
    new-instance v0, Lm1/c$b;

    .line 13
    .line 14
    const-string v1, "TEXT"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lm1/c$b;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lm1/c$b;->c:Lm1/c$b;

    .line 21
    .line 22
    new-instance v0, Lm1/c$b;

    .line 23
    .line 24
    const-string v1, "TAG"

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lm1/c$b;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lm1/c$b;->d:Lm1/c$b;

    .line 31
    .line 32
    new-instance v0, Lm1/c$b;

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    const/16 v2, 0x8

    .line 36
    .line 37
    const-string v4, "DESCRIPTION"

    .line 38
    .line 39
    invoke-direct {v0, v4, v1, v2}, Lm1/c$b;-><init>(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lm1/c$b;->e:Lm1/c$b;

    .line 43
    .line 44
    new-instance v0, Lm1/c$b;

    .line 45
    .line 46
    const-string v1, "HINT"

    .line 47
    .line 48
    const/16 v2, 0x10

    .line 49
    .line 50
    invoke-direct {v0, v1, v3, v2}, Lm1/c$b;-><init>(Ljava/lang/String;II)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lm1/c$b;->f:Lm1/c$b;

    .line 54
    .line 55
    invoke-static {}, Lm1/c$b;->a()[Lm1/c$b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lm1/c$b;->i:[Lm1/c$b;

    .line 60
    .line 61
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lm1/c$b;->a:I

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[Lm1/c$b;
    .locals 5

    .line 1
    sget-object v0, Lm1/c$b;->b:Lm1/c$b;

    .line 2
    .line 3
    sget-object v1, Lm1/c$b;->c:Lm1/c$b;

    .line 4
    .line 5
    sget-object v2, Lm1/c$b;->d:Lm1/c$b;

    .line 6
    .line 7
    sget-object v3, Lm1/c$b;->e:Lm1/c$b;

    .line 8
    .line 9
    sget-object v4, Lm1/c$b;->f:Lm1/c$b;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lm1/c$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lm1/c$b;
    .locals 1

    .line 1
    const-class v0, Lm1/c$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lm1/c$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lm1/c$b;
    .locals 1

    .line 1
    sget-object v0, Lm1/c$b;->i:[Lm1/c$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lm1/c$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/c$b;->a:I

    .line 2
    .line 3
    return p0
.end method
