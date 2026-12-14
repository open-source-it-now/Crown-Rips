.class final LQ0/f$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ0/f;->d(LQ0/g;LQ0/d;LQ0/f;Ljava/util/concurrent/Executor;LQ0/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:LQ0/g;

.field final synthetic b:LQ0/d;

.field final synthetic c:LQ0/f;


# direct methods
.method constructor <init>(LQ0/c;LQ0/g;LQ0/d;LQ0/f;)V
    .locals 0

    .line 1
    iput-object p2, p0, LQ0/f$b;->a:LQ0/g;

    .line 2
    .line 3
    iput-object p3, p0, LQ0/f$b;->b:LQ0/d;

    .line 4
    .line 5
    iput-object p4, p0, LQ0/f$b;->c:LQ0/f;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LQ0/f$b;->b:LQ0/d;

    .line 2
    .line 3
    iget-object v1, p0, LQ0/f$b;->c:LQ0/f;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LQ0/d;->a(LQ0/f;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LQ0/f$b;->a:LQ0/g;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, LQ0/g;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catch_0
    move-exception v0

    .line 16
    iget-object p0, p0, LQ0/f$b;->a:LQ0/g;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LQ0/g;->c(Ljava/lang/Exception;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_1
    iget-object p0, p0, LQ0/f$b;->a:LQ0/g;

    .line 23
    .line 24
    invoke-virtual {p0}, LQ0/g;->b()V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method
