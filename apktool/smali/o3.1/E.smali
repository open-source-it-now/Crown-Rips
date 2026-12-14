.class public Lo3/E;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo3/E$a;,
        Lo3/E$b;,
        Lo3/E$c;,
        Lo3/E$d;,
        Lo3/E$e;
    }
.end annotation


# static fields
.field public static final j:Lo3/E$b;

.field private static final k:Ljava/util/Set;

.field private static final l:Ljava/lang/String;

.field private static volatile m:Lo3/E;


# instance fields
.field private a:Lo3/u;

.field private b:Lo3/e;

.field private final c:Landroid/content/SharedPreferences;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:Z

.field private g:Lo3/H;

.field private h:Z

.field private i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo3/E$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo3/E$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo3/E;->j:Lo3/E$b;

    .line 8
    .line 9
    invoke-static {v0}, Lo3/E$b;->a(Lo3/E$b;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lo3/E;->k:Ljava/util/Set;

    .line 14
    .line 15
    const-class v0, Lo3/E;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "LoginManager::class.java.toString()"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lo3/E;->l:Ljava/lang/String;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lo3/u;->n:Lo3/u;

    .line 5
    .line 6
    iput-object v0, p0, Lo3/E;->a:Lo3/u;

    .line 7
    .line 8
    sget-object v0, Lo3/e;->d:Lo3/e;

    .line 9
    .line 10
    iput-object v0, p0, Lo3/E;->b:Lo3/e;

    .line 11
    .line 12
    const-string v0, "rerequest"

    .line 13
    .line 14
    iput-object v0, p0, Lo3/E;->d:Ljava/lang/String;

    .line 15
    .line 16
    sget-object v0, Lo3/H;->c:Lo3/H;

    .line 17
    .line 18
    iput-object v0, p0, Lo3/E;->g:Lo3/H;

    .line 19
    .line 20
    invoke-static {}, Le3/V;->o()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/facebook/M;->m()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "com.facebook.loginManager"

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "getApplicationContext().\u2026ER, Context.MODE_PRIVATE)"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lo3/E;->c:Landroid/content/SharedPreferences;

    .line 40
    .line 41
    sget-boolean p0, Lcom/facebook/M;->s:Z

    .line 42
    .line 43
    if-eqz p0, :cond_0

    .line 44
    .line 45
    invoke-static {}, Le3/g;->a()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_0

    .line 50
    .line 51
    new-instance p0, Lo3/d;

    .line 52
    .line 53
    invoke-direct {p0}, Lo3/d;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/facebook/M;->m()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v1, "com.android.chrome"

    .line 61
    .line 62
    invoke-static {v0, v1, p0}, Landroidx/browser/customtabs/c;->a(Landroid/content/Context;Ljava/lang/String;Landroidx/browser/customtabs/e;)Z

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/facebook/M;->m()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-static {}, Lcom/facebook/M;->m()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {p0, v0}, Landroidx/browser/customtabs/c;->b(Landroid/content/Context;Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    :cond_0
    return-void
.end method

.method public static synthetic A(Lo3/E;ILandroid/content/Intent;Lcom/facebook/v;ILjava/lang/Object;)Z
    .locals 0

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lo3/E;->z(ILandroid/content/Intent;Lcom/facebook/v;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: onActivityResult"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method private static final D(Lo3/E;Lcom/facebook/v;ILandroid/content/Intent;)Z
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2, p3, p1}, Lo3/E;->z(ILandroid/content/Intent;Lcom/facebook/v;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private final E(Landroid/content/Intent;)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/M;->m()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, p1, v0}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    return v0
.end method

.method private final H(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lo3/E;->c:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "express_login_allowed"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final O(Lo3/T;Lo3/v$e;)V
    .locals 8

    .line 1
    invoke-interface {p1}, Lo3/T;->a()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p2}, Lo3/E;->y(Landroid/content/Context;Lo3/v$e;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lo3/E;->l:Ljava/lang/String;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "auth_logger_id: "

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Lo3/v$e;->c()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, v1}, Le3/U;->l0(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object v0, Le3/e;->b:Le3/e$b;

    .line 35
    .line 36
    sget-object v1, Le3/e$c;->b:Le3/e$c;

    .line 37
    .line 38
    invoke-virtual {v1}, Le3/e$c;->b()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    new-instance v2, Lo3/D;

    .line 43
    .line 44
    invoke-direct {v2, p0}, Lo3/D;-><init>(Lo3/E;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, Le3/e$b;->c(ILe3/e$a;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, p1, p2}, Lo3/E;->Q(Lo3/T;Lo3/v$e;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    new-instance v5, Lcom/facebook/z;

    .line 58
    .line 59
    const-string v0, "Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest."

    .line 60
    .line 61
    invoke-direct {v5, v0}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1}, Lo3/T;->a()Landroid/app/Activity;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    sget-object v3, Lo3/v$f$a;->d:Lo3/v$f$a;

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    const/4 v6, 0x0

    .line 72
    move-object v1, p0

    .line 73
    move-object v7, p2

    .line 74
    invoke-direct/range {v1 .. v7}, Lo3/E;->q(Landroid/content/Context;Lo3/v$f$a;Ljava/util/Map;Ljava/lang/Exception;ZLo3/v$e;)V

    .line 75
    .line 76
    .line 77
    throw v5
.end method

.method private static final P(Lo3/E;ILandroid/content/Intent;)Z
    .locals 7

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v1, p0

    .line 10
    move v2, p1

    .line 11
    move-object v3, p2

    .line 12
    invoke-static/range {v1 .. v6}, Lo3/E;->A(Lo3/E;ILandroid/content/Intent;Lcom/facebook/v;ILjava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method private final Q(Lo3/T;Lo3/v$e;)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lo3/E;->n(Lo3/v$e;)Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p2}, Lo3/E;->E(Landroid/content/Intent;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    :try_start_0
    sget-object p0, Lo3/v;->s:Lo3/v$c;

    .line 14
    .line 15
    invoke-virtual {p0}, Lo3/v$c;->b()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-interface {p1, p2, p0}, Lo3/T;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :catch_0
    return v0
.end method

.method public static synthetic a(Lo3/E;Lcom/facebook/v;ILandroid/content/Intent;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lo3/E;->D(Lo3/E;Lcom/facebook/v;ILandroid/content/Intent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lo3/E;ILandroid/content/Intent;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lo3/E;->P(Lo3/E;ILandroid/content/Intent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c()Lo3/E;
    .locals 1

    .line 1
    sget-object v0, Lo3/E;->m:Lo3/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, Lo3/E;->k:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e(Lo3/E;Landroid/content/Context;Lo3/v$f$a;Ljava/util/Map;Ljava/lang/Exception;ZLo3/v$e;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lo3/E;->q(Landroid/content/Context;Lo3/v$f$a;Ljava/util/Map;Ljava/lang/Exception;ZLo3/v$e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lo3/E;Landroid/content/Context;Lo3/v$e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lo3/E;->y(Landroid/content/Context;Lo3/v$e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lo3/E;Landroid/content/Intent;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lo3/E;->E(Landroid/content/Intent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic h(Lo3/E;)V
    .locals 0

    .line 1
    sput-object p0, Lo3/E;->m:Lo3/E;

    .line 2
    .line 3
    return-void
.end method

.method private final l(Lcom/facebook/a;Lcom/facebook/n;Lo3/v$e;Lcom/facebook/z;ZLcom/facebook/v;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object v0, Lcom/facebook/a;->r:Lcom/facebook/a$c;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/facebook/a$c;->i(Lcom/facebook/a;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/facebook/a0;->n:Lcom/facebook/a0$b;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/facebook/a0$b;->a()V

    .line 11
    .line 12
    .line 13
    :cond_0
    if-eqz p2, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/facebook/n;->f:Lcom/facebook/n$b;

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Lcom/facebook/n$b;->a(Lcom/facebook/n;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    if-eqz p6, :cond_6

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    if-eqz p3, :cond_2

    .line 25
    .line 26
    sget-object v0, Lo3/E;->j:Lo3/E$b;

    .line 27
    .line 28
    invoke-virtual {v0, p3, p1, p2}, Lo3/E$b;->b(Lo3/v$e;Lcom/facebook/a;Lcom/facebook/n;)Lo3/G;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 p2, 0x0

    .line 34
    :goto_0
    if-nez p5, :cond_5

    .line 35
    .line 36
    if-eqz p2, :cond_3

    .line 37
    .line 38
    invoke-virtual {p2}, Lo3/G;->c()Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-interface {p3}, Ljava/util/Set;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    if-eqz p3, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    if-eqz p4, :cond_4

    .line 50
    .line 51
    invoke-interface {p6, p4}, Lcom/facebook/v;->a(Lcom/facebook/z;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    if-eqz p1, :cond_6

    .line 56
    .line 57
    if-eqz p2, :cond_6

    .line 58
    .line 59
    const/4 p1, 0x1

    .line 60
    invoke-direct {p0, p1}, Lo3/E;->H(Z)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p6, p2}, Lcom/facebook/v;->onSuccess(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    :goto_1
    invoke-interface {p6}, Lcom/facebook/v;->onCancel()V

    .line 68
    .line 69
    .line 70
    :cond_6
    return-void
.end method

.method public static o()Lo3/E;
    .locals 1

    .line 1
    sget-object v0, Lo3/E;->j:Lo3/E$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo3/E$b;->c()Lo3/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final q(Landroid/content/Context;Lo3/v$f$a;Ljava/util/Map;Ljava/lang/Exception;ZLo3/v$e;)V
    .locals 7

    .line 1
    sget-object p0, Lo3/E$e;->a:Lo3/E$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo3/E$e;->a(Landroid/content/Context;)Lo3/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-nez p6, :cond_1

    .line 11
    .line 12
    const/4 p5, 0x4

    .line 13
    const/4 p6, 0x0

    .line 14
    const-string p2, "fb_mobile_login_complete"

    .line 15
    .line 16
    const-string p3, "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest."

    .line 17
    .line 18
    const/4 p4, 0x0

    .line 19
    invoke-static/range {p1 .. p6}, Lo3/B;->l(Lo3/B;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    new-instance v2, Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    if-eqz p5, :cond_2

    .line 29
    .line 30
    const-string p0, "1"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const-string p0, "0"

    .line 34
    .line 35
    :goto_0
    const-string p5, "try_login_activity"

    .line 36
    .line 37
    invoke-interface {v2, p5, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    const-string p0, "from_sso"

    .line 41
    .line 42
    const-string p5, "false"

    .line 43
    .line 44
    invoke-interface {v2, p0, p5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p6}, Lo3/v$e;->c()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p6}, Lo3/v$e;->u()Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-eqz p0, :cond_3

    .line 56
    .line 57
    const-string p0, "foa_mobile_login_complete"

    .line 58
    .line 59
    :goto_1
    move-object v6, p0

    .line 60
    move-object v0, p1

    .line 61
    move-object v3, p2

    .line 62
    move-object v4, p3

    .line 63
    move-object v5, p4

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    const-string p0, "fb_mobile_login_complete"

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :goto_2
    invoke-virtual/range {v0 .. v6}, Lo3/B;->g(Ljava/lang/String;Ljava/util/Map;Lo3/v$f$a;Ljava/util/Map;Ljava/lang/Exception;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private final y(Landroid/content/Context;Lo3/v$e;)V
    .locals 0

    .line 1
    sget-object p0, Lo3/E$e;->a:Lo3/E$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo3/E$e;->a(Landroid/content/Context;)Lo3/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2}, Lo3/v$e;->u()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const-string p1, "foa_mobile_login_start"

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string p1, "fb_mobile_login_start"

    .line 21
    .line 22
    :goto_0
    invoke-virtual {p0, p2, p1}, Lo3/B;->j(Lo3/v$e;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method


# virtual methods
.method public final B(Landroid/app/Activity;)V
    .locals 2

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lo3/E;->k()Lo3/v$e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lo3/E$a;

    .line 11
    .line 12
    invoke-direct {v1, p1}, Lo3/E$a;-><init>(Landroid/app/Activity;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v1, v0}, Lo3/E;->O(Lo3/T;Lo3/v$e;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final C(Lcom/facebook/r;Lcom/facebook/v;)V
    .locals 2

    .line 1
    instance-of v0, p1, Le3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Le3/e;

    .line 6
    .line 7
    sget-object v0, Le3/e$c;->b:Le3/e$c;

    .line 8
    .line 9
    invoke-virtual {v0}, Le3/e$c;->b()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    new-instance v1, Lo3/C;

    .line 14
    .line 15
    invoke-direct {v1, p0, p2}, Lo3/C;-><init>(Lo3/E;Lcom/facebook/v;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Le3/e;->c(ILe3/e$a;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance p0, Lcom/facebook/z;

    .line 23
    .line 24
    const-string p1, "Unexpected CallbackManager, please use the provided Factory."

    .line 25
    .line 26
    invoke-direct {p0, p1}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0
.end method

.method public final F(Ljava/lang/String;)Lo3/E;
    .locals 1

    .line 1
    const-string v0, "authType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo3/E;->d:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public final G(Lo3/e;)Lo3/E;
    .locals 1

    .line 1
    const-string v0, "defaultAudience"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo3/E;->b:Lo3/e;

    .line 7
    .line 8
    return-object p0
.end method

.method public final I(Z)Lo3/E;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo3/E;->h:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final J(Lo3/u;)Lo3/E;
    .locals 1

    .line 1
    const-string v0, "loginBehavior"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo3/E;->a:Lo3/u;

    .line 7
    .line 8
    return-object p0
.end method

.method public final K(Lo3/H;)Lo3/E;
    .locals 1

    .line 1
    const-string v0, "targetApp"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo3/E;->g:Lo3/H;

    .line 7
    .line 8
    return-object p0
.end method

.method public final L(Ljava/lang/String;)Lo3/E;
    .locals 0

    .line 1
    iput-object p1, p0, Lo3/E;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final M(Z)Lo3/E;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo3/E;->f:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final N(Z)Lo3/E;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo3/E;->i:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final i(Lcom/facebook/r;Ljava/lang/String;)Lo3/E$c;
    .locals 1

    .line 1
    new-instance v0, Lo3/E$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lo3/E$c;-><init>(Lo3/E;Lcom/facebook/r;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method protected j(Lo3/w;)Lo3/v$e;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "loginConfig"

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lo3/a;->a:Lo3/a;

    .line 11
    .line 12
    :try_start_0
    invoke-virtual {v2}, Lo3/w;->a()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {v3, v1}, Lo3/L;->b(Ljava/lang/String;Lo3/a;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3
    :try_end_0
    .catch Lcom/facebook/z; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    :goto_0
    move-object v15, v1

    .line 21
    move-object v14, v3

    .line 22
    goto :goto_1

    .line 23
    :catch_0
    sget-object v1, Lo3/a;->b:Lo3/a;

    .line 24
    .line 25
    invoke-virtual {v2}, Lo3/w;->a()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    new-instance v4, Lo3/v$e;

    .line 31
    .line 32
    iget-object v5, v0, Lo3/E;->a:Lo3/u;

    .line 33
    .line 34
    invoke-virtual {v2}, Lo3/w;->c()Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    iget-object v7, v0, Lo3/E;->b:Lo3/e;

    .line 43
    .line 44
    iget-object v8, v0, Lo3/E;->d:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {}, Lcom/facebook/M;->n()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    const-string v1, "randomUUID().toString()"

    .line 59
    .line 60
    invoke-static {v10, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object v11, v0, Lo3/E;->g:Lo3/H;

    .line 64
    .line 65
    invoke-virtual {v2}, Lo3/w;->b()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v12

    .line 69
    invoke-virtual {v2}, Lo3/w;->a()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v13

    .line 73
    invoke-static {}, Lcom/facebook/M;->D()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v16

    .line 77
    invoke-static {}, Lcom/facebook/M;->A()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v17

    .line 81
    invoke-direct/range {v4 .. v17}, Lo3/v$e;-><init>(Lo3/u;Ljava/util/Set;Lo3/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo3/H;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo3/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    sget-object v1, Lcom/facebook/a;->r:Lcom/facebook/a$c;

    .line 85
    .line 86
    invoke-virtual {v1}, Lcom/facebook/a$c;->g()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-virtual {v4, v1}, Lo3/v$e;->C(Z)V

    .line 91
    .line 92
    .line 93
    iget-object v1, v0, Lo3/E;->e:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v4, v1}, Lo3/v$e;->A(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-boolean v1, v0, Lo3/E;->f:Z

    .line 99
    .line 100
    invoke-virtual {v4, v1}, Lo3/v$e;->D(Z)V

    .line 101
    .line 102
    .line 103
    iget-boolean v1, v0, Lo3/E;->h:Z

    .line 104
    .line 105
    invoke-virtual {v4, v1}, Lo3/v$e;->z(Z)V

    .line 106
    .line 107
    .line 108
    iget-boolean v0, v0, Lo3/E;->i:Z

    .line 109
    .line 110
    invoke-virtual {v4, v0}, Lo3/v$e;->E(Z)V

    .line 111
    .line 112
    .line 113
    sget-object v0, Lo3/o;->a:Lo3/o$a;

    .line 114
    .line 115
    invoke-virtual {v0}, Lo3/o$a;->a()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    if-eqz v1, :cond_0

    .line 120
    .line 121
    invoke-virtual {v4, v1}, Lo3/v$e;->x(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const/4 v1, 0x0

    .line 125
    invoke-virtual {v0, v1}, Lo3/o$a;->b(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :cond_0
    return-object v4
.end method

.method protected k()Lo3/v$e;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lo3/v$e;

    .line 4
    .line 5
    sget-object v2, Lo3/u;->r:Lo3/u;

    .line 6
    .line 7
    new-instance v3, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v4, v0, Lo3/E;->b:Lo3/e;

    .line 13
    .line 14
    invoke-static {}, Lcom/facebook/M;->n()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-virtual {v5}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    const-string v5, "randomUUID().toString()"

    .line 27
    .line 28
    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v8, v0, Lo3/E;->g:Lo3/H;

    .line 32
    .line 33
    invoke-static {}, Lcom/facebook/M;->D()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v5}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v13

    .line 41
    invoke-static {}, Lcom/facebook/M;->A()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v14

    .line 45
    const/16 v15, 0x780

    .line 46
    .line 47
    const/16 v16, 0x0

    .line 48
    .line 49
    const-string v5, "reauthorize"

    .line 50
    .line 51
    const/4 v9, 0x0

    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v11, 0x0

    .line 54
    const/4 v12, 0x0

    .line 55
    invoke-direct/range {v1 .. v16}, Lo3/v$e;-><init>(Lo3/u;Ljava/util/Set;Lo3/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo3/H;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo3/a;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 56
    .line 57
    .line 58
    iget-boolean v2, v0, Lo3/E;->h:Z

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Lo3/v$e;->z(Z)V

    .line 61
    .line 62
    .line 63
    iget-boolean v0, v0, Lo3/E;->i:Z

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Lo3/v$e;->E(Z)V

    .line 66
    .line 67
    .line 68
    return-object v1
.end method

.method public final m()Lo3/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lo3/E;->b:Lo3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method protected n(Lo3/v$e;)Landroid/content/Intent;
    .locals 3

    .line 1
    const-string p0, "request"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/facebook/M;->m()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-class v2, Lcom/facebook/FacebookActivity;

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lo3/v$e;->m()Lo3/u;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    new-instance v1, Landroid/os/Bundle;

    .line 32
    .line 33
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p0, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 37
    .line 38
    .line 39
    const-string p0, "com.facebook.LoginFragment:Request"

    .line 40
    .line 41
    invoke-virtual {v0, p0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method public final p()Lo3/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lo3/E;->a:Lo3/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public final r(Landroid/app/Activity;Ljava/util/Collection;)V
    .locals 3

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lo3/w;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p2, v1, v2, v1}, Lo3/w;-><init>(Ljava/util/Collection;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Lo3/E;->t(Landroid/app/Activity;Lo3/w;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final s(Landroid/app/Activity;Ljava/util/Collection;Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lo3/w;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p2, v1, v2, v1}, Lo3/w;-><init>(Ljava/util/Collection;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lo3/E;->j(Lo3/w;)Lo3/v$e;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2, p3}, Lo3/v$e;->y(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    new-instance p3, Lo3/E$a;

    .line 23
    .line 24
    invoke-direct {p3, p1}, Lo3/E$a;-><init>(Landroid/app/Activity;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, p3, p2}, Lo3/E;->O(Lo3/T;Lo3/v$e;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final t(Landroid/app/Activity;Lo3/w;)V
    .locals 2

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "loginConfig"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p1, Landroidx/activity/result/d;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lo3/E;->l:Ljava/lang/String;

    .line 16
    .line 17
    const-string v1, "You\'re calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult()."

    .line 18
    .line 19
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0, p2}, Lo3/E;->j(Lo3/w;)Lo3/v$e;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    new-instance v0, Lo3/E$a;

    .line 27
    .line 28
    invoke-direct {v0, p1}, Lo3/E$a;-><init>(Landroid/app/Activity;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0, v0, p2}, Lo3/E;->O(Lo3/T;Lo3/v$e;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final u(Landroid/app/Fragment;Ljava/util/Collection;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Le3/B;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Le3/B;-><init>(Landroid/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0, p2, p3}, Lo3/E;->w(Le3/B;Ljava/util/Collection;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final v(Landroidx/fragment/app/Fragment;Ljava/util/Collection;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Le3/B;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Le3/B;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0, p2, p3}, Lo3/E;->w(Le3/B;Ljava/util/Collection;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final w(Le3/B;Ljava/util/Collection;Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lo3/w;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p2, v1, v2, v1}, Lo3/w;-><init>(Ljava/util/Collection;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lo3/E;->j(Lo3/w;)Lo3/v$e;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2, p3}, Lo3/v$e;->y(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    new-instance p3, Lo3/E$d;

    .line 23
    .line 24
    invoke-direct {p3, p1}, Lo3/E$d;-><init>(Le3/B;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, p3, p2}, Lo3/E;->O(Lo3/T;Lo3/v$e;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public x()V
    .locals 2

    .line 1
    sget-object v0, Lcom/facebook/a;->r:Lcom/facebook/a$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/facebook/a$c;->i(Lcom/facebook/a;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/facebook/n;->f:Lcom/facebook/n$b;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/facebook/n$b;->a(Lcom/facebook/n;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/facebook/a0;->n:Lcom/facebook/a0$b;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/facebook/a0$b;->c(Lcom/facebook/a0;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-direct {p0, v0}, Lo3/E;->H(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public z(ILandroid/content/Intent;Lcom/facebook/v;)Z
    .locals 15

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    sget-object v2, Lo3/v$f$a;->d:Lo3/v$f$a;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    const-class v6, Lo3/v$f;

    .line 13
    .line 14
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    invoke-virtual {v1, v6}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    .line 19
    .line 20
    .line 21
    const-string v6, "com.facebook.LoginFragment:Result"

    .line 22
    .line 23
    invoke-virtual {v1, v6}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lo3/v$f;

    .line 28
    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    iget-object v2, v1, Lo3/v$f;->f:Lo3/v$e;

    .line 32
    .line 33
    iget-object v6, v1, Lo3/v$f;->a:Lo3/v$f$a;

    .line 34
    .line 35
    const/4 v7, -0x1

    .line 36
    if-eq v0, v7, :cond_1

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    :goto_0
    move-object v0, v4

    .line 41
    move-object v7, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    move v5, v3

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    sget-object v0, Lo3/v$f$a;->b:Lo3/v$f$a;

    .line 46
    .line 47
    if-ne v6, v0, :cond_2

    .line 48
    .line 49
    iget-object v0, v1, Lo3/v$f;->b:Lcom/facebook/a;

    .line 50
    .line 51
    iget-object v7, v1, Lo3/v$f;->c:Lcom/facebook/n;

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    new-instance v0, Lcom/facebook/s;

    .line 55
    .line 56
    iget-object v7, v1, Lo3/v$f;->d:Ljava/lang/String;

    .line 57
    .line 58
    invoke-direct {v0, v7}, Lcom/facebook/s;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    move-object v7, v4

    .line 62
    move-object v4, v0

    .line 63
    move-object v0, v7

    .line 64
    :goto_1
    iget-object v1, v1, Lo3/v$f;->i:Ljava/util/Map;

    .line 65
    .line 66
    move-object v8, v1

    .line 67
    move-object v11, v2

    .line 68
    move v13, v5

    .line 69
    move-object v1, v7

    .line 70
    move-object v7, v6

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    if-nez v0, :cond_4

    .line 73
    .line 74
    sget-object v2, Lo3/v$f$a;->c:Lo3/v$f$a;

    .line 75
    .line 76
    move-object v7, v2

    .line 77
    move v13, v3

    .line 78
    move-object v0, v4

    .line 79
    move-object v1, v0

    .line 80
    move-object v8, v1

    .line 81
    move-object v11, v8

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    move-object v7, v2

    .line 84
    move-object v0, v4

    .line 85
    move-object v1, v0

    .line 86
    move-object v8, v1

    .line 87
    move-object v11, v8

    .line 88
    move v13, v5

    .line 89
    :goto_2
    if-nez v4, :cond_5

    .line 90
    .line 91
    if-nez v0, :cond_5

    .line 92
    .line 93
    if-nez v13, :cond_5

    .line 94
    .line 95
    new-instance v4, Lcom/facebook/z;

    .line 96
    .line 97
    const-string v2, "Unexpected call to LoginManager.onActivityResult"

    .line 98
    .line 99
    invoke-direct {v4, v2}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_5
    move-object v12, v4

    .line 103
    const/4 v10, 0x1

    .line 104
    const/4 v6, 0x0

    .line 105
    move-object v5, p0

    .line 106
    move-object v9, v12

    .line 107
    invoke-direct/range {v5 .. v11}, Lo3/E;->q(Landroid/content/Context;Lo3/v$f$a;Ljava/util/Map;Ljava/lang/Exception;ZLo3/v$e;)V

    .line 108
    .line 109
    .line 110
    move-object/from16 v14, p3

    .line 111
    .line 112
    move-object v10, v1

    .line 113
    move-object v8, v5

    .line 114
    move-object v9, v0

    .line 115
    invoke-direct/range {v8 .. v14}, Lo3/E;->l(Lcom/facebook/a;Lcom/facebook/n;Lo3/v$e;Lcom/facebook/z;ZLcom/facebook/v;)V

    .line 116
    .line 117
    .line 118
    return v3
.end method
