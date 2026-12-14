.class public final La8/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:La8/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, La8/i;

    .line 2
    .line 3
    invoke-direct {v0}, La8/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, La8/i;->a:La8/i;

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

.method public static final a(Ljava/lang/String;Lexpo/modules/updates/d;)La8/h;
    .locals 2

    .line 1
    const-string v0, "runtimeVersion"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "config"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, La8/h;

    .line 12
    .line 13
    new-instance v1, La8/b;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, La8/b;-><init>(Ljava/lang/String;Lexpo/modules/updates/d;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, La8/d;

    .line 19
    .line 20
    invoke-direct {p0, p1}, La8/d;-><init>(Lexpo/modules/updates/d;)V

    .line 21
    .line 22
    .line 23
    new-instance p1, La8/f;

    .line 24
    .line 25
    invoke-direct {p1}, La8/f;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-direct {v0, v1, p0, p1}, La8/h;-><init>(La8/a;La8/c;La8/e;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method
