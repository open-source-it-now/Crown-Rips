.class public final LK/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK/g$a;,
        LK/g$b;,
        LK/g$c;,
        LK/g$d;,
        LK/g$e;
    }
.end annotation


# static fields
.field public static final b:LK/g$a;


# instance fields
.field private final a:LK/g$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK/g$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK/g$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LK/g;->b:LK/g$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Landroid/app/Activity;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance v0, LK/g$c;

    invoke-direct {v0, p1}, LK/g$c;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, LK/g$b;

    invoke-direct {v0, p1}, LK/g$b;-><init>(Landroid/app/Activity;)V

    .line 5
    :goto_0
    iput-object v0, p0, LK/g;->a:LK/g$b;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/app/Activity;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LK/g;-><init>(Landroid/app/Activity;)V

    return-void
.end method

.method public static final synthetic a(LK/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LK/g;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final b()V
    .locals 0

    .line 1
    iget-object p0, p0, LK/g;->a:LK/g$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LK/g$b;->i()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(LK/g$e;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK/g;->a:LK/g$b;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LK/g$b;->j(LK/g$e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
