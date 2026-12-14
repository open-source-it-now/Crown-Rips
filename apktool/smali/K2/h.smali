.class public final synthetic LK2/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:LK2/j;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LK2/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK2/h;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LK2/h;->b:LK2/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LK2/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object p0, p0, LK2/h;->b:LK2/j;

    .line 4
    .line 5
    invoke-static {v0, p0}, LK2/j;->d(Ljava/lang/Object;LK2/j;)Ljava/lang/Void;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
