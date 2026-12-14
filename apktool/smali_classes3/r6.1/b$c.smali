.class final Lr6/b$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr6/b;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:D

.field final synthetic b:LV6/s;

.field final synthetic c:Lr6/b;


# direct methods
.method constructor <init>(DLV6/s;Lr6/b;)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lr6/b$c;->a:D

    .line 2
    .line 3
    iput-object p3, p0, Lr6/b$c;->b:LV6/s;

    .line 4
    .line 5
    iput-object p4, p0, Lr6/b$c;->c:Lr6/b;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lk5/a;)V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    long-to-double v0, v0

    .line 6
    iget-wide v2, p0, Lr6/b$c;->a:D

    .line 7
    .line 8
    cmpl-double v0, v0, v2

    .line 9
    .line 10
    const-string v1, "unavailable"

    .line 11
    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lr6/b$c;->b:LV6/s;

    .line 15
    .line 16
    invoke-interface {p0, v1}, LV6/s;->resolve(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lr6/b$c;->c:Lr6/b;

    .line 21
    .line 22
    invoke-virtual {v0}, Lh7/c;->a()LV6/d;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, LV6/d;->a()Landroid/app/Activity;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v2, p0, Lr6/b$c;->b:LV6/s;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object p0, p0, Lr6/b$c;->c:Lr6/b;

    .line 42
    .line 43
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p0, p1, v0}, Lr6/b;->q(Lr6/b;Lk5/a;Landroid/app/Activity;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_2
    :goto_0
    invoke-interface {v2, v1}, LV6/s;->resolve(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk5/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lr6/b$c;->a(Lk5/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method
