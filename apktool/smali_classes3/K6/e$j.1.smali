.class public final LK6/e$j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK6/e;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LK6/e;


# direct methods
.method public constructor <init>(LK6/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK6/e$j;->a:LK6/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LK6/e$j;->a:LK6/e;

    .line 2
    .line 3
    invoke-static {v0}, LK6/e;->s(LK6/e;)LV3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lokhttp3/JavaNetCookieJar;

    .line 8
    .line 9
    iget-object p0, p0, LK6/e$j;->a:LK6/e;

    .line 10
    .line 11
    invoke-static {p0}, LK6/e;->r(LK6/e;)LV3/d;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v1, p0}, Lokhttp3/JavaNetCookieJar;-><init>(Ljava/net/CookieHandler;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, LV3/a;->b(Lokhttp3/CookieJar;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LK6/e$j;->a()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method
