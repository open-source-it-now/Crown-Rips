.class public final LY7/k$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LY7/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY7/k;->e(LY7/k$b;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private a:Z

.field final synthetic b:LF6/e;

.field final synthetic c:LY7/k$b;

.field final synthetic d:LY7/k;


# direct methods
.method constructor <init>(LF6/e;LY7/k$b;LY7/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/k$d;->b:LF6/e;

    .line 2
    .line 3
    iput-object p2, p0, LY7/k$d;->c:LY7/k$b;

    .line 4
    .line 5
    iput-object p3, p0, LY7/k$d;->d:LY7/k;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Lb8/h;
    .locals 1

    .line 1
    iget-boolean v0, p0, LY7/k$d;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LY7/k$d;->d:LY7/k;

    .line 6
    .line 7
    invoke-static {p0}, LY7/k;->d(LY7/k;)LY7/j$b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, LY7/j$b;->a()Lb8/h;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/Exception;

    .line 17
    .line 18
    const-string v0, "Cannot get state after procedure completion"

    .line 19
    .line 20
    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public b(Lb8/e;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, LY7/k$d;->a:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, LY7/k$d;->d:LY7/k;

    .line 11
    .line 12
    invoke-static {p0}, LY7/k;->d(LY7/k;)LY7/j$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/Exception;

    .line 21
    .line 22
    const-string p1, "Cannot set state after procedure completion"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public c()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LY7/k$d;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LY7/k$d;->d:LY7/k;

    .line 6
    .line 7
    invoke-static {p0}, LY7/k;->d(LY7/k;)LY7/j$b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, LY7/j$b;->c()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/Exception;

    .line 16
    .line 17
    const-string v0, "Cannot reset state after procedure completion"

    .line 18
    .line 19
    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0
.end method

.method public onComplete()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LY7/k$d;->a:Z

    .line 3
    .line 4
    iget-object v0, p0, LY7/k$d;->b:LF6/e;

    .line 5
    .line 6
    invoke-interface {v0}, LF6/e;->a()J

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LY7/k$d;->c:LY7/k$b;

    .line 10
    .line 11
    invoke-virtual {p0}, LY7/k$b;->a()LP9/x;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    invoke-interface {p0, v0}, LP9/x;->A(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method
