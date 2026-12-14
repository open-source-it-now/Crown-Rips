.class LQ0/f$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LQ0/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ0/f;->f(LQ0/d;Ljava/util/concurrent/Executor;LQ0/c;)LQ0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LQ0/g;

.field final synthetic b:LQ0/d;

.field final synthetic c:Ljava/util/concurrent/Executor;

.field final synthetic d:LQ0/f;


# direct methods
.method constructor <init>(LQ0/f;LQ0/g;LQ0/d;Ljava/util/concurrent/Executor;LQ0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ0/f$a;->d:LQ0/f;

    .line 2
    .line 3
    iput-object p2, p0, LQ0/f$a;->a:LQ0/g;

    .line 4
    .line 5
    iput-object p3, p0, LQ0/f$a;->b:LQ0/d;

    .line 6
    .line 7
    iput-object p4, p0, LQ0/f$a;->c:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LQ0/f;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LQ0/f$a;->b(LQ0/f;)Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public b(LQ0/f;)Ljava/lang/Void;
    .locals 3

    .line 1
    iget-object v0, p0, LQ0/f$a;->a:LQ0/g;

    .line 2
    .line 3
    iget-object v1, p0, LQ0/f$a;->b:LQ0/d;

    .line 4
    .line 5
    iget-object p0, p0, LQ0/f$a;->c:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v0, v1, p1, p0, v2}, LQ0/f;->a(LQ0/g;LQ0/d;LQ0/f;Ljava/util/concurrent/Executor;LQ0/c;)V

    .line 9
    .line 10
    .line 11
    return-object v2
.end method
