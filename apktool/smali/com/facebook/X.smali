.class public final enum Lcom/facebook/X;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum a:Lcom/facebook/X;

.field public static final enum b:Lcom/facebook/X;

.field public static final enum c:Lcom/facebook/X;

.field private static final synthetic d:[Lcom/facebook/X;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/X;

    .line 2
    .line 3
    const-string v1, "GET"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/facebook/X;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/facebook/X;->a:Lcom/facebook/X;

    .line 10
    .line 11
    new-instance v0, Lcom/facebook/X;

    .line 12
    .line 13
    const-string v1, "POST"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/facebook/X;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/facebook/X;->b:Lcom/facebook/X;

    .line 20
    .line 21
    new-instance v0, Lcom/facebook/X;

    .line 22
    .line 23
    const-string v1, "DELETE"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/facebook/X;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/facebook/X;->c:Lcom/facebook/X;

    .line 30
    .line 31
    invoke-static {}, Lcom/facebook/X;->a()[Lcom/facebook/X;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/facebook/X;->d:[Lcom/facebook/X;

    .line 36
    .line 37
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

.method private static final synthetic a()[Lcom/facebook/X;
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/X;->a:Lcom/facebook/X;

    .line 2
    .line 3
    sget-object v1, Lcom/facebook/X;->b:Lcom/facebook/X;

    .line 4
    .line 5
    sget-object v2, Lcom/facebook/X;->c:Lcom/facebook/X;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/facebook/X;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/facebook/X;
    .locals 1

    .line 1
    const-class v0, Lcom/facebook/X;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/X;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/facebook/X;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/X;->d:[Lcom/facebook/X;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/facebook/X;

    .line 8
    .line 9
    return-object v0
.end method
