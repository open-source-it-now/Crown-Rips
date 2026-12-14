.class public final LU8/K$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU8/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:LU8/K$a;

.field private static final b:LU8/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LU8/K$a;

    .line 2
    .line 3
    invoke-direct {v0}, LU8/K$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LU8/K$a;->a:LU8/K$a;

    .line 7
    .line 8
    new-instance v0, LU8/M;

    .line 9
    .line 10
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1}, LU8/M;-><init>(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LU8/K$a;->b:LU8/K;

    .line 18
    .line 19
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


# virtual methods
.method public final a()LU8/K;
    .locals 0

    .line 1
    sget-object p0, LU8/K$a;->b:LU8/K;

    .line 2
    .line 3
    return-object p0
.end method
