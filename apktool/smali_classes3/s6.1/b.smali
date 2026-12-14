.class public final synthetic Ls6/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Ls6/b;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    iget-wide v0, p0, Ls6/b;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1}, Ls6/d;->a(JLjava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
