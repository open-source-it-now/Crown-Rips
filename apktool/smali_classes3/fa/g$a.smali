.class final Lfa/g$a;
.super Lfa/L;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lfa/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/Class;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lfa/L;-><init>(Ljava/lang/Class;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method d(Lfa/n0;)Lfa/y;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lfa/u;->z()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-static {p0, p1}, Lfa/g;->w([BZ)Lfa/g;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
