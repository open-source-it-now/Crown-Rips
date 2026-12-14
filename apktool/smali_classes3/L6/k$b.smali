.class final LL6/k$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL6/k;->c(Lokhttp3/Request;Ljava/lang/String;LL6/e;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lokhttp3/Call;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:LL6/e;


# direct methods
.method constructor <init>(Lokhttp3/Call;Ljava/lang/String;LL6/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL6/k$b;->a:Lokhttp3/Call;

    .line 2
    .line 3
    iput-object p2, p0, LL6/k$b;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LL6/k$b;->c:LL6/e;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, LL6/k$b;->a:Lokhttp3/Call;

    .line 2
    .line 3
    invoke-interface {p1}, Lokhttp3/Call;->cancel()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LL6/k$b;->b:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, LL6/k$b;->c:LL6/e;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LL6/e;->b(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LL6/k$b;->a(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method
