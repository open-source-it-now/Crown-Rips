.class final Lfa/F;
.super Ljava/lang/Object;


# instance fields
.field private final a:I

.field private final b:I


# direct methods
.method private constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lfa/F;->a:I

    .line 5
    .line 6
    iput p2, p0, Lfa/F;->b:I

    .line 7
    .line 8
    return-void
.end method

.method static a(II)Lfa/F;
    .locals 1

    .line 1
    new-instance v0, Lfa/F;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lfa/F;-><init>(II)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
