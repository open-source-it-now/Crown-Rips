.class public final LP9/f0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LP9/f0;

.field private static final b:LP9/K;

.field private static final c:LP9/K;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP9/f0;

    .line 2
    .line 3
    invoke-direct {v0}, LP9/f0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP9/f0;->a:LP9/f0;

    .line 7
    .line 8
    sget-object v0, LW9/c;->o:LW9/c;

    .line 9
    .line 10
    sput-object v0, LP9/f0;->b:LP9/K;

    .line 11
    .line 12
    sget-object v0, LP9/d1;->c:LP9/d1;

    .line 13
    .line 14
    sput-object v0, LP9/f0;->c:LP9/K;

    .line 15
    .line 16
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

.method public static final a()LP9/K;
    .locals 1

    .line 1
    sget-object v0, LP9/f0;->b:LP9/K;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final b()LP9/K;
    .locals 1

    .line 1
    sget-object v0, LW9/b;->d:LW9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final c()LP9/L0;
    .locals 1

    .line 1
    sget-object v0, LU9/t;->b:LP9/L0;

    .line 2
    .line 3
    return-object v0
.end method
