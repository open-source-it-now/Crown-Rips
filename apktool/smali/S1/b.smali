.class public abstract LS1/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS1/e;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LS1/c;)V
    .locals 1

    .line 1
    invoke-interface {p1}, LS1/c;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :try_start_0
    invoke-virtual {p0, p1}, LS1/b;->f(LS1/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, LS1/c;->close()Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p1}, LS1/c;->close()Z

    .line 18
    .line 19
    .line 20
    :cond_1
    throw p0
.end method

.method public b(LS1/c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public c(LS1/c;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LS1/b;->e(LS1/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, LS1/c;->close()Z

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    invoke-interface {p1}, LS1/c;->close()Z

    .line 10
    .line 11
    .line 12
    throw p0
.end method

.method public d(LS1/c;)V
    .locals 0

    .line 1
    return-void
.end method

.method protected abstract e(LS1/c;)V
.end method

.method protected abstract f(LS1/c;)V
.end method
