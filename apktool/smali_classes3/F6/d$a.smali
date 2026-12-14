.class public final LF6/d$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LF6/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF6/d;->g(Lkotlin/jvm/functions/Function1;)LF6/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:J

.field final synthetic b:LF6/d;

.field final synthetic c:Lkotlin/jvm/functions/Function1;


# direct methods
.method constructor <init>(JLF6/d;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iput-wide p1, p0, LF6/d$a;->a:J

    .line 2
    .line 3
    iput-object p3, p0, LF6/d$a;->b:LF6/d;

    .line 4
    .line 5
    iput-object p4, p0, LF6/d$a;->c:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()J
    .locals 8

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, LF6/d$a;->a:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    iget-object v2, p0, LF6/d$a;->b:LF6/d;

    .line 9
    .line 10
    sget-object v3, LF6/c;->d:LF6/c;

    .line 11
    .line 12
    iget-object p0, p0, LF6/d$a;->c:Lkotlin/jvm/functions/Function1;

    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-interface {p0, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    move-object v4, p0

    .line 23
    check-cast v4, Ljava/lang/String;

    .line 24
    .line 25
    const/4 v6, 0x4

    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static/range {v2 .. v7}, LF6/d;->f(LF6/d;LF6/c;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, LO9/b;->d:LO9/b;

    .line 32
    .line 33
    invoke-static {v0, v1, p0}, Lkotlin/time/b;->k(JLO9/b;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    return-wide v0
.end method
