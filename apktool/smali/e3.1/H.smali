.class public final synthetic Le3/H;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Le3/I;

.field public final synthetic b:Ljava/util/concurrent/Callable;


# direct methods
.method public synthetic constructor <init>(Le3/I;Ljava/util/concurrent/Callable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le3/H;->a:Le3/I;

    .line 5
    .line 6
    iput-object p2, p0, Le3/H;->b:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/H;->a:Le3/I;

    .line 2
    .line 3
    iget-object p0, p0, Le3/H;->b:Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    invoke-static {v0, p0}, Le3/I;->a(Le3/I;Ljava/util/concurrent/Callable;)Ljava/lang/Void;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
