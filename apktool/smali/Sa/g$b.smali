.class LSa/g$b;
.super LSa/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LSa/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# instance fields
.field private final a:Lna/f;

.field private final b:Lna/f;

.field private final c:Lla/q;


# direct methods
.method constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LSa/g;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lna/h;

    .line 5
    .line 6
    const/16 v1, 0x80

    .line 7
    .line 8
    invoke-direct {v0, v1}, Lna/h;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LSa/g$b;->c:Lla/q;

    .line 12
    .line 13
    new-instance v0, Lna/f;

    .line 14
    .line 15
    const/16 v1, 0x100

    .line 16
    .line 17
    invoke-direct {v0, v1}, Lna/f;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LSa/g$b;->a:Lna/f;

    .line 21
    .line 22
    new-instance v0, Lna/f;

    .line 23
    .line 24
    const/16 v1, 0x200

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lna/f;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LSa/g$b;->b:Lna/f;

    .line 30
    .line 31
    return-void
.end method
