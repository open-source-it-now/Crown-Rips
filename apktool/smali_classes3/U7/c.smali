.class public final LU7/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU7/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU7/c$b;
    }
.end annotation


# static fields
.field public static final h:LU7/c$b;

.field private static final i:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:LW7/g;

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/Void;

.field private final e:Ljava/lang/Void;

.field private final f:Ljava/lang/Void;

.field private final g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LU7/c$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU7/c$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LU7/c;->h:LU7/c$b;

    .line 8
    .line 9
    const-class v0, LU7/c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LU7/c;->i:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LW7/g;Ljava/lang/Exception;LP9/O;)V
    .locals 6

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "logger"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "launcherScope"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LU7/c;->a:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, LU7/c;->b:LW7/g;

    .line 22
    .line 23
    const-string p1, "index.android.bundle"

    .line 24
    .line 25
    iput-object p1, p0, LU7/c;->c:Ljava/lang/String;

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, p0, LU7/c;->g:Z

    .line 29
    .line 30
    if-eqz p3, :cond_0

    .line 31
    .line 32
    new-instance v3, LU7/c$a;

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-direct {v3, p0, p3, p1}, LU7/c$a;-><init>(LU7/c;Ljava/lang/Exception;Lo8/c;)V

    .line 36
    .line 37
    .line 38
    const/4 v4, 0x3

    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v1, 0x0

    .line 41
    const/4 v2, 0x0

    .line 42
    move-object v0, p4

    .line 43
    invoke-static/range {v0 .. v5}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public static final synthetic a(LU7/c;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU7/c;->j(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final j(Ljava/lang/Exception;)V
    .locals 6

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, LU7/c;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "expo-error.log"

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 19
    .line 20
    invoke-static {v0, p1, v1}, Lu8/i;->b(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception v0

    .line 25
    move-object p1, v0

    .line 26
    move-object v2, p1

    .line 27
    iget-object v0, p0, LU7/c;->b:LW7/g;

    .line 28
    .line 29
    const/4 v4, 0x4

    .line 30
    const/4 v5, 0x0

    .line 31
    const-string v1, "Failed to write fatal error to log"

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-static/range {v0 .. v5}, LW7/g;->h(LW7/g;Ljava/lang/String;Ljava/lang/Exception;LW7/b;ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public bridge synthetic b()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, LU7/c;->g()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/c;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic d()LQ7/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LU7/c;->h()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LQ7/d;

    .line 6
    .line 7
    return-object p0
.end method

.method public bridge synthetic e()Ljava/util/Map;
    .locals 0

    .line 1
    invoke-virtual {p0}, LU7/c;->i()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/Map;

    .line 6
    .line 7
    return-object p0
.end method

.method public f()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU7/c;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public g()Ljava/lang/Void;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/c;->e:Ljava/lang/Void;

    .line 2
    .line 3
    return-object p0
.end method

.method public h()Ljava/lang/Void;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/c;->d:Ljava/lang/Void;

    .line 2
    .line 3
    return-object p0
.end method

.method public i()Ljava/lang/Void;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/c;->f:Ljava/lang/Void;

    .line 2
    .line 3
    return-object p0
.end method
