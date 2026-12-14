.class public final La8/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:La8/a;

.field private final b:La8/c;

.field private final c:La8/e;


# direct methods
.method public constructor <init>(La8/a;La8/c;La8/e;)V
    .locals 1

    .line 1
    const-string v0, "launcherSelectionPolicy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "loaderSelectionPolicy"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "reaperSelectionPolicy"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, La8/h;->a:La8/a;

    .line 20
    .line 21
    iput-object p2, p0, La8/h;->b:La8/c;

    .line 22
    .line 23
    iput-object p3, p0, La8/h;->c:La8/e;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;Lorg/json/JSONObject;)LQ7/d;
    .locals 1

    .line 1
    const-string v0, "updates"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, La8/h;->a:La8/a;

    .line 7
    .line 8
    invoke-interface {p0, p1, p2}, La8/a;->a(Ljava/util/List;Lorg/json/JSONObject;)LQ7/d;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final b(Ljava/util/List;LQ7/d;Lorg/json/JSONObject;)Ljava/util/List;
    .locals 1

    .line 1
    const-string v0, "updates"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "launchedUpdate"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, La8/h;->c:La8/e;

    .line 12
    .line 13
    invoke-interface {p0, p1, p2, p3}, La8/e;->a(Ljava/util/List;LQ7/d;Lorg/json/JSONObject;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final c(LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z
    .locals 0

    .line 1
    iget-object p0, p0, La8/h;->b:La8/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, La8/c;->a(LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d(LV7/w$c;LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z
    .locals 1

    .line 1
    const-string v0, "directive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "embeddedUpdate"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, La8/h;->b:La8/c;

    .line 12
    .line 13
    invoke-interface {p0, p1, p2, p3, p4}, La8/c;->b(LV7/w$c;LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method
