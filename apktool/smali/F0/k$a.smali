.class public final LF0/k$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF0/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:LF0/k$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF0/k$a;

    .line 2
    .line 3
    invoke-direct {v0}, LF0/k$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF0/k$a;->a:LF0/k$a;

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


# virtual methods
.method public final a()LF0/k;
    .locals 1

    .line 1
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v0, 0x22

    .line 4
    .line 5
    if-lt p0, v0, :cond_0

    .line 6
    .line 7
    sget-object p0, LF0/m;->b:LF0/m;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/16 v0, 0x1e

    .line 11
    .line 12
    if-lt p0, v0, :cond_1

    .line 13
    .line 14
    sget-object p0, LF0/l;->b:LF0/l;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    sget-object p0, LF0/n;->b:LF0/n;

    .line 18
    .line 19
    return-object p0
.end method
