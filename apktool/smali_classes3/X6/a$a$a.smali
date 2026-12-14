.class public final LX6/a$a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LW6/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX6/a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LP9/n;

.field final synthetic b:LW6/a;

.field final synthetic c:LX6/a;


# direct methods
.method public constructor <init>(LP9/n;LW6/a;LX6/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX6/a$a$a;->a:LP9/n;

    .line 2
    .line 3
    iput-object p2, p0, LX6/a$a$a;->b:LW6/a;

    .line 4
    .line 5
    iput-object p3, p0, LX6/a$a$a;->c:LX6/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Landroidx/appcompat/app/c;)V
    .locals 2

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LX6/a$a$a;->a:LP9/n;

    .line 7
    .line 8
    invoke-interface {v0}, LP9/n;->isActive()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LX6/a$a$a;->b:LW6/a;

    .line 15
    .line 16
    invoke-interface {v0, p0}, LW6/a;->b(LW6/e;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LX6/a$a$a;->a:LP9/n;

    .line 20
    .line 21
    :try_start_0
    sget-object v1, Ll8/m;->b:Ll8/m$a;

    .line 22
    .line 23
    iget-object p0, p0, LX6/a$a$a;->c:LX6/a;

    .line 24
    .line 25
    invoke-static {p0}, LX6/a;->e(LX6/a;)LX6/k;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0, p1}, LX6/k;->p(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    invoke-static {p0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p0

    .line 40
    sget-object p1, Ll8/m;->b:Ll8/m$a;

    .line 41
    .line 42
    invoke-static {p0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :goto_0
    invoke-interface {v0, p0}, Lo8/c;->resumeWith(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method
