.class public final Lq0/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lu0/h;
.implements Lq0/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq0/d$a;,
        Lq0/d$b;,
        Lq0/d$c;
    }
.end annotation


# instance fields
.field private final a:Lu0/h;

.field public final b:Lq0/c;

.field private final c:Lq0/d$a;


# direct methods
.method public constructor <init>(Lu0/h;Lq0/c;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "autoCloser"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lq0/d;->a:Lu0/h;

    .line 15
    .line 16
    iput-object p2, p0, Lq0/d;->b:Lq0/c;

    .line 17
    .line 18
    invoke-virtual {p0}, Lq0/d;->c()Lu0/h;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p2, p1}, Lq0/c;->k(Lu0/h;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lq0/d$a;

    .line 26
    .line 27
    invoke-direct {p1, p2}, Lq0/d$a;-><init>(Lq0/c;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lq0/d;->c:Lq0/d$a;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public D0()Lu0/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/d;->c:Lq0/d$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/d$a;->c()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lq0/d;->c:Lq0/d$a;

    .line 7
    .line 8
    return-object p0
.end method

.method public c()Lu0/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/d;->a:Lu0/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/d;->c:Lq0/d$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lq0/d$a;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/d;->a:Lu0/h;

    .line 2
    .line 3
    invoke-interface {p0}, Lu0/h;->getDatabaseName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/d;->a:Lu0/h;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lu0/h;->setWriteAheadLoggingEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
