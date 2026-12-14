.class public final LA7/b;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/interfaces/ExtraWindowEventListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA7/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00062\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000cR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001d"
    }
    d2 = {
        "LA7/b;",
        "Lh7/c;",
        "Lcom/facebook/react/interfaces/ExtraWindowEventListener;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Landroid/view/Window;",
        "window",
        "",
        "onExtraWindowCreate",
        "(Landroid/view/Window;)V",
        "onExtraWindowDestroy",
        "",
        "d",
        "Lkotlin/Lazy;",
        "t",
        "()Z",
        "isContrastEnforced",
        "Landroid/app/Activity;",
        "r",
        "()Landroid/app/Activity;",
        "currentActivity",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "s",
        "()Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "a",
        "expo-navigation-bar_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final e:LA7/b$a;

.field private static final f:Ljava/util/Set;


# instance fields
.field private final d:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA7/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LA7/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LA7/b;->e:LA7/b$a;

    .line 8
    .line 9
    new-instance v0, Ljava/util/WeakHashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, LA7/b;->f:Ljava/util/Set;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LA7/a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LA7/a;-><init>(LA7/b;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA7/b;->d:Lkotlin/Lazy;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic m(LA7/b;)Z
    .locals 0

    .line 1
    invoke-static {p0}, LA7/b;->u(LA7/b;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic n(LA7/b;)Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-direct {p0}, LA7/b;->r()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, LA7/b;->f:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic p(LA7/b;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 0

    .line 1
    invoke-direct {p0}, LA7/b;->s()Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(LA7/b;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, LA7/b;->t()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final r()Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lh7/c;->a()LV6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LV6/d;->D()Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final s()Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 1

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
    instance-of v0, p0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method private final t()Z
    .locals 0

    .line 1
    iget-object p0, p0, LA7/b;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private static final u(LA7/b;)Z
    .locals 3

    .line 1
    invoke-direct {p0}, LA7/b;->r()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Landroid/util/TypedValue;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 12
    .line 13
    .line 14
    const v1, 0x1010605

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-virtual {p0, v1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    iget p0, v0, Landroid/util/TypedValue;->data:I

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    return v2

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0

    .line 31
    :cond_1
    return v2
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-class v2, Ljava/lang/Boolean;

    .line 4
    .line 5
    const-class v3, LV6/s;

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
    const-string v0, "ExpoNavigationBar"

    .line 66
    .line 67
    invoke-virtual {v5, v0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v0, "ExpoNavigationBar.didChange"

    .line 71
    .line 72
    filled-new-array {v0}, [Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v5, v0}, Li7/f;->d([Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v5}, Lh7/a;->v()Ljava/util/Map;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sget-object v6, Lc7/e;->a:Lc7/e;

    .line 84
    .line 85
    new-instance v7, Lc7/a;

    .line 86
    .line 87
    new-instance v8, LA7/b$k;

    .line 88
    .line 89
    invoke-direct {v8, v1}, LA7/b$k;-><init>(LA7/b;)V

    .line 90
    .line 91
    .line 92
    invoke-direct {v7, v6, v8}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v0, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5}, Lh7/a;->v()Ljava/util/Map;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sget-object v6, Lc7/e;->b:Lc7/e;

    .line 103
    .line 104
    new-instance v7, Lc7/a;

    .line 105
    .line 106
    new-instance v8, LA7/b$l;

    .line 107
    .line 108
    invoke-direct {v8, v1}, LA7/b$l;-><init>(LA7/b;)V

    .line 109
    .line 110
    .line 111
    invoke-direct {v7, v6, v8}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v0, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    new-instance v0, LA7/b$b;

    .line 118
    .line 119
    invoke-direct {v0, v1}, LA7/b$b;-><init>(LA7/b;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5, v0}, Li7/f;->f(Lkotlin/jvm/functions/Function0;)V

    .line 123
    .line 124
    .line 125
    new-instance v0, LA7/b$c;

    .line 126
    .line 127
    invoke-direct {v0, v1}, LA7/b$c;-><init>(LA7/b;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v5, v0}, Li7/f;->h(Lkotlin/jvm/functions/Function0;)V

    .line 131
    .line 132
    .line 133
    const-string v6, "setStyle"

    .line 134
    .line 135
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 139
    const-class v7, Lkotlin/Unit;

    .line 140
    .line 141
    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 142
    .line 143
    sget-object v10, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 144
    .line 145
    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 146
    .line 147
    const/4 v12, 0x0

    .line 148
    sget-object v13, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 149
    .line 150
    if-eqz v0, :cond_0

    .line 151
    .line 152
    :try_start_1
    new-instance v0, Le7/f;

    .line 153
    .line 154
    new-array v14, v12, [Lq7/b;

    .line 155
    .line 156
    new-instance v15, LA7/b$d;

    .line 157
    .line 158
    invoke-direct {v15, v1}, LA7/b$d;-><init>(LA7/b;)V

    .line 159
    .line 160
    .line 161
    invoke-direct {v0, v6, v14, v15}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_4

    .line 165
    .line 166
    :cond_0
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 167
    .line 168
    .line 169
    move-result-object v14

    .line 170
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 171
    .line 172
    new-instance v15, Lkotlin/Pair;

    .line 173
    .line 174
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 179
    .line 180
    invoke-direct {v15, v8, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Lq7/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 192
    .line 193
    if-eqz v0, :cond_1

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_1
    :try_start_2
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 197
    .line 198
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 199
    .line 200
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    sget-object v8, LA7/b$e;->a:LA7/b$e;

    .line 205
    .line 206
    new-instance v12, Lr7/d;

    .line 207
    .line 208
    invoke-direct {v12, v0, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 209
    .line 210
    .line 211
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 215
    goto :goto_0

    .line 216
    :catchall_0
    move-exception v0

    .line 217
    :try_start_3
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 218
    .line 219
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    :goto_0
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    if-eqz v8, :cond_2

    .line 232
    .line 233
    const/4 v0, 0x0

    .line 234
    :cond_2
    check-cast v0, Lr7/d;

    .line 235
    .line 236
    if-eqz v0, :cond_3

    .line 237
    .line 238
    goto :goto_1

    .line 239
    :cond_3
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    :goto_1
    new-instance v8, Lq7/b;

    .line 248
    .line 249
    invoke-direct {v8, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 250
    .line 251
    .line 252
    move-object v0, v8

    .line 253
    :goto_2
    filled-new-array {v0}, [Lq7/b;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    new-instance v8, LA7/b$f;

    .line 258
    .line 259
    invoke-direct {v8, v1}, LA7/b$f;-><init>(LA7/b;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v12

    .line 266
    if-eqz v12, :cond_4

    .line 267
    .line 268
    new-instance v12, Le7/l;

    .line 269
    .line 270
    invoke-direct {v12, v6, v0, v8}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 271
    .line 272
    .line 273
    :goto_3
    move-object v0, v12

    .line 274
    goto :goto_4

    .line 275
    :cond_4
    invoke-static {v7, v13}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v12

    .line 279
    if-eqz v12, :cond_5

    .line 280
    .line 281
    new-instance v12, Le7/h;

    .line 282
    .line 283
    invoke-direct {v12, v6, v0, v8}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 284
    .line 285
    .line 286
    goto :goto_3

    .line 287
    :cond_5
    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v12

    .line 291
    if-eqz v12, :cond_6

    .line 292
    .line 293
    new-instance v12, Le7/i;

    .line 294
    .line 295
    invoke-direct {v12, v6, v0, v8}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 296
    .line 297
    .line 298
    goto :goto_3

    .line 299
    :cond_6
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v12

    .line 303
    if-eqz v12, :cond_7

    .line 304
    .line 305
    new-instance v12, Le7/j;

    .line 306
    .line 307
    invoke-direct {v12, v6, v0, v8}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 308
    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_7
    invoke-static {v7, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v12

    .line 315
    if-eqz v12, :cond_8

    .line 316
    .line 317
    new-instance v12, Le7/n;

    .line 318
    .line 319
    invoke-direct {v12, v6, v0, v8}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 320
    .line 321
    .line 322
    goto :goto_3

    .line 323
    :cond_8
    new-instance v12, Le7/s;

    .line 324
    .line 325
    invoke-direct {v12, v6, v0, v8}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 326
    .line 327
    .line 328
    goto :goto_3

    .line 329
    :goto_4
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 330
    .line 331
    .line 332
    move-result-object v8

    .line 333
    invoke-interface {v8, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    sget-object v6, Le7/m;->a:Le7/m;

    .line 337
    .line 338
    invoke-virtual {v0, v6}, Le7/g;->n(Le7/m;)Le7/g;

    .line 339
    .line 340
    .line 341
    const-string v6, "setHidden"

    .line 342
    .line 343
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-eqz v0, :cond_9

    .line 348
    .line 349
    new-instance v0, Le7/f;

    .line 350
    .line 351
    const/4 v2, 0x0

    .line 352
    new-array v3, v2, [Lq7/b;

    .line 353
    .line 354
    new-instance v2, LA7/b$g;

    .line 355
    .line 356
    invoke-direct {v2, v1}, LA7/b$g;-><init>(LA7/b;)V

    .line 357
    .line 358
    .line 359
    invoke-direct {v0, v6, v3, v2}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 360
    .line 361
    .line 362
    goto/16 :goto_a

    .line 363
    .line 364
    :cond_9
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 369
    .line 370
    new-instance v8, Lkotlin/Pair;

    .line 371
    .line 372
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 377
    .line 378
    invoke-direct {v8, v2, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    check-cast v0, Lq7/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 390
    .line 391
    if-eqz v0, :cond_a

    .line 392
    .line 393
    goto :goto_8

    .line 394
    :cond_a
    :try_start_4
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 395
    .line 396
    sget-object v0, Lh8/u;->n:Lh8/p$a;

    .line 397
    .line 398
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    sget-object v2, LA7/b$h;->a:LA7/b$h;

    .line 403
    .line 404
    new-instance v8, Lr7/d;

    .line 405
    .line 406
    invoke-direct {v8, v0, v2}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 407
    .line 408
    .line 409
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 413
    goto :goto_5

    .line 414
    :catchall_1
    move-exception v0

    .line 415
    :try_start_5
    sget-object v2, Ll8/m;->b:Ll8/m$a;

    .line 416
    .line 417
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    :goto_5
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v2

    .line 429
    if-eqz v2, :cond_b

    .line 430
    .line 431
    const/4 v8, 0x0

    .line 432
    goto :goto_6

    .line 433
    :cond_b
    move-object v8, v0

    .line 434
    :goto_6
    check-cast v8, Lr7/d;

    .line 435
    .line 436
    if-eqz v8, :cond_c

    .line 437
    .line 438
    goto :goto_7

    .line 439
    :cond_c
    invoke-static {v13}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 444
    .line 445
    .line 446
    move-result-object v8

    .line 447
    :goto_7
    new-instance v0, Lq7/b;

    .line 448
    .line 449
    invoke-direct {v0, v8, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 450
    .line 451
    .line 452
    :goto_8
    filled-new-array {v0}, [Lq7/b;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    new-instance v2, LA7/b$i;

    .line 457
    .line 458
    invoke-direct {v2, v1}, LA7/b$i;-><init>(LA7/b;)V

    .line 459
    .line 460
    .line 461
    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    if-eqz v3, :cond_d

    .line 466
    .line 467
    new-instance v3, Le7/l;

    .line 468
    .line 469
    invoke-direct {v3, v6, v0, v2}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 470
    .line 471
    .line 472
    :goto_9
    move-object v0, v3

    .line 473
    goto :goto_a

    .line 474
    :cond_d
    invoke-static {v7, v13}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v3

    .line 478
    if-eqz v3, :cond_e

    .line 479
    .line 480
    new-instance v3, Le7/h;

    .line 481
    .line 482
    invoke-direct {v3, v6, v0, v2}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 483
    .line 484
    .line 485
    goto :goto_9

    .line 486
    :cond_e
    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v3

    .line 490
    if-eqz v3, :cond_f

    .line 491
    .line 492
    new-instance v3, Le7/i;

    .line 493
    .line 494
    invoke-direct {v3, v6, v0, v2}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 495
    .line 496
    .line 497
    goto :goto_9

    .line 498
    :cond_f
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v3

    .line 502
    if-eqz v3, :cond_10

    .line 503
    .line 504
    new-instance v3, Le7/j;

    .line 505
    .line 506
    invoke-direct {v3, v6, v0, v2}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 507
    .line 508
    .line 509
    goto :goto_9

    .line 510
    :cond_10
    invoke-static {v7, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    move-result v3

    .line 514
    if-eqz v3, :cond_11

    .line 515
    .line 516
    new-instance v3, Le7/n;

    .line 517
    .line 518
    invoke-direct {v3, v6, v0, v2}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 519
    .line 520
    .line 521
    goto :goto_9

    .line 522
    :cond_11
    new-instance v3, Le7/s;

    .line 523
    .line 524
    invoke-direct {v3, v6, v0, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 525
    .line 526
    .line 527
    goto :goto_9

    .line 528
    :goto_a
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    invoke-interface {v2, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    sget-object v2, Le7/m;->a:Le7/m;

    .line 536
    .line 537
    invoke-virtual {v0, v2}, Le7/g;->n(Le7/m;)Le7/g;

    .line 538
    .line 539
    .line 540
    const-string v0, "getVisibilityAsync"

    .line 541
    .line 542
    const/4 v3, 0x0

    .line 543
    new-array v3, v3, [Lq7/b;

    .line 544
    .line 545
    new-instance v6, LA7/b$j;

    .line 546
    .line 547
    invoke-direct {v6, v1}, LA7/b$j;-><init>(LA7/b;)V

    .line 548
    .line 549
    .line 550
    invoke-static {v4, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    move-result v1

    .line 554
    if-eqz v1, :cond_12

    .line 555
    .line 556
    new-instance v1, Le7/l;

    .line 557
    .line 558
    invoke-direct {v1, v0, v3, v6}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 559
    .line 560
    .line 561
    goto :goto_b

    .line 562
    :cond_12
    invoke-static {v4, v13}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    if-eqz v1, :cond_13

    .line 567
    .line 568
    new-instance v1, Le7/h;

    .line 569
    .line 570
    invoke-direct {v1, v0, v3, v6}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 571
    .line 572
    .line 573
    goto :goto_b

    .line 574
    :cond_13
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 575
    .line 576
    .line 577
    move-result v1

    .line 578
    if-eqz v1, :cond_14

    .line 579
    .line 580
    new-instance v1, Le7/i;

    .line 581
    .line 582
    invoke-direct {v1, v0, v3, v6}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 583
    .line 584
    .line 585
    goto :goto_b

    .line 586
    :cond_14
    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    move-result v1

    .line 590
    if-eqz v1, :cond_15

    .line 591
    .line 592
    new-instance v1, Le7/j;

    .line 593
    .line 594
    invoke-direct {v1, v0, v3, v6}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 595
    .line 596
    .line 597
    goto :goto_b

    .line 598
    :cond_15
    invoke-static {v4, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v1

    .line 602
    if-eqz v1, :cond_16

    .line 603
    .line 604
    new-instance v1, Le7/n;

    .line 605
    .line 606
    invoke-direct {v1, v0, v3, v6}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 607
    .line 608
    .line 609
    goto :goto_b

    .line 610
    :cond_16
    new-instance v1, Le7/s;

    .line 611
    .line 612
    invoke-direct {v1, v0, v3, v6}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 613
    .line 614
    .line 615
    :goto_b
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 616
    .line 617
    .line 618
    move-result-object v3

    .line 619
    invoke-interface {v3, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    invoke-virtual {v1, v2}, Le7/g;->n(Le7/m;)Le7/g;

    .line 623
    .line 624
    .line 625
    invoke-virtual {v5}, Lh7/a;->t()Lh7/e;

    .line 626
    .line 627
    .line 628
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 629
    invoke-static {}, Lz0/a;->d()V

    .line 630
    .line 631
    .line 632
    return-object v0

    .line 633
    :catchall_2
    move-exception v0

    .line 634
    invoke-static {}, Lz0/a;->d()V

    .line 635
    .line 636
    .line 637
    throw v0
.end method

.method public onExtraWindowCreate(Landroid/view/Window;)V
    .locals 4

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LA7/b;->f:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LA7/b;->r()Landroid/app/Activity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, LN/j0;->a(Landroid/view/Window;Landroid/view/View;)LN/K0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "getInsetsController(...)"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, LN/W;->D(Landroid/view/View;)LN/x0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v1}, LN/K0;->b()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x1

    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    invoke-static {}, LN/x0$o;->f()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-virtual {v0, v3}, LN/x0;->p(I)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move v0, v2

    .line 57
    :goto_0
    invoke-direct {p0}, LA7/b;->t()Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    invoke-static {p1, v1, p0}, LA7/c;->b(Landroid/view/Window;ZZ)V

    .line 62
    .line 63
    .line 64
    xor-int/lit8 p0, v0, 0x1

    .line 65
    .line 66
    invoke-static {p1, p0}, LA7/c;->a(Landroid/view/Window;Z)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public onExtraWindowDestroy(Landroid/view/Window;)V
    .locals 0

    .line 1
    const-string p0, "window"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LA7/b;->f:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
