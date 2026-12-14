.class LJ/k$c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/k$c;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LM/a;

.field final synthetic b:Ljava/lang/Object;

.field final synthetic c:LJ/k$c;


# direct methods
.method constructor <init>(LJ/k$c;LM/a;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/k$c$a;->c:LJ/k$c;

    .line 2
    .line 3
    iput-object p2, p0, LJ/k$c$a;->a:LM/a;

    .line 4
    .line 5
    iput-object p3, p0, LJ/k$c$a;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget-object v0, p0, LJ/k$c$a;->a:LM/a;

    .line 2
    .line 3
    iget-object p0, p0, LJ/k$c$a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0, p0}, LM/a;->accept(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
