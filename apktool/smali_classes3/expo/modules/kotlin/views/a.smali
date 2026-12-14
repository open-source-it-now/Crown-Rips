.class public abstract Lexpo/modules/kotlin/views/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lq7/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lq7/b;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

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
    iput-object p1, p0, Lexpo/modules/kotlin/views/a;->a:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, Lexpo/modules/kotlin/views/a;->b:Lq7/b;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/kotlin/views/a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lq7/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/kotlin/views/a;->b:Lq7/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract c()Z
.end method

.method public abstract d(Lcom/facebook/react/bridge/Dynamic;Landroid/view/View;LV6/d;)V
.end method

.method public abstract e(Ljava/lang/Object;Landroid/view/View;LV6/d;)V
.end method
