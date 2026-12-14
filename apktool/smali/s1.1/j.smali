.class public final synthetic Ls1/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ls1/l;

.field public final synthetic b:Ls1/u$b;

.field public final synthetic c:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Ls1/l;Ls1/u$b;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls1/j;->a:Ls1/l;

    .line 5
    .line 6
    iput-object p2, p0, Ls1/j;->b:Ls1/u$b;

    .line 7
    .line 8
    iput-object p3, p0, Ls1/j;->c:Ljava/lang/Runnable;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls1/j;->a:Ls1/l;

    .line 2
    .line 3
    iget-object v1, p0, Ls1/j;->b:Ls1/u$b;

    .line 4
    .line 5
    iget-object p0, p0, Ls1/j;->c:Ljava/lang/Runnable;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Ls1/l;->b(Ls1/l;Ls1/u$b;Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
