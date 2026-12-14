.class Lb1/i$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:F


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, ""

    iput-object v0, p0, Lb1/i$d;->a:Ljava/lang/String;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lb1/i$d;->b:F

    return-void
.end method

.method synthetic constructor <init>(Lb1/i$a;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Lb1/i$d;-><init>()V

    return-void
.end method

.method static synthetic a(Lb1/i$d;)F
    .locals 0

    .line 1
    iget p0, p0, Lb1/i$d;->b:F

    .line 2
    .line 3
    return p0
.end method

.method static synthetic b(Lb1/i$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lb1/i$d;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method c(Ljava/lang/String;F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb1/i$d;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, Lb1/i$d;->b:F

    .line 4
    .line 5
    return-void
.end method
