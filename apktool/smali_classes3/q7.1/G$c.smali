.class public final Lq7/G$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lq7/G;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq7/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final a:Lq7/G$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lq7/G$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lq7/G$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq7/G$c;->a:Lq7/G$c;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object p0, Lq7/I$b;->a:Lq7/I$b;

    .line 6
    .line 7
    invoke-static {p1, p0}, Lq7/H;->k([Ljava/lang/Object;Lq7/I$a;)Lcom/facebook/react/bridge/WritableArray;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getReturnType()Lf7/j;
    .locals 0

    .line 1
    sget-object p0, Lf7/j;->o:Lf7/j;

    .line 2
    .line 3
    return-object p0
.end method
