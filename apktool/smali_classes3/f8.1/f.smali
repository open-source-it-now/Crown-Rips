.class public final Lf8/f;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lf8/f;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "expo-dom-webview_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 16

    .line 1
    const-class v1, Lkotlin/Unit;

    const-class v2, Lexpo/modules/webview/ScrollToParam;

    const-class v3, Lexpo/modules/webview/DomWebViewSource;

    const-class v4, Ljava/lang/Boolean;

    const-class v5, Lexpo/modules/webview/DomWebView;

    const-class v6, Ljava/lang/String;

    .line 2
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ".ModuleDefinition"

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "["

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "ExpoModulesCore"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "] "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-static {v0}, Lz0/a;->b(Ljava/lang/String;)V

    .line 5
    :try_start_0
    new-instance v7, Lh7/d;

    move-object/from16 v0, p0

    invoke-direct {v7, v0}, Lh7/d;-><init>(Lh7/c;)V

    .line 6
    const-string v0, "ExpoDomWebViewModule"

    invoke-virtual {v7, v0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 7
    invoke-virtual {v7}, Lh7/a;->v()Ljava/util/Map;

    move-result-object v0

    sget-object v8, Lc7/e;->b:Lc7/e;

    new-instance v9, Lc7/a;

    new-instance v10, Lf8/f$n;

    invoke-direct {v10}, Lf8/f$n;-><init>()V

    invoke-direct {v9, v8, v10}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    invoke-interface {v0, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    const-string v8, "evalJsForWebViewAsync"

    .line 9
    invoke-virtual {v7}, Li7/f;->m()Lq7/W;

    move-result-object v9

    .line 10
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 11
    new-instance v10, Lkotlin/Pair;

    const-class v11, Ljava/lang/Integer;

    invoke-static {v11}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v11

    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_12

    .line 13
    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v11, 0x0

    if-eqz v0, :cond_0

    move-object v12, v0

    goto :goto_2

    .line 14
    :cond_0
    :try_start_1
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 15
    sget-object v0, Lh8/u;->b:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 16
    sget-object v12, Lf8/f$k;->a:Lf8/f$k;

    .line 17
    new-instance v13, Lr7/d;

    invoke-direct {v13, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 18
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_2
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 19
    :goto_0
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1

    move-object v0, v11

    :cond_1
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_2

    goto :goto_1

    .line 20
    :cond_2
    invoke-static {v10}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 21
    :goto_1
    new-instance v12, Lq7/b;

    invoke-direct {v12, v0, v9}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 22
    :goto_2
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 23
    new-instance v13, Lkotlin/Pair;

    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_12

    if-eqz v0, :cond_3

    goto :goto_5

    .line 25
    :cond_3
    :try_start_3
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 26
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 27
    sget-object v13, Lf8/f$l;->a:Lf8/f$l;

    .line 28
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 29
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    :try_start_4
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 30
    :goto_3
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_4

    move-object v0, v11

    :cond_4
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_5

    goto :goto_4

    .line 31
    :cond_5
    invoke-static {v6}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 32
    :goto_4
    new-instance v13, Lq7/b;

    invoke-direct {v13, v0, v9}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v13

    :goto_5
    filled-new-array {v12, v0}, [Lq7/b;

    move-result-object v0

    .line 33
    new-instance v9, Lf8/f$m;

    invoke-direct {v9}, Lf8/f$m;-><init>()V

    .line 34
    new-instance v12, Le7/s;

    invoke-direct {v12, v8, v0, v9}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 35
    invoke-virtual {v7}, Li7/f;->k()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v8, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_12

    const/4 v9, 0x0

    .line 37
    :try_start_5
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 38
    invoke-static {v5, v9, v11}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 39
    sget-object v12, Lf8/f$o;->a:Lf8/f$o;

    .line 40
    new-instance v13, Lr7/d;

    invoke-direct {v13, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 41
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_6

    :catchall_2
    move-exception v0

    :try_start_6
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 42
    :goto_6
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_6

    move-object v0, v11

    :cond_6
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_7

    goto :goto_7

    .line 43
    :cond_7
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 44
    :goto_7
    invoke-virtual {v7}, Li7/f;->m()Lq7/W;

    move-result-object v12

    .line 45
    new-instance v13, Lexpo/modules/kotlin/views/r;

    invoke-direct {v13, v8, v0, v12}, Lexpo/modules/kotlin/views/r;-><init>(Lkotlin/reflect/d;Lr7/d;Lq7/W;)V

    .line 46
    invoke-static {v13}, Ly7/b;->g(Lexpo/modules/kotlin/views/r;)V

    .line 47
    const-string v0, "onMessage"

    const-string v8, "onRenderProcessGone"

    filled-new-array {v0, v8}, [Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v13, v0}, Lexpo/modules/kotlin/views/r;->b([Ljava/lang/String;)V

    .line 48
    const-string v8, "source"

    sget-object v12, Lf8/f$b;->a:Lf8/f$b;

    .line 49
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 50
    new-instance v14, Lkotlin/Pair;

    invoke-static {v3}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v15

    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v14, v15, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_12

    if-eqz v0, :cond_8

    goto :goto_a

    .line 52
    :cond_8
    :try_start_7
    sget-object v0, Lexpo/modules/webview/DomWebViewSource$a;->b:Lh8/k;

    invoke-static {v3, v9, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 53
    sget-object v11, Lf8/f$A;->a:Lf8/f$A;

    .line 54
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 55
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    goto :goto_8

    :catchall_3
    move-exception v0

    :try_start_8
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 56
    :goto_8
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    const/4 v0, 0x0

    :cond_9
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_a

    goto :goto_9

    .line 57
    :cond_a
    invoke-static {v3}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 58
    :goto_9
    new-instance v3, Lq7/b;

    const/4 v11, 0x0

    invoke-direct {v3, v0, v11}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v3

    .line 59
    :goto_a
    new-instance v3, Lexpo/modules/kotlin/views/c;

    invoke-direct {v3, v8, v0, v12}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 60
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    const-string v3, "injectedJavaScript"

    sget-object v8, Lf8/f$c;->a:Lf8/f$c;

    .line 62
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 63
    new-instance v11, Lkotlin/Pair;

    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v11, v12, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_12

    if-eqz v0, :cond_b

    goto :goto_d

    .line 65
    :cond_b
    :try_start_9
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 66
    sget-object v11, Lf8/f$B;->a:Lf8/f$B;

    .line 67
    new-instance v12, Lr7/d;

    invoke-direct {v12, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 68
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    goto :goto_b

    :catchall_4
    move-exception v0

    :try_start_a
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 69
    :goto_b
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_c

    const/4 v0, 0x0

    :cond_c
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_d

    goto :goto_c

    .line 70
    :cond_d
    invoke-static {v6}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 71
    :goto_c
    new-instance v11, Lq7/b;

    const/4 v12, 0x0

    invoke-direct {v11, v0, v12}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v11

    .line 72
    :goto_d
    new-instance v11, Lexpo/modules/kotlin/views/c;

    invoke-direct {v11, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 73
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    const-string v3, "injectedJavaScriptBeforeContentLoaded"

    sget-object v8, Lf8/f$d;->a:Lf8/f$d;

    .line 75
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 76
    new-instance v11, Lkotlin/Pair;

    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v11, v12, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_12

    if-eqz v0, :cond_e

    goto :goto_10

    .line 78
    :cond_e
    :try_start_b
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 79
    sget-object v11, Lf8/f$C;->a:Lf8/f$C;

    .line 80
    new-instance v12, Lr7/d;

    invoke-direct {v12, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 81
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    goto :goto_e

    :catchall_5
    move-exception v0

    :try_start_c
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 82
    :goto_e
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_f

    const/4 v0, 0x0

    :cond_f
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_10

    goto :goto_f

    .line 83
    :cond_10
    invoke-static {v6}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 84
    :goto_f
    new-instance v11, Lq7/b;

    const/4 v12, 0x0

    invoke-direct {v11, v0, v12}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v11

    .line 85
    :goto_10
    new-instance v11, Lexpo/modules/kotlin/views/c;

    invoke-direct {v11, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 86
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    const-string v3, "injectedJavaScriptObject"

    sget-object v8, Lf8/f$e;->a:Lf8/f$e;

    .line 88
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 89
    new-instance v11, Lkotlin/Pair;

    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v11, v12, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_12

    if-eqz v0, :cond_11

    goto :goto_13

    .line 91
    :cond_11
    :try_start_d
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 92
    sget-object v11, Lf8/f$D;->a:Lf8/f$D;

    .line 93
    new-instance v12, Lr7/d;

    invoke-direct {v12, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 94
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    goto :goto_11

    :catchall_6
    move-exception v0

    :try_start_e
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 95
    :goto_11
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_12

    const/4 v0, 0x0

    :cond_12
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_13

    goto :goto_12

    .line 96
    :cond_13
    invoke-static {v6}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 97
    :goto_12
    new-instance v11, Lq7/b;

    const/4 v12, 0x0

    invoke-direct {v11, v0, v12}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v11

    .line 98
    :goto_13
    new-instance v11, Lexpo/modules/kotlin/views/c;

    invoke-direct {v11, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 99
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    const-string v3, "webviewDebuggingEnabled"

    sget-object v8, Lf8/f$f;->a:Lf8/f$f;

    .line 101
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 102
    new-instance v11, Lkotlin/Pair;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v11, v12, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_12

    .line 104
    sget-object v11, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eqz v0, :cond_14

    goto :goto_16

    .line 105
    :cond_14
    :try_start_f
    sget-object v0, Lh8/u;->n:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 106
    sget-object v12, Lf8/f$E;->a:Lf8/f$E;

    .line 107
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 108
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    goto :goto_14

    :catchall_7
    move-exception v0

    :try_start_10
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 109
    :goto_14
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_15

    const/4 v0, 0x0

    :cond_15
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_16

    goto :goto_15

    .line 110
    :cond_16
    invoke-static {v11}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 111
    :goto_15
    new-instance v12, Lq7/b;

    const/4 v14, 0x0

    invoke-direct {v12, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v12

    .line 112
    :goto_16
    new-instance v12, Lexpo/modules/kotlin/views/c;

    invoke-direct {v12, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 113
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    const-string v3, "useExpoModulesBridge"

    sget-object v8, Lf8/f$g;->a:Lf8/f$g;

    .line 115
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 116
    new-instance v12, Lkotlin/Pair;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v12, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 117
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_12

    if-eqz v0, :cond_17

    goto :goto_19

    .line 118
    :cond_17
    :try_start_11
    sget-object v0, Lh8/u;->n:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 119
    sget-object v12, Lf8/f$F;->a:Lf8/f$F;

    .line 120
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 121
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    goto :goto_17

    :catchall_8
    move-exception v0

    :try_start_12
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 122
    :goto_17
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_18

    const/4 v0, 0x0

    :cond_18
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_19

    goto :goto_18

    .line 123
    :cond_19
    invoke-static {v11}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 124
    :goto_18
    new-instance v12, Lq7/b;

    const/4 v14, 0x0

    invoke-direct {v12, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v12

    .line 125
    :goto_19
    new-instance v12, Lexpo/modules/kotlin/views/c;

    invoke-direct {v12, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 126
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    const-string v3, "mediaPlaybackRequiresUserAction"

    sget-object v8, Lf8/f$h;->a:Lf8/f$h;

    .line 128
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 129
    new-instance v12, Lkotlin/Pair;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v12, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_12

    if-eqz v0, :cond_1a

    goto :goto_1c

    .line 131
    :cond_1a
    :try_start_13
    sget-object v0, Lh8/u;->n:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 132
    sget-object v12, Lf8/f$G;->a:Lf8/f$G;

    .line 133
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 134
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    goto :goto_1a

    :catchall_9
    move-exception v0

    :try_start_14
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 135
    :goto_1a
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1b

    const/4 v0, 0x0

    :cond_1b
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_1c

    goto :goto_1b

    .line 136
    :cond_1c
    invoke-static {v11}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 137
    :goto_1b
    new-instance v12, Lq7/b;

    const/4 v14, 0x0

    invoke-direct {v12, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v12

    .line 138
    :goto_1c
    new-instance v12, Lexpo/modules/kotlin/views/c;

    invoke-direct {v12, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 139
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    const-string v3, "showsHorizontalScrollIndicator"

    sget-object v8, Lf8/f$i;->a:Lf8/f$i;

    .line 141
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 142
    new-instance v12, Lkotlin/Pair;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v12, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 143
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_12

    if-eqz v0, :cond_1d

    goto :goto_1f

    .line 144
    :cond_1d
    :try_start_15
    sget-object v0, Lh8/u;->n:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 145
    sget-object v12, Lf8/f$H;->a:Lf8/f$H;

    .line 146
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 147
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    goto :goto_1d

    :catchall_a
    move-exception v0

    :try_start_16
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 148
    :goto_1d
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1e

    const/4 v0, 0x0

    :cond_1e
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_1f

    goto :goto_1e

    .line 149
    :cond_1f
    invoke-static {v11}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 150
    :goto_1e
    new-instance v12, Lq7/b;

    const/4 v14, 0x0

    invoke-direct {v12, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v12

    .line 151
    :goto_1f
    new-instance v12, Lexpo/modules/kotlin/views/c;

    invoke-direct {v12, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 152
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    const-string v3, "showsVerticalScrollIndicator"

    sget-object v8, Lf8/f$j;->a:Lf8/f$j;

    .line 154
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 155
    new-instance v12, Lkotlin/Pair;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v12, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_12

    if-eqz v0, :cond_20

    goto :goto_22

    .line 157
    :cond_20
    :try_start_17
    sget-object v0, Lh8/u;->n:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 158
    sget-object v12, Lf8/f$I;->a:Lf8/f$I;

    .line 159
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 160
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    goto :goto_20

    :catchall_b
    move-exception v0

    :try_start_18
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 161
    :goto_20
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_21

    const/4 v0, 0x0

    :cond_21
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_22

    goto :goto_21

    .line 162
    :cond_22
    invoke-static {v11}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 163
    :goto_21
    new-instance v12, Lq7/b;

    const/4 v14, 0x0

    invoke-direct {v12, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v12

    .line 164
    :goto_22
    new-instance v12, Lexpo/modules/kotlin/views/c;

    invoke-direct {v12, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 165
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    const-string v3, "nestedScrollEnabled"

    sget-object v8, Lf8/f$a;->a:Lf8/f$a;

    .line 167
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 168
    new-instance v12, Lkotlin/Pair;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v4

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v12, v4, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 169
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_12

    if-eqz v0, :cond_23

    goto :goto_25

    .line 170
    :cond_23
    :try_start_19
    sget-object v0, Lh8/u;->n:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 171
    sget-object v4, Lf8/f$z;->a:Lf8/f$z;

    .line 172
    new-instance v12, Lr7/d;

    invoke-direct {v12, v0, v4}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 173
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    goto :goto_23

    :catchall_c
    move-exception v0

    :try_start_1a
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 174
    :goto_23
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_24

    const/4 v0, 0x0

    :cond_24
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_25

    goto :goto_24

    .line 175
    :cond_25
    invoke-static {v11}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 176
    :goto_24
    new-instance v4, Lq7/b;

    const/4 v14, 0x0

    invoke-direct {v4, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v4

    .line 177
    :goto_25
    new-instance v4, Lexpo/modules/kotlin/views/c;

    invoke-direct {v4, v3, v0, v8}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 178
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->h()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    const-string v3, "scrollTo"

    .line 180
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->g()Lq7/W;

    move-result-object v4

    .line 181
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 182
    new-instance v8, Lkotlin/Pair;

    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v8, v12, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 183
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_12

    if-eqz v0, :cond_26

    move-object v8, v0

    goto :goto_28

    :cond_26
    const/4 v14, 0x0

    .line 184
    :try_start_1b
    invoke-static {v5, v9, v14}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 185
    sget-object v8, Lf8/f$p;->a:Lf8/f$p;

    .line 186
    new-instance v12, Lr7/d;

    invoke-direct {v12, v0, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 187
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_d

    goto :goto_26

    :catchall_d
    move-exception v0

    :try_start_1c
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 188
    :goto_26
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_27

    const/4 v0, 0x0

    :cond_27
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_28

    goto :goto_27

    .line 189
    :cond_28
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 190
    :goto_27
    new-instance v8, Lq7/b;

    invoke-direct {v8, v0, v4}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 191
    :goto_28
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 192
    new-instance v12, Lkotlin/Pair;

    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v12, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 193
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_12

    if-eqz v0, :cond_29

    goto :goto_2b

    .line 194
    :cond_29
    :try_start_1d
    sget-object v0, Lexpo/modules/webview/ScrollToParam$a;->b:Lh8/k;

    invoke-static {v2, v9, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 195
    sget-object v12, Lf8/f$q;->a:Lf8/f$q;

    .line 196
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 197
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    goto :goto_29

    :catchall_e
    move-exception v0

    :try_start_1e
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 198
    :goto_29
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_2a

    const/4 v0, 0x0

    :cond_2a
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_2b

    goto :goto_2a

    .line 199
    :cond_2b
    invoke-static {v2}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 200
    :goto_2a
    new-instance v2, Lq7/b;

    invoke-direct {v2, v0, v4}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v2

    :goto_2b
    filled-new-array {v8, v0}, [Lq7/b;

    move-result-object v0

    .line 201
    new-instance v2, Lf8/f$r;

    invoke-direct {v2}, Lf8/f$r;-><init>()V

    .line 202
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_12

    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v12, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    if-eqz v4, :cond_2c

    .line 203
    :try_start_1f
    new-instance v4, Le7/l;

    invoke-direct {v4, v3, v0, v2}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2c

    .line 204
    :cond_2c
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2d

    .line 205
    new-instance v4, Le7/h;

    invoke-direct {v4, v3, v0, v2}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2c

    .line 206
    :cond_2d
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2e

    .line 207
    new-instance v4, Le7/i;

    invoke-direct {v4, v3, v0, v2}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2c

    .line 208
    :cond_2e
    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2f

    .line 209
    new-instance v4, Le7/j;

    invoke-direct {v4, v3, v0, v2}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2c

    .line 210
    :cond_2f
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_30

    .line 211
    new-instance v4, Le7/n;

    invoke-direct {v4, v3, v0, v2}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2c

    .line 212
    :cond_30
    new-instance v4, Le7/s;

    invoke-direct {v4, v3, v0, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 213
    :goto_2c
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->f()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    const-string v2, "injectJavaScript"

    .line 215
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->g()Lq7/W;

    move-result-object v3

    .line 216
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 217
    new-instance v4, Lkotlin/Pair;

    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v4, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 218
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_12

    if-eqz v0, :cond_31

    move-object v4, v0

    goto :goto_2f

    :cond_31
    const/4 v14, 0x0

    .line 219
    :try_start_20
    invoke-static {v5, v9, v14}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 220
    sget-object v4, Lf8/f$s;->a:Lf8/f$s;

    .line 221
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v4}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 222
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_f

    goto :goto_2d

    :catchall_f
    move-exception v0

    :try_start_21
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 223
    :goto_2d
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_32

    const/4 v0, 0x0

    :cond_32
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_33

    goto :goto_2e

    .line 224
    :cond_33
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 225
    :goto_2e
    new-instance v4, Lq7/b;

    invoke-direct {v4, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 226
    :goto_2f
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 227
    new-instance v14, Lkotlin/Pair;

    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v15

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v14, v15, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 228
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_12

    if-eqz v0, :cond_34

    goto :goto_32

    .line 229
    :cond_34
    :try_start_22
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 230
    sget-object v9, Lf8/f$t;->a:Lf8/f$t;

    .line 231
    new-instance v14, Lr7/d;

    invoke-direct {v14, v0, v9}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 232
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_10

    goto :goto_30

    :catchall_10
    move-exception v0

    :try_start_23
    sget-object v9, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 233
    :goto_30
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_35

    const/4 v0, 0x0

    :cond_35
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_36

    goto :goto_31

    .line 234
    :cond_36
    invoke-static {v6}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 235
    :goto_31
    new-instance v9, Lq7/b;

    invoke-direct {v9, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v9

    :goto_32
    filled-new-array {v4, v0}, [Lq7/b;

    move-result-object v0

    .line 236
    new-instance v3, Lf8/f$u;

    invoke-direct {v3}, Lf8/f$u;-><init>()V

    .line 237
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_37

    .line 238
    new-instance v4, Le7/l;

    invoke-direct {v4, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_33

    .line 239
    :cond_37
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_38

    .line 240
    new-instance v4, Le7/h;

    invoke-direct {v4, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_33

    .line 241
    :cond_38
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_39

    .line 242
    new-instance v4, Le7/i;

    invoke-direct {v4, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_33

    .line 243
    :cond_39
    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3a

    .line 244
    new-instance v4, Le7/j;

    invoke-direct {v4, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_33

    .line 245
    :cond_3a
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3b

    .line 246
    new-instance v4, Le7/n;

    invoke-direct {v4, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_33

    .line 247
    :cond_3b
    new-instance v4, Le7/s;

    invoke-direct {v4, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 248
    :goto_33
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->f()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    const-string v2, "reload"

    .line 250
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 251
    new-instance v3, Lkotlin/Pair;

    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v4

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v3, v4, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 252
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_12

    if-eqz v0, :cond_3c

    goto :goto_36

    :cond_3c
    const/4 v3, 0x0

    const/4 v14, 0x0

    .line 253
    :try_start_24
    invoke-static {v5, v3, v14}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 254
    sget-object v3, Lf8/f$v;->a:Lf8/f$v;

    .line 255
    new-instance v4, Lr7/d;

    invoke-direct {v4, v0, v3}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 256
    invoke-static {v4}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_11

    goto :goto_34

    :catchall_11
    move-exception v0

    :try_start_25
    sget-object v3, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 257
    :goto_34
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3d

    const/4 v0, 0x0

    :cond_3d
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_3e

    goto :goto_35

    .line 258
    :cond_3e
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 259
    :goto_35
    new-instance v3, Lq7/b;

    const/4 v14, 0x0

    invoke-direct {v3, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v3

    :goto_36
    filled-new-array {v0}, [Lq7/b;

    move-result-object v0

    .line 260
    new-instance v3, Lf8/f$w;

    invoke-direct {v3}, Lf8/f$w;-><init>()V

    .line 261
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3f

    .line 262
    new-instance v1, Le7/l;

    invoke-direct {v1, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_37

    .line 263
    :cond_3f
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_40

    .line 264
    new-instance v1, Le7/h;

    invoke-direct {v1, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_37

    .line 265
    :cond_40
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_41

    .line 266
    new-instance v1, Le7/i;

    invoke-direct {v1, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_37

    .line 267
    :cond_41
    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_42

    .line 268
    new-instance v1, Le7/j;

    invoke-direct {v1, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_37

    .line 269
    :cond_42
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_43

    .line 270
    new-instance v1, Le7/n;

    invoke-direct {v1, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_37

    .line 271
    :cond_43
    new-instance v1, Le7/s;

    invoke-direct {v1, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 272
    :goto_37
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->f()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    new-instance v0, Lf8/f$y;

    invoke-direct {v0}, Lf8/f$y;-><init>()V

    invoke-virtual {v13, v0}, Lexpo/modules/kotlin/views/r;->k(Lkotlin/jvm/functions/Function1;)V

    .line 274
    new-instance v0, Lf8/f$x;

    invoke-direct {v0}, Lf8/f$x;-><init>()V

    invoke-virtual {v13, v0}, Lexpo/modules/kotlin/views/r;->j(Lkotlin/jvm/functions/Function1;)V

    .line 275
    invoke-virtual {v13}, Lexpo/modules/kotlin/views/r;->c()Lexpo/modules/kotlin/views/t;

    move-result-object v0

    invoke-virtual {v7, v0}, Lh7/a;->x(Lexpo/modules/kotlin/views/t;)V

    .line 276
    invoke-virtual {v7}, Lh7/a;->t()Lh7/e;

    move-result-object v0
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_12

    .line 277
    invoke-static {}, Lz0/a;->d()V

    return-object v0

    :catchall_12
    move-exception v0

    invoke-static {}, Lz0/a;->d()V

    throw v0
.end method
