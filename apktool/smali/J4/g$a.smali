.class abstract LJ4/g$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final a:LJ4/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ4/g;

    .line 2
    .line 3
    invoke-direct {v0}, LJ4/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ4/g$a;->a:LJ4/g;

    .line 7
    .line 8
    return-void
.end method

.method static synthetic a()LJ4/g;
    .locals 1

    .line 1
    sget-object v0, LJ4/g$a;->a:LJ4/g;

    .line 2
    .line 3
    return-object v0
.end method
