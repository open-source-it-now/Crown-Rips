.class Lr/h$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr/h;->F(Lr/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lr/h;


# direct methods
.method constructor <init>(Lr/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr/h$a;->a:Lr/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lr/i;Lr/i;)I
    .locals 0

    .line 1
    iget p0, p1, Lr/i;->c:I

    .line 2
    .line 3
    iget p1, p2, Lr/i;->c:I

    .line 4
    .line 5
    sub-int/2addr p0, p1

    .line 6
    return p0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lr/i;

    .line 2
    .line 3
    check-cast p2, Lr/i;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lr/h$a;->a(Lr/i;Lr/i;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
