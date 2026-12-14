.class final LN6/k$k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LN6/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN6/k;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:LN6/b;


# direct methods
.method constructor <init>(LN6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/k$k;->a:LN6/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lokhttp3/RequestBody;)Lokhttp3/RequestBody;
    .locals 1

    .line 1
    const-string v0, "requestBody"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LN6/a;

    .line 7
    .line 8
    iget-object p0, p0, LN6/k$k;->a:LN6/b;

    .line 9
    .line 10
    invoke-direct {v0, p1, p0}, LN6/a;-><init>(Lokhttp3/RequestBody;LN6/b;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
