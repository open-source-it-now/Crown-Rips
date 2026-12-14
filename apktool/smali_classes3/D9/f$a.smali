.class public final LD9/f$a;
.super LD9/f;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD9/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LD9/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LD9/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LD9/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LD9/f$a;->a:LD9/f$a;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LD9/f;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
