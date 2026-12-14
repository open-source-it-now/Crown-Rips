.class public final LJ8/f$c;
.super LJ8/f;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ8/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final f:LJ8/f$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ8/f$c;

    .line 2
    .line 3
    invoke-direct {v0}, LJ8/f$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ8/f$c;->f:LJ8/f$c;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 6

    .line 1
    sget-object v1, LI8/o;->x:Lk9/c;

    .line 2
    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x0

    .line 5
    const-string v2, "KSuspendFunction"

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    move-object v0, p0

    .line 9
    invoke-direct/range {v0 .. v5}, LJ8/f;-><init>(Lk9/c;Ljava/lang/String;ZLk9/b;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
