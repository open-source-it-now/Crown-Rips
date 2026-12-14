.class public final Lq7/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lr7/d;

.field private final b:Lq7/W;

.field private final c:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Lr7/d;Lq7/W;)V
    .locals 1

    const-string v0, "typeDescriptor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lq7/b;->a:Lr7/d;

    .line 3
    iput-object p2, p0, Lq7/b;->b:Lq7/W;

    .line 4
    new-instance p1, Lq7/a;

    invoke-direct {p1, p0}, Lq7/a;-><init>(Lq7/b;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lq7/b;->c:Lkotlin/Lazy;

    return-void
.end method

.method public synthetic constructor <init>(Lr7/d;Lq7/W;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    return-void
.end method

.method public static synthetic a(Lq7/b;)Lexpo/modules/kotlin/types/b;
    .locals 0

    .line 1
    invoke-static {p0}, Lq7/b;->d(Lq7/b;)Lexpo/modules/kotlin/types/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lq7/b;Ljava/lang/Object;LV6/d;ZILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lq7/b;->b(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final d(Lq7/b;)Lexpo/modules/kotlin/types/b;
    .locals 2

    .line 1
    iget-object v0, p0, Lq7/b;->b:Lq7/W;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lq7/b;->a:Lr7/d;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lq7/W;->a(Lr7/d;)Lexpo/modules/kotlin/types/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object v0

    .line 15
    :cond_1
    :goto_0
    sget-object v0, Lq7/X;->a:Lq7/X;

    .line 16
    .line 17
    iget-object p0, p0, Lq7/b;->a:Lr7/d;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Lq7/X;->a(Lr7/d;)Lexpo/modules/kotlin/types/b;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method private final e()Lexpo/modules/kotlin/types/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lq7/b;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lexpo/modules/kotlin/types/b;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;
    .locals 1

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lq7/b;->e()Lexpo/modules/kotlin/types/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lexpo/modules/kotlin/types/b;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    instance-of v0, p1, Lcom/facebook/react/bridge/Dynamic;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-direct {p0}, Lq7/b;->e()Lexpo/modules/kotlin/types/b;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0, p1, p2, p3}, Lexpo/modules/kotlin/types/b;->a(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final f()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 0

    .line 1
    invoke-direct {p0}, Lq7/b;->e()Lexpo/modules/kotlin/types/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lexpo/modules/kotlin/types/b;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final g()Lr7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lq7/b;->a:Lr7/d;

    .line 2
    .line 3
    return-object p0
.end method
