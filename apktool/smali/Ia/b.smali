.class LIa/b;
.super Ljava/lang/Object;


# instance fields
.field private A:I

.field private B:I

.field private C:[I

.field private D:I

.field private E:J

.field private F:LIa/a;

.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:I

.field private k:I

.field private l:I

.field private m:I

.field private n:B

.field private o:B

.field private p:I

.field private q:I

.field private r:I

.field private s:I

.field private t:I

.field private u:I

.field private v:I

.field private w:I

.field private x:I

.field private y:I

.field private z:I


# direct methods
.method public constructor <init>(IIIIIIIIIII[I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x28

    iput v0, p0, LIa/b;->m:I

    const/4 v0, 0x3

    iput-byte v0, p0, LIa/b;->n:B

    const/4 v0, 0x4

    iput-byte v0, p0, LIa/b;->o:B

    const/4 v1, 0x5

    iput v1, p0, LIa/b;->y:I

    iput v0, p0, LIa/b;->z:I

    const/16 v0, 0x10

    iput v0, p0, LIa/b;->A:I

    const/4 v0, 0x2

    iput v0, p0, LIa/b;->B:I

    const/16 v0, 0x40

    iput v0, p0, LIa/b;->D:I

    iput p1, p0, LIa/b;->a:I

    iput p4, p0, LIa/b;->d:I

    iput p6, p0, LIa/b;->e:I

    iput p7, p0, LIa/b;->f:I

    iput p8, p0, LIa/b;->g:I

    iput p9, p0, LIa/b;->h:I

    iput p2, p0, LIa/b;->b:I

    iput p3, p0, LIa/b;->c:I

    mul-int p6, p2, p3

    iput p6, p0, LIa/b;->q:I

    iput-object p12, p0, LIa/b;->C:[I

    iput p5, p0, LIa/b;->i:I

    iput p10, p0, LIa/b;->j:I

    iput p11, p0, LIa/b;->k:I

    div-int/lit16 p3, p3, 0x80

    int-to-double p7, p3

    invoke-static {p7, p8}, Ljava/lang/Math;->ceil(D)D

    move-result-wide p7

    double-to-int p3, p7

    iput p3, p0, LIa/b;->l:I

    invoke-static {p1}, LIa/g;->b(I)I

    move-result p3

    iput p3, p0, LIa/b;->p:I

    iput p4, p0, LIa/b;->s:I

    invoke-static {p1}, LIa/g;->a(I)I

    move-result p3

    iput p3, p0, LIa/b;->r:I

    invoke-static {p4}, LIa/g;->b(I)I

    move-result p3

    iput p3, p0, LIa/b;->t:I

    invoke-static {p2}, LIa/g;->b(I)I

    move-result p3

    iput p3, p0, LIa/b;->u:I

    invoke-static {p6}, LIa/g;->a(I)I

    move-result p3

    iput p3, p0, LIa/b;->v:I

    invoke-static {p6}, LIa/g;->b(I)I

    move-result p3

    iput p3, p0, LIa/b;->w:I

    invoke-static {p2}, LIa/g;->b(I)I

    move-result p2

    iput p2, p0, LIa/b;->x:I

    int-to-long p2, p1

    const-wide/16 p4, 0x40

    rem-long/2addr p2, p4

    long-to-int p2, p2

    const-wide/16 p3, 0x1

    shl-long p5, p3, p2

    sub-long/2addr p5, p3

    iput-wide p5, p0, LIa/b;->E:J

    new-instance p2, LIa/a;

    iget p3, p0, LIa/b;->r:I

    invoke-direct {p2, p3, p1, p5, p6}, LIa/a;-><init>(IIJ)V

    iput-object p2, p0, LIa/b;->F:LIa/a;

    return-void
.end method
