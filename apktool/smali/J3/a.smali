.class public final LJ3/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LJ3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/a$a;
    }
.end annotation


# static fields
.field public static final a:LJ3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ3/a;

    .line 2
    .line 3
    invoke-direct {v0}, LJ3/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ3/a;->a:LJ3/a;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b()LJ3/a;
    .locals 1

    .line 1
    sget-object v0, LJ3/a;->a:LJ3/a;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a()LJ3/b$a;
    .locals 0

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    .line 3
    .line 4
    new-instance p0, LJ3/a$a;

    .line 5
    .line 6
    invoke-direct {p0}, LJ3/a$a;-><init>()V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method
