.class public LX5/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX5/a$c;,
        LX5/a$b;,
        LX5/a$d;,
        LX5/a$f;,
        LX5/a$h;,
        LX5/a$g;,
        LX5/a$e;,
        LX5/a$i;
    }
.end annotation


# instance fields
.field private a:Le6/a;

.field private b:LX5/g;

.field private c:I

.field private d:Lcom/optimove/android/optistream/a;

.field private e:LX5/d;

.field private f:Landroid/content/Context;


# direct methods
.method private constructor <init>(Le6/a;LX5/g;ILcom/optimove/android/optistream/a;LX5/d;Landroid/content/Context;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LX5/a;->a:Le6/a;

    .line 4
    iput-object p2, p0, LX5/a;->b:LX5/g;

    .line 5
    iput p3, p0, LX5/a;->c:I

    .line 6
    iput-object p4, p0, LX5/a;->d:Lcom/optimove/android/optistream/a;

    .line 7
    iput-object p5, p0, LX5/a;->e:LX5/d;

    .line 8
    iput-object p6, p0, LX5/a;->f:Landroid/content/Context;

    return-void
.end method

.method synthetic constructor <init>(Le6/a;LX5/g;ILcom/optimove/android/optistream/a;LX5/d;Landroid/content/Context;LX5/a$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, LX5/a;-><init>(Le6/a;LX5/g;ILcom/optimove/android/optistream/a;LX5/d;Landroid/content/Context;)V

    return-void
.end method

.method public static a()LX5/a$i;
    .locals 1

    .line 1
    new-instance v0, LX5/a$c;

    .line 2
    .line 3
    invoke-direct {v0}, LX5/a$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public b(Ljava/util/Map;Lcom/optimove/android/optistream/b;Li6/c;LX5/e;ZZ)LZ5/a;
    .locals 0

    .line 1
    new-instance p0, LZ5/a;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p6}, LZ5/a;-><init>(Ljava/util/Map;Lcom/optimove/android/optistream/b;Li6/c;LX5/e;ZZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public c()LZ5/d;
    .locals 1

    .line 1
    new-instance v0, LZ5/d;

    .line 2
    .line 3
    iget p0, p0, LX5/a;->c:I

    .line 4
    .line 5
    invoke-direct {v0, p0}, LZ5/d;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public d(Ljava/util/Map;I)LZ5/b;
    .locals 0

    .line 1
    new-instance p0, LZ5/b;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LZ5/b;-><init>(Ljava/util/Map;I)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public e(I)LZ5/e;
    .locals 0

    .line 1
    new-instance p0, LZ5/e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LZ5/e;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public f(Ljava/util/concurrent/ExecutorService;)LZ5/g;
    .locals 0

    .line 1
    new-instance p0, LZ5/g;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LZ5/g;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public g(I)LX5/e;
    .locals 1

    .line 1
    new-instance v0, LX5/e;

    .line 2
    .line 3
    iget-object p0, p0, LX5/a;->b:LX5/g;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, LX5/e;-><init>(ILX5/g;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public h(Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;)Lcom/optimove/android/optistream/b;
    .locals 3

    .line 1
    new-instance v0, Lcom/optimove/android/optistream/b;

    .line 2
    .line 3
    iget-object v1, p0, LX5/a;->a:Le6/a;

    .line 4
    .line 5
    iget-object v2, p0, LX5/a;->e:LX5/d;

    .line 6
    .line 7
    iget-object p0, p0, LX5/a;->d:Lcom/optimove/android/optistream/a;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0, p1}, Lcom/optimove/android/optistream/b;-><init>(Le6/a;LX5/d;Lcom/optimove/android/optistream/c;Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public i(Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;)Li6/c;
    .locals 2

    .line 1
    new-instance v0, Li6/c;

    .line 2
    .line 3
    iget-object v1, p0, LX5/a;->a:Le6/a;

    .line 4
    .line 5
    iget-object p0, p0, LX5/a;->f:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {v0, v1, p1, p0}, Li6/c;-><init>(Le6/a;Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
