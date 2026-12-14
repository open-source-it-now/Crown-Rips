.class public final LM2/k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LI1/n;


# instance fields
.field private final a:LM2/q;

.field private final b:LU2/y;

.field private final c:LM2/p;

.field private final d:LK2/t;

.field private final e:I

.field private final f:LC1/d;

.field private final g:LC1/d;

.field private final h:Ljava/util/Map;

.field private final i:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(LM2/q;LM2/v;)V
    .locals 10

    const-string v0, "fileCacheFactory"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-interface {p2}, LM2/v;->a()LU2/y;

    move-result-object v3

    .line 12
    invoke-interface {p2}, LM2/v;->H()LM2/p;

    move-result-object v4

    .line 13
    invoke-interface {p2}, LM2/v;->s()LK2/t;

    move-result-object v5

    .line 14
    invoke-interface {p2}, LM2/v;->c()I

    move-result v6

    .line 15
    invoke-interface {p2}, LM2/v;->i()LC1/d;

    move-result-object v7

    .line 16
    invoke-interface {p2}, LM2/v;->r()LC1/d;

    move-result-object v8

    .line 17
    invoke-interface {p2}, LM2/v;->q()Ljava/util/Map;

    move-result-object v9

    move-object v1, p0

    move-object v2, p1

    .line 18
    invoke-direct/range {v1 .. v9}, LM2/k;-><init>(LM2/q;LU2/y;LM2/p;LK2/t;ILC1/d;LC1/d;Ljava/util/Map;)V

    return-void
.end method

.method public constructor <init>(LM2/q;LU2/y;LM2/p;LK2/t;ILC1/d;LC1/d;Ljava/util/Map;)V
    .locals 1

    const-string v0, "fileCacheFactory"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "poolFactory"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "executorSupplier"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageCacheStatsTracker"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mainDiskCacheConfig"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "smallImageDiskCacheConfig"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LM2/k;->a:LM2/q;

    .line 3
    iput-object p2, p0, LM2/k;->b:LU2/y;

    .line 4
    iput-object p3, p0, LM2/k;->c:LM2/p;

    .line 5
    iput-object p4, p0, LM2/k;->d:LK2/t;

    .line 6
    iput p5, p0, LM2/k;->e:I

    .line 7
    iput-object p6, p0, LM2/k;->f:LC1/d;

    .line 8
    iput-object p7, p0, LM2/k;->g:LC1/d;

    .line 9
    iput-object p8, p0, LM2/k;->h:Ljava/util/Map;

    .line 10
    sget-object p1, Ll8/j;->a:Ll8/j;

    new-instance p2, LM2/d;

    invoke-direct {p2, p0}, LM2/d;-><init>(LM2/k;)V

    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/k;->i:Lkotlin/Lazy;

    return-void
.end method

.method public static synthetic a(LM2/k;)LM2/k$a;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/k;->j(LM2/k;)LM2/k$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LM2/k;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/k;->h:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LM2/k;)LM2/p;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/k;->c:LM2/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LM2/k;)LM2/q;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/k;->a:LM2/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LM2/k;)LK2/t;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/k;->d:LK2/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LM2/k;)LC1/d;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/k;->f:LC1/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LM2/k;)I
    .locals 0

    .line 1
    iget p0, p0, LM2/k;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic h(LM2/k;)LU2/y;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/k;->b:LU2/y;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(LM2/k;)LC1/d;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/k;->g:LC1/d;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final j(LM2/k;)LM2/k$a;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LM2/k$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LM2/k$a;-><init>(LM2/k;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method private final l()LM2/c;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/k;->i:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM2/c;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public bridge synthetic get()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM2/k;->k()LM2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public k()LM2/c;
    .locals 0

    .line 1
    invoke-direct {p0}, LM2/k;->l()LM2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
