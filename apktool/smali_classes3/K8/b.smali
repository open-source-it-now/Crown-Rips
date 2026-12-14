.class final LK8/b;
.super LI8/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK8/b$a;
    }
.end annotation


# static fields
.field public static final h:LK8/b$a;

.field private static final i:LI8/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK8/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK8/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LK8/b;->h:LK8/b$a;

    .line 8
    .line 9
    new-instance v0, LK8/b;

    .line 10
    .line 11
    invoke-direct {v0}, LK8/b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LK8/b;->i:LI8/i;

    .line 15
    .line 16
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, LB9/f;

    .line 2
    .line 3
    const-string v1, "FallbackBuiltIns"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB9/f;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, LI8/i;-><init>(LB9/n;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, LI8/i;->f(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final synthetic G0()LI8/i;
    .locals 1

    .line 1
    sget-object v0, LK8/b;->i:LI8/i;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method protected H0()LN8/c$a;
    .locals 0

    .line 1
    sget-object p0, LN8/c$a;->a:LN8/c$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic N()LN8/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, LK8/b;->H0()LN8/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
