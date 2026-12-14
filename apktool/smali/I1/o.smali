.class public abstract LI1/o;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LI1/n;

.field public static final b:LI1/n;

.field public static final c:LI1/n;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LI1/o$b;

    .line 2
    .line 3
    invoke-direct {v0}, LI1/o$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LI1/o;->a:LI1/n;

    .line 7
    .line 8
    new-instance v0, LI1/o$c;

    .line 9
    .line 10
    invoke-direct {v0}, LI1/o$c;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LI1/o;->b:LI1/n;

    .line 14
    .line 15
    new-instance v0, LI1/o$d;

    .line 16
    .line 17
    invoke-direct {v0}, LI1/o$d;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, LI1/o;->c:LI1/n;

    .line 21
    .line 22
    return-void
.end method

.method public static a(Ljava/lang/Object;)LI1/n;
    .locals 1

    .line 1
    new-instance v0, LI1/o$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LI1/o$a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
