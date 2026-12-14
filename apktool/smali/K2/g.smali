.class public final synthetic LK2/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:LK2/j;

.field public final synthetic c:LB1/d;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LK2/j;LB1/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK2/g;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LK2/g;->b:LK2/j;

    .line 7
    .line 8
    iput-object p3, p0, LK2/g;->c:LB1/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LK2/g;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LK2/g;->b:LK2/j;

    .line 4
    .line 5
    iget-object p0, p0, LK2/g;->c:LB1/d;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, LK2/j;->b(Ljava/lang/Object;LK2/j;LB1/d;)Ljava/lang/Void;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
