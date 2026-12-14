.class public final LU1/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LU1/c;

.field private static b:LU1/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LU1/c;

    .line 2
    .line 3
    invoke-direct {v0}, LU1/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LU1/c;->a:LU1/c;

    .line 7
    .line 8
    sget-object v0, LU1/a;->a:LU1/a;

    .line 9
    .line 10
    sput-object v0, LU1/c;->b:LU1/b;

    .line 11
    .line 12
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

.method public static final a()LU1/b;
    .locals 1

    .line 1
    sget-object v0, LU1/c;->b:LU1/b;

    .line 2
    .line 3
    return-object v0
.end method
