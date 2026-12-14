.class public abstract Lk7/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lq7/W;

.field private final b:Lr7/d;

.field private final c:LY6/e;


# direct methods
.method public constructor <init>(Lq7/W;Lr7/d;)V
    .locals 1

    .line 1
    const-string v0, "converterProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeDescriptor"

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
    iput-object p1, p0, Lk7/f;->a:Lq7/W;

    .line 15
    .line 16
    iput-object p2, p0, Lk7/f;->b:Lr7/d;

    .line 17
    .line 18
    new-instance p1, LY6/e;

    .line 19
    .line 20
    invoke-direct {p1}, LY6/e;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lk7/f;->c:LY6/e;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/util/Map;LV6/d;Z)Lk7/e;
.end method

.method public abstract b(Lcom/facebook/react/bridge/ReadableMap;LV6/d;Z)Lk7/e;
.end method

.method protected final c(Lkotlin/reflect/d;)LY6/a;
    .locals 1

    .line 1
    const-string v0, "clazz"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lk7/f;->c:LY6/e;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LY6/e;->d(Lkotlin/reflect/d;)LY6/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method protected final d()Lr7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lk7/f;->b:Lr7/d;

    .line 2
    .line 3
    return-object p0
.end method
