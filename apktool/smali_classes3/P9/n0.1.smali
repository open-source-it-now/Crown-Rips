.class public abstract LP9/n0;
.super LP9/l0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LP9/l0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method protected abstract P1()Ljava/lang/Thread;
.end method

.method protected Q1(JLP9/m0$c;)V
    .locals 0

    .line 1
    sget-object p0, LP9/U;->o:LP9/U;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LP9/m0;->e2(JLP9/m0$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected final R1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LP9/n0;->P1()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eq v0, p0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LP9/c;->a()LP9/b;

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
