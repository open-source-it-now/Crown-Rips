.class public final synthetic LS0/r;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS0/P;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS0/r;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LS0/r;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onResult(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LS0/r;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, LS0/r;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    check-cast p1, LS0/k;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, LS0/u;->i(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicBoolean;LS0/k;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
