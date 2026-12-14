.class public final enum Ls1/u$a;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls1/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation


# static fields
.field public static final enum b:Ls1/u$a;

.field public static final enum c:Ls1/u$a;

.field public static final enum d:Ls1/u$a;

.field public static final enum e:Ls1/u$a;

.field private static final synthetic f:[Ls1/u$a;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ls1/u$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "none"

    .line 5
    .line 6
    const-string v3, "NONE"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Ls1/u$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Ls1/u$a;->b:Ls1/u$a;

    .line 12
    .line 13
    new-instance v0, Ls1/u$a;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "Android-GPBL-V1"

    .line 17
    .line 18
    const-string v3, "V1"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Ls1/u$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ls1/u$a;->c:Ls1/u$a;

    .line 24
    .line 25
    new-instance v0, Ls1/u$a;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "Android-GPBL-V2-V4"

    .line 29
    .line 30
    const-string v3, "V2_V4"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Ls1/u$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Ls1/u$a;->d:Ls1/u$a;

    .line 36
    .line 37
    new-instance v0, Ls1/u$a;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "Android-GPBL-V5-V7"

    .line 41
    .line 42
    const-string v3, "V5_V7"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Ls1/u$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Ls1/u$a;->e:Ls1/u$a;

    .line 48
    .line 49
    invoke-static {}, Ls1/u$a;->a()[Ls1/u$a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Ls1/u$a;->f:[Ls1/u$a;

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
    iput-object p3, p0, Ls1/u$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[Ls1/u$a;
    .locals 4

    .line 1
    sget-object v0, Ls1/u$a;->b:Ls1/u$a;

    .line 2
    .line 3
    sget-object v1, Ls1/u$a;->c:Ls1/u$a;

    .line 4
    .line 5
    sget-object v2, Ls1/u$a;->d:Ls1/u$a;

    .line 6
    .line 7
    sget-object v3, Ls1/u$a;->e:Ls1/u$a;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Ls1/u$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ls1/u$a;
    .locals 1

    .line 1
    const-class v0, Ls1/u$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ls1/u$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ls1/u$a;
    .locals 1

    .line 1
    sget-object v0, Ls1/u$a;->f:[Ls1/u$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ls1/u$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls1/u$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
