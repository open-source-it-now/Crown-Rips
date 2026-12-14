.class public final LO8/I$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO8/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:LO8/I$a;

.field private static final b:LL8/G;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LO8/I$a;

    .line 2
    .line 3
    invoke-direct {v0}, LO8/I$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO8/I$a;->a:LO8/I$a;

    .line 7
    .line 8
    new-instance v0, LL8/G;

    .line 9
    .line 10
    const-string v1, "PackageViewDescriptorFactory"

    .line 11
    .line 12
    invoke-direct {v0, v1}, LL8/G;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LO8/I$a;->b:LL8/G;

    .line 16
    .line 17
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
.method public final a()LL8/G;
    .locals 0

    .line 1
    sget-object p0, LO8/I$a;->b:LL8/G;

    .line 2
    .line 3
    return-object p0
.end method
