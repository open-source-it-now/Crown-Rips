.class public Lexpo/modules/adapters/react/ReactAdapterPackage;
.super Lexpo/modules/core/BasePackage;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lexpo/modules/core/BasePackage;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public f(Landroid/content/Context;)Ljava/util/List;
    .locals 3

    .line 1
    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    .line 2
    .line 3
    new-instance p0, Lw6/b;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lw6/b;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lw6/a;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lw6/a;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lv6/f;

    .line 14
    .line 15
    invoke-direct {v1, p1}, Lv6/f;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    new-array p1, p1, [LD6/d;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    aput-object p0, p1, v2

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    aput-object v0, p1, p0

    .line 26
    .line 27
    const/4 p0, 0x2

    .line 28
    aput-object v1, p1, p0

    .line 29
    .line 30
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
