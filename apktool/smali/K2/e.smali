.class public final synthetic LK2/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:LK2/j;

.field public final synthetic c:LB1/d;

.field public final synthetic d:LR2/k;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LK2/j;LB1/d;LR2/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK2/e;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LK2/e;->b:LK2/j;

    .line 7
    .line 8
    iput-object p3, p0, LK2/e;->c:LB1/d;

    .line 9
    .line 10
    iput-object p4, p0, LK2/e;->d:LR2/k;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LK2/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LK2/e;->b:LK2/j;

    .line 4
    .line 5
    iget-object v2, p0, LK2/e;->c:LB1/d;

    .line 6
    .line 7
    iget-object p0, p0, LK2/e;->d:LR2/k;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0}, LK2/j;->c(Ljava/lang/Object;LK2/j;LB1/d;LR2/k;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
