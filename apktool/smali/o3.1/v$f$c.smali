.class public final Lo3/v$f$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo3/v$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo3/v$f$c;-><init>()V

    return-void
.end method

.method public static synthetic d(Lo3/v$f$c;Lo3/v$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lo3/v$f;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lo3/v$f$c;->c(Lo3/v$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lo3/v$f;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final a(Lo3/v$e;Ljava/lang/String;)Lo3/v$f;
    .locals 6

    .line 1
    new-instance v0, Lo3/v$f;

    .line 2
    .line 3
    sget-object v2, Lo3/v$f$a;->c:Lo3/v$f$a;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    move-object v1, p1

    .line 8
    move-object v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lo3/v$f;-><init>(Lo3/v$e;Lo3/v$f$a;Lcom/facebook/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final b(Lo3/v$e;Lcom/facebook/a;Lcom/facebook/n;)Lo3/v$f;
    .locals 7

    .line 1
    new-instance v0, Lo3/v$f;

    .line 2
    .line 3
    sget-object v2, Lo3/v$f$a;->b:Lo3/v$f$a;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v6, 0x0

    .line 7
    move-object v1, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    invoke-direct/range {v0 .. v6}, Lo3/v$f;-><init>(Lo3/v$e;Lo3/v$f$a;Lcom/facebook/a;Lcom/facebook/n;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final c(Lo3/v$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lo3/v$f;
    .locals 6

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    if-eqz p3, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_1
    const-string p2, ": "

    .line 17
    .line 18
    invoke-static {p2, p0}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    new-instance v0, Lo3/v$f;

    .line 23
    .line 24
    sget-object v2, Lo3/v$f$a;->d:Lo3/v$f$a;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    move-object v1, p1

    .line 28
    move-object v5, p4

    .line 29
    invoke-direct/range {v0 .. v5}, Lo3/v$f;-><init>(Lo3/v$e;Lo3/v$f$a;Lcom/facebook/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public final e(Lo3/v$e;Lcom/facebook/a;)Lo3/v$f;
    .locals 6

    .line 1
    const-string p0, "token"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lo3/v$f;

    .line 7
    .line 8
    sget-object v2, Lo3/v$f$a;->b:Lo3/v$f$a;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    move-object v1, p1

    .line 13
    move-object v3, p2

    .line 14
    invoke-direct/range {v0 .. v5}, Lo3/v$f;-><init>(Lo3/v$e;Lo3/v$f$a;Lcom/facebook/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method
