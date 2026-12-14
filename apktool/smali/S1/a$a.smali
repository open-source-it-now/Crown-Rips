.class LS1/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS1/a;->k(LS1/e;Ljava/util/concurrent/Executor;ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:LS1/e;

.field final synthetic c:Z

.field final synthetic d:LS1/a;


# direct methods
.method constructor <init>(LS1/a;ZLS1/e;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/a$a;->d:LS1/a;

    .line 2
    .line 3
    iput-boolean p2, p0, LS1/a$a;->a:Z

    .line 4
    .line 5
    iput-object p3, p0, LS1/a$a;->b:LS1/e;

    .line 6
    .line 7
    iput-boolean p4, p0, LS1/a$a;->c:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LS1/a$a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LS1/a$a;->b:LS1/e;

    .line 6
    .line 7
    iget-object p0, p0, LS1/a$a;->d:LS1/a;

    .line 8
    .line 9
    invoke-interface {v0, p0}, LS1/e;->c(LS1/c;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v0, p0, LS1/a$a;->c:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, LS1/a$a;->b:LS1/e;

    .line 18
    .line 19
    iget-object p0, p0, LS1/a$a;->d:LS1/a;

    .line 20
    .line 21
    invoke-interface {v0, p0}, LS1/e;->b(LS1/c;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v0, p0, LS1/a$a;->b:LS1/e;

    .line 26
    .line 27
    iget-object p0, p0, LS1/a$a;->d:LS1/a;

    .line 28
    .line 29
    invoke-interface {v0, p0}, LS1/e;->a(LS1/c;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
