.class public final enum Lcom/facebook/login/widget/d$d;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/login/widget/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/login/widget/d$d$a;
    }
.end annotation


# static fields
.field public static final c:Lcom/facebook/login/widget/d$d$a;

.field private static final d:Lcom/facebook/login/widget/d$d;

.field public static final enum e:Lcom/facebook/login/widget/d$d;

.field public static final enum f:Lcom/facebook/login/widget/d$d;

.field public static final enum i:Lcom/facebook/login/widget/d$d;

.field private static final synthetic n:[Lcom/facebook/login/widget/d$d;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/facebook/login/widget/d$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "automatic"

    .line 5
    .line 6
    const-string v3, "AUTOMATIC"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2, v1}, Lcom/facebook/login/widget/d$d;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/facebook/login/widget/d$d;->e:Lcom/facebook/login/widget/d$d;

    .line 12
    .line 13
    new-instance v1, Lcom/facebook/login/widget/d$d;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const-string v3, "display_always"

    .line 17
    .line 18
    const-string v4, "DISPLAY_ALWAYS"

    .line 19
    .line 20
    invoke-direct {v1, v4, v2, v3, v2}, Lcom/facebook/login/widget/d$d;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lcom/facebook/login/widget/d$d;->f:Lcom/facebook/login/widget/d$d;

    .line 24
    .line 25
    new-instance v1, Lcom/facebook/login/widget/d$d;

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    const-string v3, "never_display"

    .line 29
    .line 30
    const-string v4, "NEVER_DISPLAY"

    .line 31
    .line 32
    invoke-direct {v1, v4, v2, v3, v2}, Lcom/facebook/login/widget/d$d;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    sput-object v1, Lcom/facebook/login/widget/d$d;->i:Lcom/facebook/login/widget/d$d;

    .line 36
    .line 37
    invoke-static {}, Lcom/facebook/login/widget/d$d;->a()[Lcom/facebook/login/widget/d$d;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sput-object v1, Lcom/facebook/login/widget/d$d;->n:[Lcom/facebook/login/widget/d$d;

    .line 42
    .line 43
    new-instance v1, Lcom/facebook/login/widget/d$d$a;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-direct {v1, v2}, Lcom/facebook/login/widget/d$d$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 47
    .line 48
    .line 49
    sput-object v1, Lcom/facebook/login/widget/d$d;->c:Lcom/facebook/login/widget/d$d$a;

    .line 50
    .line 51
    sput-object v0, Lcom/facebook/login/widget/d$d;->d:Lcom/facebook/login/widget/d$d;

    .line 52
    .line 53
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/facebook/login/widget/d$d;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p4, p0, Lcom/facebook/login/widget/d$d;->b:I

    .line 7
    .line 8
    return-void
.end method

.method private static final synthetic a()[Lcom/facebook/login/widget/d$d;
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/login/widget/d$d;->e:Lcom/facebook/login/widget/d$d;

    .line 2
    .line 3
    sget-object v1, Lcom/facebook/login/widget/d$d;->f:Lcom/facebook/login/widget/d$d;

    .line 4
    .line 5
    sget-object v2, Lcom/facebook/login/widget/d$d;->i:Lcom/facebook/login/widget/d$d;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/facebook/login/widget/d$d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static final synthetic b()Lcom/facebook/login/widget/d$d;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/login/widget/d$d;->d:Lcom/facebook/login/widget/d$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/facebook/login/widget/d$d;
    .locals 1

    .line 1
    const-class v0, Lcom/facebook/login/widget/d$d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/login/widget/d$d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/facebook/login/widget/d$d;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/login/widget/d$d;->n:[Lcom/facebook/login/widget/d$d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/facebook/login/widget/d$d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final c()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/login/widget/d$d;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/login/widget/d$d;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
