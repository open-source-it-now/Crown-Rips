.class public final Lo3/d;
.super Landroidx/browser/customtabs/e;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo3/d$a;
    }
.end annotation


# static fields
.field public static final b:Lo3/d$a;

.field private static c:Landroidx/browser/customtabs/c;

.field private static d:Landroidx/browser/customtabs/f;

.field private static final e:Ljava/util/concurrent/locks/ReentrantLock;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo3/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo3/d$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo3/d;->b:Lo3/d$a;

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lo3/d;->e:Ljava/util/concurrent/locks/ReentrantLock;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/browser/customtabs/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c()Landroidx/browser/customtabs/c;
    .locals 1

    .line 1
    sget-object v0, Lo3/d;->c:Landroidx/browser/customtabs/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d()Ljava/util/concurrent/locks/ReentrantLock;
    .locals 1

    .line 1
    sget-object v0, Lo3/d;->e:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e()Landroidx/browser/customtabs/f;
    .locals 1

    .line 1
    sget-object v0, Lo3/d;->d:Landroidx/browser/customtabs/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic f(Landroidx/browser/customtabs/f;)V
    .locals 0

    .line 1
    sput-object p0, Lo3/d;->d:Landroidx/browser/customtabs/f;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public a(Landroid/content/ComponentName;Landroidx/browser/customtabs/c;)V
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "newClient"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 p0, 0x0

    .line 12
    .line 13
    invoke-virtual {p2, p0, p1}, Landroidx/browser/customtabs/c;->h(J)Z

    .line 14
    .line 15
    .line 16
    sput-object p2, Lo3/d;->c:Landroidx/browser/customtabs/c;

    .line 17
    .line 18
    sget-object p0, Lo3/d;->b:Lo3/d$a;

    .line 19
    .line 20
    invoke-static {p0}, Lo3/d$a;->a(Lo3/d$a;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    const-string p0, "componentName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
