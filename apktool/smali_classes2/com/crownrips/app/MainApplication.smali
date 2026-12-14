.class public Lcom/crownrips/app/MainApplication;
.super Landroid/app/Application;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/u;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\u000b8VX\u0096\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/crownrips/app/MainApplication;",
        "Landroid/app/Application;",
        "Lcom/facebook/react/u;",
        "<init>",
        "()V",
        "",
        "onCreate",
        "Landroid/content/res/Configuration;",
        "newConfig",
        "onConfigurationChanged",
        "(Landroid/content/res/Configuration;)V",
        "Lcom/facebook/react/x;",
        "a",
        "Lkotlin/Lazy;",
        "()Lcom/facebook/react/x;",
        "reactHost",
        "app_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lh1/a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lh1/a;-><init>(Lcom/crownrips/app/MainApplication;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/crownrips/app/MainApplication;->a:Lkotlin/Lazy;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic c(Lcom/crownrips/app/MainApplication;)Lcom/facebook/react/x;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/crownrips/app/MainApplication;->d(Lcom/crownrips/app/MainApplication;)Lcom/facebook/react/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Lcom/crownrips/app/MainApplication;)Lcom/facebook/react/x;
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getApplicationContext(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/facebook/react/i;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/facebook/react/i;-><init>(Landroid/app/Application;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/facebook/react/i;->a()Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string p0, "apply(...)"

    .line 20
    .line 21
    invoke-static {v1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/16 v8, 0xfc

    .line 25
    .line 26
    const/4 v9, 0x0

    .line 27
    const/4 v2, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-static/range {v0 .. v9}, Lu6/h;->b(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/runtime/JSRuntimeFactory;ZLcom/facebook/react/runtime/BindingsInstaller;ILjava/lang/Object;)Lcom/facebook/react/x;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method


# virtual methods
.method public a()Lcom/facebook/react/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/crownrips/app/MainApplication;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/react/x;

    .line 8
    .line 9
    return-object p0
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    const-string v0, "newConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, p1}, Lu6/a;->c(Landroid/app/Application;Landroid/content/res/Configuration;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onCreate()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/facebook/react/defaults/a;->a:Lcom/facebook/react/defaults/a;

    .line 5
    .line 6
    :try_start_0
    const-string v1, "stable"

    .line 7
    .line 8
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "toUpperCase(...)"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Lt3/d;->valueOf(Ljava/lang/String;)Lt3/d;

    .line 20
    .line 21
    .line 22
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    sget-object v1, Lt3/d;->c:Lt3/d;

    .line 25
    .line 26
    :goto_0
    invoke-virtual {v0, v1}, Lcom/facebook/react/defaults/a;->e(Lt3/d;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/facebook/react/J;->a(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lj6/d;->f()V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lj6/b;->g()Lj6/b$e;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "WzEsIjY0MDFmMzk1NDcxNzQ5ODA4YzJlYzljYjMzOWYyMjFjIiwibW9iaWxlLWNvbmZpZ3VyYXRpb24uMS4wLjAiXQ=="

    .line 40
    .line 41
    invoke-interface {v0, v1}, Lj6/b$e;->a(Ljava/lang/String;)Lj6/b$d;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "WzEsInVzLWVhc3QtMSIsIjkyZDRiNWRmLWE4OWMtNDE3ZS04YWFiLTZkMWZjMWIzN2JlMSIsImYwZGxXaXJTQjBkYTBWUGVubFRQeFBYRXFkNnlIWXJDT04veCJd"

    .line 46
    .line 47
    invoke-interface {v0, v1}, Lj6/b$d;->c(Ljava/lang/String;)Lj6/b$b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-interface {v0, v1}, Lj6/b$b;->e(Z)Lj6/b$c;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v1, LU5/f$d;->a:LU5/f$d;

    .line 57
    .line 58
    invoke-interface {v0, v1}, Lj6/b$c;->d(LU5/f$d;)Lj6/b$c;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget v1, Lh1/b;->a:I

    .line 63
    .line 64
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-interface {v0, v1}, Lj6/b$c;->b(Ljava/lang/Integer;)Lj6/b$c;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {v0}, Lj6/b$c;->build()Lj6/b;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {v0, v1}, Lj6/i;->d(Lj6/b;Landroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0}, Landroidx/core/app/n;->d(Landroid/content/Context;)Landroidx/core/app/n;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    new-instance v1, Landroidx/core/app/j$c;

    .line 88
    .line 89
    const-string v2, "sunrise"

    .line 90
    .line 91
    const/4 v3, 0x3

    .line 92
    invoke-direct {v1, v2, v3}, Landroidx/core/app/j$c;-><init>(Ljava/lang/String;I)V

    .line 93
    .line 94
    .line 95
    const-string v2, "Promotions"

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Landroidx/core/app/j$c;->b(Ljava/lang/CharSequence;)Landroidx/core/app/j$c;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1}, Landroidx/core/app/j$c;->a()Landroidx/core/app/j;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0, v1}, Landroidx/core/app/n;->c(Landroidx/core/app/j;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p0}, Lu6/a;->b(Landroid/app/Application;)V

    .line 109
    .line 110
    .line 111
    return-void
.end method
