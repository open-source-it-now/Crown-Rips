.class public abstract LW9/f;
.super LP9/s0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final d:I

.field private final e:I

.field private final f:J

.field private final i:Ljava/lang/String;

.field private n:LW9/a;


# direct methods
.method public constructor <init>(IIJLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP9/s0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LW9/f;->d:I

    .line 5
    .line 6
    iput p2, p0, LW9/f;->e:I

    .line 7
    .line 8
    iput-wide p3, p0, LW9/f;->f:J

    .line 9
    .line 10
    iput-object p5, p0, LW9/f;->i:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {p0}, LW9/f;->m1()LW9/a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LW9/f;->n:LW9/a;

    .line 17
    .line 18
    return-void
.end method

.method private final m1()LW9/a;
    .locals 6

    .line 1
    new-instance v0, LW9/a;

    .line 2
    .line 3
    iget v1, p0, LW9/f;->d:I

    .line 4
    .line 5
    iget v2, p0, LW9/f;->e:I

    .line 6
    .line 7
    iget-wide v3, p0, LW9/f;->f:J

    .line 8
    .line 9
    iget-object v5, p0, LW9/f;->i:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct/range {v0 .. v5}, LW9/a;-><init>(IIJLjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public C0(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
    .locals 6

    .line 1
    iget-object v0, p0, LW9/f;->n:LW9/a;

    .line 2
    .line 3
    const/4 v4, 0x6

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    move-object v1, p2

    .line 8
    invoke-static/range {v0 .. v5}, LW9/a;->A(LW9/a;Ljava/lang/Runnable;ZZILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public k1()Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    iget-object p0, p0, LW9/f;->n:LW9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q1(Ljava/lang/Runnable;ZZ)V
    .locals 0

    .line 1
    iget-object p0, p0, LW9/f;->n:LW9/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LW9/a;->v(Ljava/lang/Runnable;ZZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
