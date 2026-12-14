.class public final Lcom/facebook/c0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/c0$a;
    }
.end annotation


# static fields
.field public static final d:Lcom/facebook/c0$a;

.field private static volatile e:Lcom/facebook/c0;


# instance fields
.field private final a:Ll0/a;

.field private final b:Lcom/facebook/b0;

.field private c:Lcom/facebook/a0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/c0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/c0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/c0;->d:Lcom/facebook/c0$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ll0/a;Lcom/facebook/b0;)V
    .locals 1

    .line 1
    const-string v0, "localBroadcastManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "profileCache"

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
    iput-object p1, p0, Lcom/facebook/c0;->a:Ll0/a;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/facebook/c0;->b:Lcom/facebook/b0;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic a()Lcom/facebook/c0;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/c0;->e:Lcom/facebook/c0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b(Lcom/facebook/c0;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/facebook/c0;->e:Lcom/facebook/c0;

    .line 2
    .line 3
    return-void
.end method

.method private final e(Lcom/facebook/a0;Lcom/facebook/a0;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "com.facebook.sdk.EXTRA_OLD_PROFILE"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string p1, "com.facebook.sdk.EXTRA_NEW_PROFILE"

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/facebook/c0;->a:Ll0/a;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ll0/a;->d(Landroid/content/Intent;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private final g(Lcom/facebook/a0;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/c0;->c:Lcom/facebook/a0;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/facebook/c0;->c:Lcom/facebook/a0;

    .line 4
    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/facebook/c0;->b:Lcom/facebook/b0;

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Lcom/facebook/b0;->c(Lcom/facebook/a0;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p2, p0, Lcom/facebook/c0;->b:Lcom/facebook/b0;

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/facebook/b0;->a()V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    invoke-static {v0, p1}, Le3/U;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_2

    .line 25
    .line 26
    invoke-direct {p0, v0, p1}, Lcom/facebook/c0;->e(Lcom/facebook/a0;Lcom/facebook/a0;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method


# virtual methods
.method public final c()Lcom/facebook/a0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/c0;->c:Lcom/facebook/a0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/c0;->b:Lcom/facebook/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/b0;->b()Lcom/facebook/a0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0, v0, v1}, Lcom/facebook/c0;->g(Lcom/facebook/a0;Z)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    return v1
.end method

.method public final f(Lcom/facebook/a0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/facebook/c0;->g(Lcom/facebook/a0;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
