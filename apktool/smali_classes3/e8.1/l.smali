.class public final Le8/l;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u00020\t2\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0000@\u0000X\u0080.\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00188\u0000@\u0000X\u0080.\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010!\u00a8\u0006#"
    }
    d2 = {
        "Le8/l;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lexpo/modules/webbrowser/OpenBrowserOptions;",
        "options",
        "Landroidx/browser/customtabs/d;",
        "p",
        "(Lexpo/modules/webbrowser/OpenBrowserOptions;)Landroidx/browser/customtabs/d;",
        "",
        "packageName",
        "t",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Le8/a;",
        "d",
        "Le8/a;",
        "s",
        "()Le8/a;",
        "v",
        "(Le8/a;)V",
        "customTabsResolver",
        "Le8/f;",
        "Le8/f;",
        "q",
        "()Le8/f;",
        "u",
        "(Le8/f;)V",
        "connectionHelper",
        "Landroid/content/Context;",
        "r",
        "()Landroid/content/Context;",
        "context",
        "expo-web-browser_release"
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
.field public d:Le8/a;

.field public e:Le8/f;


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

.method public static final synthetic m(Le8/l;Lexpo/modules/webbrowser/OpenBrowserOptions;)Landroidx/browser/customtabs/d;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Le8/l;->p(Lexpo/modules/webbrowser/OpenBrowserOptions;)Landroidx/browser/customtabs/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(Le8/l;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Le8/l;->r()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(Le8/l;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Le8/l;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final p(Lexpo/modules/webbrowser/OpenBrowserOptions;)Landroidx/browser/customtabs/d;
    .locals 3

    .line 1
    new-instance p0, Landroidx/browser/customtabs/d$b;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/browser/customtabs/d$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getToolbarColor()Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "build(...)"

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v2, Landroidx/browser/customtabs/a$a;

    .line 15
    .line 16
    invoke-direct {v2}, Landroidx/browser/customtabs/a$a;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {v2, v0}, Landroidx/browser/customtabs/a$a;->b(I)Landroidx/browser/customtabs/a$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroidx/browser/customtabs/a$a;->a()Landroidx/browser/customtabs/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroidx/browser/customtabs/d$b;->c(Landroidx/browser/customtabs/a;)Landroidx/browser/customtabs/d$b;

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getSecondaryToolbarColor()Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    new-instance v2, Landroidx/browser/customtabs/a$a;

    .line 44
    .line 45
    invoke-direct {v2}, Landroidx/browser/customtabs/a$a;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {v2, v0}, Landroidx/browser/customtabs/a$a;->b(I)Landroidx/browser/customtabs/a$a;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Landroidx/browser/customtabs/a$a;->a()Landroidx/browser/customtabs/a;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/browser/customtabs/d$b;->c(Landroidx/browser/customtabs/a;)Landroidx/browser/customtabs/d$b;

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getShowTitle()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-virtual {p0, v0}, Landroidx/browser/customtabs/d$b;->g(Z)Landroidx/browser/customtabs/d$b;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getEnableDefaultShareMenuItem()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    const/4 v0, 0x1

    .line 80
    invoke-virtual {p0, v0}, Landroidx/browser/customtabs/d$b;->f(I)Landroidx/browser/customtabs/d$b;

    .line 81
    .line 82
    .line 83
    :cond_2
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getEnableBarCollapsing()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-virtual {p0, v0}, Landroidx/browser/customtabs/d$b;->h(Z)Landroidx/browser/customtabs/d$b;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Landroidx/browser/customtabs/d$b;->a()Landroidx/browser/customtabs/d;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getBrowserPackage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_3

    .line 106
    .line 107
    iget-object v0, p0, Landroidx/browser/customtabs/d;->a:Landroid/content/Intent;

    .line 108
    .line 109
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 110
    .line 111
    .line 112
    :cond_3
    return-object p0
.end method

.method private final r()Landroid/content/Context;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lh7/c;->a()LV6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LV6/d;->z()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ld7/j;

    .line 13
    .line 14
    invoke-direct {p0}, Ld7/j;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method private final t(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-lez v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p1, v0

    .line 12
    :goto_0
    if-nez p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Le8/l;->s()Le8/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0, v0}, Le8/a;->g(Ljava/util/List;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1
    :try_end_0
    .catch Le8/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_1

    .line 23
    :catch_0
    new-instance p0, Le8/i;

    .line 24
    .line 25
    invoke-direct {p0}, Le8/i;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    :goto_1
    if-eqz p1, :cond_3

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-lez p0, :cond_2

    .line 36
    .line 37
    move-object v0, p1

    .line 38
    :cond_2
    if-eqz v0, :cond_3

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_3
    new-instance p0, Le8/i;

    .line 42
    .line 43
    invoke-direct {p0}, Le8/i;-><init>()V

    .line 44
    .line 45
    .line 46
    throw p0
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-class v2, LV6/s;

    .line 4
    .line 5
    const-class v3, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 6
    .line 7
    const-class v4, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v5, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ".ModuleDefinition"

    .line 22
    .line 23
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v5, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v6, "["

    .line 36
    .line 37
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v6, "ExpoModulesCore"

    .line 41
    .line 42
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v6, "] "

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Lz0/a;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :try_start_0
    new-instance v5, Lh7/d;

    .line 61
    .line 62
    invoke-direct {v5, v1}, Lh7/d;-><init>(Lh7/c;)V

    .line 63
    .line 64
    .line 65
    const-string v0, "ExpoWebBrowser"

    .line 66
    .line 67
    invoke-virtual {v5, v0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v5}, Lh7/a;->v()Ljava/util/Map;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    sget-object v6, Lc7/e;->a:Lc7/e;

    .line 75
    .line 76
    new-instance v7, Lc7/a;

    .line 77
    .line 78
    new-instance v8, Le8/l$o;

    .line 79
    .line 80
    invoke-direct {v8, v1}, Le8/l$o;-><init>(Le8/l;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {v7, v6, v8}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 84
    .line 85
    .line 86
    invoke-interface {v0, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5}, Lh7/a;->v()Ljava/util/Map;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sget-object v6, Lc7/e;->e:Lc7/e;

    .line 94
    .line 95
    new-instance v7, Lc7/a;

    .line 96
    .line 97
    new-instance v8, Le8/l$n;

    .line 98
    .line 99
    invoke-direct {v8, v1}, Le8/l$n;-><init>(Le8/l;)V

    .line 100
    .line 101
    .line 102
    invoke-direct {v7, v6, v8}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v0, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    const-string v6, "warmUpAsync"

    .line 109
    .line 110
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    .line 114
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 115
    .line 116
    const/4 v8, 0x0

    .line 117
    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 118
    .line 119
    sget-object v10, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 120
    .line 121
    sget-object v11, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 122
    .line 123
    const-class v12, Landroid/os/Bundle;

    .line 124
    .line 125
    if-eqz v0, :cond_0

    .line 126
    .line 127
    :try_start_1
    new-instance v0, Le7/f;

    .line 128
    .line 129
    new-array v14, v8, [Lq7/b;

    .line 130
    .line 131
    new-instance v15, Le8/l$e;

    .line 132
    .line 133
    invoke-direct {v15, v1}, Le8/l$e;-><init>(Le8/l;)V

    .line 134
    .line 135
    .line 136
    invoke-direct {v0, v6, v14, v15}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 137
    .line 138
    .line 139
    goto/16 :goto_4

    .line 140
    .line 141
    :cond_0
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 146
    .line 147
    new-instance v15, Lkotlin/Pair;

    .line 148
    .line 149
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 154
    .line 155
    invoke-direct {v15, v13, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    check-cast v0, Lq7/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 167
    .line 168
    if-eqz v0, :cond_1

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_1
    :try_start_2
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 172
    .line 173
    sget-object v0, Lh8/u;->m:Lh8/p$a;

    .line 174
    .line 175
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    sget-object v8, Le8/l$f;->a:Le8/l$f;

    .line 180
    .line 181
    new-instance v13, Lr7/d;

    .line 182
    .line 183
    invoke-direct {v13, v0, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 190
    goto :goto_0

    .line 191
    :catchall_0
    move-exception v0

    .line 192
    :try_start_3
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 193
    .line 194
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    :goto_0
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    if-eqz v8, :cond_2

    .line 207
    .line 208
    const/4 v0, 0x0

    .line 209
    :cond_2
    check-cast v0, Lr7/d;

    .line 210
    .line 211
    if-eqz v0, :cond_3

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_3
    invoke-static {v4}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    :goto_1
    new-instance v8, Lq7/b;

    .line 223
    .line 224
    invoke-direct {v8, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 225
    .line 226
    .line 227
    move-object v0, v8

    .line 228
    :goto_2
    filled-new-array {v0}, [Lq7/b;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    new-instance v8, Le8/l$g;

    .line 233
    .line 234
    invoke-direct {v8, v1}, Le8/l$g;-><init>(Le8/l;)V

    .line 235
    .line 236
    .line 237
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v13

    .line 241
    if-eqz v13, :cond_4

    .line 242
    .line 243
    new-instance v13, Le7/l;

    .line 244
    .line 245
    invoke-direct {v13, v6, v0, v8}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 246
    .line 247
    .line 248
    :goto_3
    move-object v0, v13

    .line 249
    goto :goto_4

    .line 250
    :cond_4
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v13

    .line 254
    if-eqz v13, :cond_5

    .line 255
    .line 256
    new-instance v13, Le7/h;

    .line 257
    .line 258
    invoke-direct {v13, v6, v0, v8}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 259
    .line 260
    .line 261
    goto :goto_3

    .line 262
    :cond_5
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v13

    .line 266
    if-eqz v13, :cond_6

    .line 267
    .line 268
    new-instance v13, Le7/i;

    .line 269
    .line 270
    invoke-direct {v13, v6, v0, v8}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 271
    .line 272
    .line 273
    goto :goto_3

    .line 274
    :cond_6
    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v13

    .line 278
    if-eqz v13, :cond_7

    .line 279
    .line 280
    new-instance v13, Le7/j;

    .line 281
    .line 282
    invoke-direct {v13, v6, v0, v8}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 283
    .line 284
    .line 285
    goto :goto_3

    .line 286
    :cond_7
    invoke-static {v12, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v13

    .line 290
    if-eqz v13, :cond_8

    .line 291
    .line 292
    new-instance v13, Le7/n;

    .line 293
    .line 294
    invoke-direct {v13, v6, v0, v8}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 295
    .line 296
    .line 297
    goto :goto_3

    .line 298
    :cond_8
    new-instance v13, Le7/s;

    .line 299
    .line 300
    invoke-direct {v13, v6, v0, v8}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 301
    .line 302
    .line 303
    goto :goto_3

    .line 304
    :goto_4
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    invoke-interface {v8, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    const-string v6, "coolDownAsync"

    .line 312
    .line 313
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eqz v0, :cond_9

    .line 318
    .line 319
    new-instance v0, Le7/f;

    .line 320
    .line 321
    const/4 v2, 0x0

    .line 322
    new-array v8, v2, [Lq7/b;

    .line 323
    .line 324
    new-instance v2, Le8/l$h;

    .line 325
    .line 326
    invoke-direct {v2, v1}, Le8/l$h;-><init>(Le8/l;)V

    .line 327
    .line 328
    .line 329
    invoke-direct {v0, v6, v8, v2}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 330
    .line 331
    .line 332
    goto/16 :goto_9

    .line 333
    .line 334
    :cond_9
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 339
    .line 340
    new-instance v8, Lkotlin/Pair;

    .line 341
    .line 342
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 343
    .line 344
    .line 345
    move-result-object v13

    .line 346
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 347
    .line 348
    invoke-direct {v8, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    check-cast v0, Lq7/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 360
    .line 361
    if-eqz v0, :cond_a

    .line 362
    .line 363
    goto :goto_7

    .line 364
    :cond_a
    :try_start_4
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 365
    .line 366
    sget-object v0, Lh8/u;->m:Lh8/p$a;

    .line 367
    .line 368
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    sget-object v8, Le8/l$i;->a:Le8/l$i;

    .line 373
    .line 374
    new-instance v13, Lr7/d;

    .line 375
    .line 376
    invoke-direct {v13, v0, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 377
    .line 378
    .line 379
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 383
    goto :goto_5

    .line 384
    :catchall_1
    move-exception v0

    .line 385
    :try_start_5
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 386
    .line 387
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    :goto_5
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v8

    .line 399
    if-eqz v8, :cond_b

    .line 400
    .line 401
    const/4 v0, 0x0

    .line 402
    :cond_b
    check-cast v0, Lr7/d;

    .line 403
    .line 404
    if-eqz v0, :cond_c

    .line 405
    .line 406
    goto :goto_6

    .line 407
    :cond_c
    invoke-static {v4}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    :goto_6
    new-instance v8, Lq7/b;

    .line 416
    .line 417
    invoke-direct {v8, v0, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 418
    .line 419
    .line 420
    move-object v0, v8

    .line 421
    :goto_7
    filled-new-array {v0}, [Lq7/b;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    new-instance v2, Le8/l$j;

    .line 426
    .line 427
    invoke-direct {v2, v1}, Le8/l$j;-><init>(Le8/l;)V

    .line 428
    .line 429
    .line 430
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    move-result v8

    .line 434
    if-eqz v8, :cond_d

    .line 435
    .line 436
    new-instance v8, Le7/l;

    .line 437
    .line 438
    invoke-direct {v8, v6, v0, v2}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 439
    .line 440
    .line 441
    :goto_8
    move-object v0, v8

    .line 442
    goto :goto_9

    .line 443
    :cond_d
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v8

    .line 447
    if-eqz v8, :cond_e

    .line 448
    .line 449
    new-instance v8, Le7/h;

    .line 450
    .line 451
    invoke-direct {v8, v6, v0, v2}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 452
    .line 453
    .line 454
    goto :goto_8

    .line 455
    :cond_e
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v8

    .line 459
    if-eqz v8, :cond_f

    .line 460
    .line 461
    new-instance v8, Le7/i;

    .line 462
    .line 463
    invoke-direct {v8, v6, v0, v2}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 464
    .line 465
    .line 466
    goto :goto_8

    .line 467
    :cond_f
    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    move-result v8

    .line 471
    if-eqz v8, :cond_10

    .line 472
    .line 473
    new-instance v8, Le7/j;

    .line 474
    .line 475
    invoke-direct {v8, v6, v0, v2}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 476
    .line 477
    .line 478
    goto :goto_8

    .line 479
    :cond_10
    invoke-static {v12, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v8

    .line 483
    if-eqz v8, :cond_11

    .line 484
    .line 485
    new-instance v8, Le7/n;

    .line 486
    .line 487
    invoke-direct {v8, v6, v0, v2}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 488
    .line 489
    .line 490
    goto :goto_8

    .line 491
    :cond_11
    new-instance v8, Le7/s;

    .line 492
    .line 493
    invoke-direct {v8, v6, v0, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 494
    .line 495
    .line 496
    goto :goto_8

    .line 497
    :goto_9
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    invoke-interface {v2, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    const-string v2, "mayInitWithUrlAsync"

    .line 505
    .line 506
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 507
    .line 508
    .line 509
    move-result-object v6

    .line 510
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 511
    .line 512
    new-instance v8, Lkotlin/Pair;

    .line 513
    .line 514
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 515
    .line 516
    .line 517
    move-result-object v13

    .line 518
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 519
    .line 520
    invoke-direct {v8, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    check-cast v0, Lq7/b;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    .line 532
    .line 533
    if-eqz v0, :cond_12

    .line 534
    .line 535
    move-object v8, v0

    .line 536
    goto :goto_c

    .line 537
    :cond_12
    :try_start_6
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 538
    .line 539
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 540
    .line 541
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    sget-object v8, Le8/l$k;->a:Le8/l$k;

    .line 546
    .line 547
    new-instance v13, Lr7/d;

    .line 548
    .line 549
    invoke-direct {v13, v0, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 550
    .line 551
    .line 552
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 556
    goto :goto_a

    .line 557
    :catchall_2
    move-exception v0

    .line 558
    :try_start_7
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 559
    .line 560
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    :goto_a
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v8

    .line 572
    if-eqz v8, :cond_13

    .line 573
    .line 574
    const/4 v0, 0x0

    .line 575
    :cond_13
    check-cast v0, Lr7/d;

    .line 576
    .line 577
    if-eqz v0, :cond_14

    .line 578
    .line 579
    goto :goto_b

    .line 580
    :cond_14
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    :goto_b
    new-instance v8, Lq7/b;

    .line 589
    .line 590
    invoke-direct {v8, v0, v6}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 591
    .line 592
    .line 593
    :goto_c
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 594
    .line 595
    new-instance v13, Lkotlin/Pair;

    .line 596
    .line 597
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 598
    .line 599
    .line 600
    move-result-object v14

    .line 601
    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 602
    .line 603
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    check-cast v0, Lq7/b;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 615
    .line 616
    if-eqz v0, :cond_15

    .line 617
    .line 618
    goto :goto_f

    .line 619
    :cond_15
    :try_start_8
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 620
    .line 621
    sget-object v0, Lh8/u;->m:Lh8/p$a;

    .line 622
    .line 623
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    sget-object v13, Le8/l$l;->a:Le8/l$l;

    .line 628
    .line 629
    new-instance v14, Lr7/d;

    .line 630
    .line 631
    invoke-direct {v14, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 632
    .line 633
    .line 634
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 638
    goto :goto_d

    .line 639
    :catchall_3
    move-exception v0

    .line 640
    :try_start_9
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    .line 641
    .line 642
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v0

    .line 650
    :goto_d
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    move-result v13

    .line 654
    if-eqz v13, :cond_16

    .line 655
    .line 656
    const/4 v0, 0x0

    .line 657
    :cond_16
    check-cast v0, Lr7/d;

    .line 658
    .line 659
    if-eqz v0, :cond_17

    .line 660
    .line 661
    goto :goto_e

    .line 662
    :cond_17
    invoke-static {v4}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    :goto_e
    new-instance v13, Lq7/b;

    .line 671
    .line 672
    invoke-direct {v13, v0, v6}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 673
    .line 674
    .line 675
    move-object v0, v13

    .line 676
    :goto_f
    filled-new-array {v8, v0}, [Lq7/b;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    new-instance v6, Le8/l$m;

    .line 681
    .line 682
    invoke-direct {v6, v1}, Le8/l$m;-><init>(Le8/l;)V

    .line 683
    .line 684
    .line 685
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 686
    .line 687
    .line 688
    move-result v8

    .line 689
    if-eqz v8, :cond_18

    .line 690
    .line 691
    new-instance v8, Le7/l;

    .line 692
    .line 693
    invoke-direct {v8, v2, v0, v6}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 694
    .line 695
    .line 696
    goto :goto_10

    .line 697
    :cond_18
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 698
    .line 699
    .line 700
    move-result v8

    .line 701
    if-eqz v8, :cond_19

    .line 702
    .line 703
    new-instance v8, Le7/h;

    .line 704
    .line 705
    invoke-direct {v8, v2, v0, v6}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 706
    .line 707
    .line 708
    goto :goto_10

    .line 709
    :cond_19
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    move-result v8

    .line 713
    if-eqz v8, :cond_1a

    .line 714
    .line 715
    new-instance v8, Le7/i;

    .line 716
    .line 717
    invoke-direct {v8, v2, v0, v6}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 718
    .line 719
    .line 720
    goto :goto_10

    .line 721
    :cond_1a
    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 722
    .line 723
    .line 724
    move-result v8

    .line 725
    if-eqz v8, :cond_1b

    .line 726
    .line 727
    new-instance v8, Le7/j;

    .line 728
    .line 729
    invoke-direct {v8, v2, v0, v6}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 730
    .line 731
    .line 732
    goto :goto_10

    .line 733
    :cond_1b
    invoke-static {v12, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 734
    .line 735
    .line 736
    move-result v8

    .line 737
    if-eqz v8, :cond_1c

    .line 738
    .line 739
    new-instance v8, Le7/n;

    .line 740
    .line 741
    invoke-direct {v8, v2, v0, v6}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 742
    .line 743
    .line 744
    goto :goto_10

    .line 745
    :cond_1c
    new-instance v8, Le7/s;

    .line 746
    .line 747
    invoke-direct {v8, v2, v0, v6}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 748
    .line 749
    .line 750
    :goto_10
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 751
    .line 752
    .line 753
    move-result-object v0

    .line 754
    invoke-interface {v0, v2, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    const-string v0, "getCustomTabsSupportingBrowsersAsync"

    .line 758
    .line 759
    const/4 v2, 0x0

    .line 760
    new-array v6, v2, [Lq7/b;

    .line 761
    .line 762
    new-instance v2, Le8/l$a;

    .line 763
    .line 764
    invoke-direct {v2, v1}, Le8/l$a;-><init>(Le8/l;)V

    .line 765
    .line 766
    .line 767
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 768
    .line 769
    .line 770
    move-result v8

    .line 771
    if-eqz v8, :cond_1d

    .line 772
    .line 773
    new-instance v8, Le7/l;

    .line 774
    .line 775
    invoke-direct {v8, v0, v6, v2}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 776
    .line 777
    .line 778
    goto :goto_11

    .line 779
    :cond_1d
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 780
    .line 781
    .line 782
    move-result v8

    .line 783
    if-eqz v8, :cond_1e

    .line 784
    .line 785
    new-instance v8, Le7/h;

    .line 786
    .line 787
    invoke-direct {v8, v0, v6, v2}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 788
    .line 789
    .line 790
    goto :goto_11

    .line 791
    :cond_1e
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 792
    .line 793
    .line 794
    move-result v8

    .line 795
    if-eqz v8, :cond_1f

    .line 796
    .line 797
    new-instance v8, Le7/i;

    .line 798
    .line 799
    invoke-direct {v8, v0, v6, v2}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 800
    .line 801
    .line 802
    goto :goto_11

    .line 803
    :cond_1f
    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 804
    .line 805
    .line 806
    move-result v8

    .line 807
    if-eqz v8, :cond_20

    .line 808
    .line 809
    new-instance v8, Le7/j;

    .line 810
    .line 811
    invoke-direct {v8, v0, v6, v2}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 812
    .line 813
    .line 814
    goto :goto_11

    .line 815
    :cond_20
    invoke-static {v12, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 816
    .line 817
    .line 818
    move-result v8

    .line 819
    if-eqz v8, :cond_21

    .line 820
    .line 821
    new-instance v8, Le7/n;

    .line 822
    .line 823
    invoke-direct {v8, v0, v6, v2}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 824
    .line 825
    .line 826
    goto :goto_11

    .line 827
    :cond_21
    new-instance v8, Le7/s;

    .line 828
    .line 829
    invoke-direct {v8, v0, v6, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 830
    .line 831
    .line 832
    :goto_11
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 833
    .line 834
    .line 835
    move-result-object v2

    .line 836
    invoke-interface {v2, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 837
    .line 838
    .line 839
    const-string v2, "openBrowserAsync"

    .line 840
    .line 841
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 842
    .line 843
    .line 844
    move-result-object v6

    .line 845
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 846
    .line 847
    new-instance v8, Lkotlin/Pair;

    .line 848
    .line 849
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 850
    .line 851
    .line 852
    move-result-object v13

    .line 853
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 854
    .line 855
    invoke-direct {v8, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 856
    .line 857
    .line 858
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 859
    .line 860
    .line 861
    move-result-object v0

    .line 862
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object v0

    .line 866
    check-cast v0, Lq7/b;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 867
    .line 868
    if-eqz v0, :cond_22

    .line 869
    .line 870
    move-object v8, v0

    .line 871
    goto :goto_14

    .line 872
    :cond_22
    :try_start_a
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 873
    .line 874
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 875
    .line 876
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 877
    .line 878
    .line 879
    move-result-object v0

    .line 880
    sget-object v8, Le8/l$b;->a:Le8/l$b;

    .line 881
    .line 882
    new-instance v13, Lr7/d;

    .line 883
    .line 884
    invoke-direct {v13, v0, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 885
    .line 886
    .line 887
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 891
    goto :goto_12

    .line 892
    :catchall_4
    move-exception v0

    .line 893
    :try_start_b
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 894
    .line 895
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 896
    .line 897
    .line 898
    move-result-object v0

    .line 899
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 900
    .line 901
    .line 902
    move-result-object v0

    .line 903
    :goto_12
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 904
    .line 905
    .line 906
    move-result v8

    .line 907
    if-eqz v8, :cond_23

    .line 908
    .line 909
    const/4 v0, 0x0

    .line 910
    :cond_23
    check-cast v0, Lr7/d;

    .line 911
    .line 912
    if-eqz v0, :cond_24

    .line 913
    .line 914
    goto :goto_13

    .line 915
    :cond_24
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 920
    .line 921
    .line 922
    move-result-object v0

    .line 923
    :goto_13
    new-instance v8, Lq7/b;

    .line 924
    .line 925
    invoke-direct {v8, v0, v6}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 926
    .line 927
    .line 928
    :goto_14
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 929
    .line 930
    new-instance v13, Lkotlin/Pair;

    .line 931
    .line 932
    invoke-static {v3}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 933
    .line 934
    .line 935
    move-result-object v14

    .line 936
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 937
    .line 938
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 939
    .line 940
    .line 941
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 942
    .line 943
    .line 944
    move-result-object v0

    .line 945
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 946
    .line 947
    .line 948
    move-result-object v0

    .line 949
    check-cast v0, Lq7/b;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 950
    .line 951
    if-eqz v0, :cond_25

    .line 952
    .line 953
    goto :goto_18

    .line 954
    :cond_25
    :try_start_c
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 955
    .line 956
    sget-object v0, Lexpo/modules/webbrowser/OpenBrowserOptions$a;->b:Lh8/k;

    .line 957
    .line 958
    const/4 v13, 0x0

    .line 959
    invoke-static {v3, v13, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 960
    .line 961
    .line 962
    move-result-object v0

    .line 963
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 964
    .line 965
    .line 966
    move-result-object v0

    .line 967
    sget-object v13, Le8/l$c;->a:Le8/l$c;

    .line 968
    .line 969
    new-instance v14, Lr7/d;

    .line 970
    .line 971
    invoke-direct {v14, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 972
    .line 973
    .line 974
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 975
    .line 976
    .line 977
    move-result-object v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 978
    goto :goto_15

    .line 979
    :catchall_5
    move-exception v0

    .line 980
    :try_start_d
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    .line 981
    .line 982
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 983
    .line 984
    .line 985
    move-result-object v0

    .line 986
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    move-result-object v0

    .line 990
    :goto_15
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 991
    .line 992
    .line 993
    move-result v13

    .line 994
    if-eqz v13, :cond_26

    .line 995
    .line 996
    const/4 v13, 0x0

    .line 997
    goto :goto_16

    .line 998
    :cond_26
    move-object v13, v0

    .line 999
    :goto_16
    check-cast v13, Lr7/d;

    .line 1000
    .line 1001
    if-eqz v13, :cond_27

    .line 1002
    .line 1003
    goto :goto_17

    .line 1004
    :cond_27
    invoke-static {v3}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v0

    .line 1008
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v13

    .line 1012
    :goto_17
    new-instance v0, Lq7/b;

    .line 1013
    .line 1014
    invoke-direct {v0, v13, v6}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 1015
    .line 1016
    .line 1017
    :goto_18
    filled-new-array {v8, v0}, [Lq7/b;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v0

    .line 1021
    new-instance v3, Le8/l$d;

    .line 1022
    .line 1023
    invoke-direct {v3, v1}, Le8/l$d;-><init>(Le8/l;)V

    .line 1024
    .line 1025
    .line 1026
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1027
    .line 1028
    .line 1029
    move-result v1

    .line 1030
    if-eqz v1, :cond_28

    .line 1031
    .line 1032
    new-instance v1, Le7/l;

    .line 1033
    .line 1034
    invoke-direct {v1, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1035
    .line 1036
    .line 1037
    goto :goto_19

    .line 1038
    :cond_28
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1039
    .line 1040
    .line 1041
    move-result v1

    .line 1042
    if-eqz v1, :cond_29

    .line 1043
    .line 1044
    new-instance v1, Le7/h;

    .line 1045
    .line 1046
    invoke-direct {v1, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1047
    .line 1048
    .line 1049
    goto :goto_19

    .line 1050
    :cond_29
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1051
    .line 1052
    .line 1053
    move-result v1

    .line 1054
    if-eqz v1, :cond_2a

    .line 1055
    .line 1056
    new-instance v1, Le7/i;

    .line 1057
    .line 1058
    invoke-direct {v1, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1059
    .line 1060
    .line 1061
    goto :goto_19

    .line 1062
    :cond_2a
    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1063
    .line 1064
    .line 1065
    move-result v1

    .line 1066
    if-eqz v1, :cond_2b

    .line 1067
    .line 1068
    new-instance v1, Le7/j;

    .line 1069
    .line 1070
    invoke-direct {v1, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1071
    .line 1072
    .line 1073
    goto :goto_19

    .line 1074
    :cond_2b
    invoke-static {v12, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1075
    .line 1076
    .line 1077
    move-result v1

    .line 1078
    if-eqz v1, :cond_2c

    .line 1079
    .line 1080
    new-instance v1, Le7/n;

    .line 1081
    .line 1082
    invoke-direct {v1, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1083
    .line 1084
    .line 1085
    goto :goto_19

    .line 1086
    :cond_2c
    new-instance v1, Le7/s;

    .line 1087
    .line 1088
    invoke-direct {v1, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1089
    .line 1090
    .line 1091
    :goto_19
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v0

    .line 1095
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1096
    .line 1097
    .line 1098
    invoke-virtual {v5}, Lh7/a;->t()Lh7/e;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 1102
    invoke-static {}, Lz0/a;->d()V

    .line 1103
    .line 1104
    .line 1105
    return-object v0

    .line 1106
    :catchall_6
    move-exception v0

    .line 1107
    invoke-static {}, Lz0/a;->d()V

    .line 1108
    .line 1109
    .line 1110
    throw v0
.end method

.method public final q()Le8/f;
    .locals 0

    .line 1
    iget-object p0, p0, Le8/l;->e:Le8/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "connectionHelper"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
.end method

.method public final s()Le8/a;
    .locals 0

    .line 1
    iget-object p0, p0, Le8/l;->d:Le8/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "customTabsResolver"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
.end method

.method public final u(Le8/f;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Le8/l;->e:Le8/f;

    .line 7
    .line 8
    return-void
.end method

.method public final v(Le8/a;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Le8/l;->d:Le8/a;

    .line 7
    .line 8
    return-void
.end method
