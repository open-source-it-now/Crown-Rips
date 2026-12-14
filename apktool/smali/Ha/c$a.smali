.class LHa/c$a;
.super LHa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LHa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LHa/c;-><init>(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
